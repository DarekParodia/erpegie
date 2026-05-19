import interfejs.rendering.I_material;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class I_interfejs extends I_colors {
	private String brightness = " `.-':_,^=;><+!rc*/z?sLTv)J7(|Fi{C}fI31tlu[neoZ5Yxjya]2ESwqkP6h9d4VpOGbUAKXHm8RD#$Bg0MNWQ%&@";
	private int size;
	private int width;
	private int height;
	private String[][] screen;
	private String[][] oldScreen;
	private Scanner scanner = new Scanner(System.in);
	private III_DynamiczneLiczby generator = new III_DynamiczneLiczby();
	private char blankChar = ' ';
	private boolean isPrinting = false;

	public I_interfejs(int size) {
		this.size = size;
		this.width = size * 2;
		this.height = size;
		this.screen = new String[width][height];
		this.oldScreen = new String[width][height];
	}

	public I_interfejs(int width, int height) {
		this.width = width;
		this.height = height;
		this.screen = new String[width][height];
		this.oldScreen = new String[width][height];
	}

	public void fastRender(boolean clearScreen) {
		StringBuilder output = new StringBuilder();
		for (int i = 0; i < this.getHeight(); i++) {
			output.append(this.getCursorString(0, i));
			for (int j = 0; j < this.getWidth(); j++) {
				if (screen[j][i] == oldScreen[j][i] && !clearScreen) {
					output.append(" ");
					continue;
				}
				output.append(screen[j][i] != null ? screen[j][i] : " ");
			}
		}
		System.out.print(output);
		if (clearScreen) {
			this.oldScreen = this.screen;
			this.screen = new String[width][height];
		}
	}

	public void fastRender(boolean clearScreen, int x, int y, int width, int height) {
		StringBuilder output = new StringBuilder();
		for (int i = y; i < y + height; i++) {
			output.append(this.getCursorString(x, i));
			for (int j = x; j < x + width; j++) {
				if (screen[j][i] == oldScreen[j][i] && !clearScreen) {
					output.append(" ");
					continue;
				}
				output.append(screen[j][i] != null ? screen[j][i] : " ");
				if (clearScreen) {
					this.oldScreen[j][i] = this.screen[j][i];
					this.screen[j][i] = null;
				}
			}
		}
		System.out.print(output);
	}

	public void animRender(boolean clearScreen, float animationTIme) {
		StringBuilder output = new StringBuilder();

		boolean animating = true;
		int charsToGo = this.getWidth() * this.getHeight();
		long startTime = System.currentTimeMillis();
		double charsPerSecond = (double) (charsToGo / (animationTIme * 1000));
		boolean done[] = new boolean[this.getWidth() * this.getHeight()];

		while (charsToGo > 0) {
			charsToGo--;
			int index = generator.generuj(0, this.getWidth() * this.getHeight() - 1);

			while (done[index]) {
				index = generator.generuj(0, this.getWidth() * this.getHeight() - 1);
			}

			done[index] = true;

			int i = index % this.getWidth();
			int j = index / this.getWidth();

			if (screen[i][j] == oldScreen[i][j] && !clearScreen)
				continue;
			if (screen[i][j] != null)
				output.append(this.getCursorString(i + 1, j + 1))
						.append(screen[i][j]);
			else if (clearScreen)
				output.append(this.getCursorString(i + 1, j + 1))
						.append(" ");

			if (System.currentTimeMillis() - startTime < charsPerSecond) {
				System.out.write(output.toString().getBytes(), 0, output.length());
				output = new StringBuilder();
			} else
				while (System.currentTimeMillis() - startTime < charsPerSecond) {

				}
			startTime = System.currentTimeMillis();
		}

		// dla pewnosci
		System.out.write(output.toString().getBytes(), 0, output.length());

		if (clearScreen) {
			this.oldScreen = this.screen;
			this.screen = new String[width][height];
		}
	}

	public void render(boolean clearScreen) {
		StringBuilder output = new StringBuilder();

		for (int i = 0; i < this.getWidth(); i++) {
			for (int j = 0; j < this.getHeight(); j++) {
				if (screen[i][j] == oldScreen[i][j] && !clearScreen)
					continue;
				if (screen[i][j] != null)
					output.append(this.getCursorString(i + 1, j + 1))

							.append(screen[i][j]);
				else if (clearScreen)
					output.append(this.getCursorString(i + 1, j + 1))

							.append(" ");
			}
		}

		System.out.write(output.toString().getBytes(), 0, output.length());

		if (clearScreen) {
			this.oldScreen = this.screen;
			this.screen = new String[width][height];
		}
	}

	public void render(boolean clearScreen, int x, int y, int width, int height) {
		StringBuilder output = new StringBuilder();

		for (int i = x; i < x + width; i++) {
			for (int j = y; j < y + height; j++) {
				if (screen[i][j] == oldScreen[i][j] && !clearScreen)
					continue;
				if (screen[i][j] != null)
					output.append(this.getCursorString(i + 1, j + 1))

							.append(screen[i][j]);
				else if (clearScreen)
					output.append(this.getCursorString(i + 1, j + 1))

							.append(" ");
				if (clearScreen) {
					this.oldScreen[i][j] = this.screen[i][j];
					this.screen[i][j] = null;
				}
			}
		}

		System.out.write(output.toString().getBytes(), 0, output.length());
	}

	public void render() {
		this.render(true);
	}

	public void drawFrame() {
		drawFrame(0, 0, this.getWidth() - 1, this.getHeight() - 1);
	}

	public void drawFrame(int x, int y, int x2, int y2) {
		char leftUp = '#';
		char rightUp = '#';
		char leftDown = '#';
		char rightDown = '#';
		char horizontal = '=';
		char vertical = '|';
		for (int i = x; i < x2; i++) {
			screen[i][y] = this.ResetColors + horizontal + "";
			screen[i][y2] = this.ResetColors + horizontal + "";
		}
		for (int i = y; i < y2; i++) {
			screen[x][i] = this.ResetColors + vertical + "";
			screen[x2][i] = this.ResetColors + vertical + "";
		}
		screen[x][y] = this.ResetColors + leftUp + "";
		screen[x2][y] = this.ResetColors + rightUp + "";
		screen[x][y2] = this.ResetColors + leftDown + "";
		screen[x2][y2] = this.ResetColors + leftDown + "";
	}

	public void drawFrame(int x, int y, int x2, int y2, I_colors.Color color) {
		char leftUp = '#';
		char rightUp = '#';
		char leftDown = '#';
		char rightDown = '#';
		char horizontal = '=';
		char vertical = '|';
		for (int i = x; i < x2; i++) {
			screen[i][y] = color.getString() + horizontal + "";
			screen[i][y2] = color.getString() + horizontal + "";
		}
		for (int i = y; i < y2; i++) {
			screen[x][i] = color.getString() + vertical + "";
			screen[x2][i] = color.getString() + vertical + "";
		}
		screen[x][y] = color.getString() + leftUp + "";
		screen[x2][y] = color.getString() + rightUp + "";
		screen[x][y2] = color.getString() + leftDown + "";
		screen[x2][y2] = color.getString() + leftDown + "" + this.ResetColors;
	}

	public void clearScreen() { // czyści ekran (zamieniając wszystko na spacje)
		String t = this.ResetColors;
		this.setCursor(0, 0);
		for (int i = 0; i < 300; i++)
			System.out.println(t
					+ "                                                                                                                                                                 ");
	}

	public static void clearTerminal() {
		setCursorStatic(0, 0);
		System.out.print("\033[m\033[0J");
	}

	public void clearScreen(int x, int y, int width, int height) { // czyści ekran (zamieniając wszystko na spacje)
		StringBuilder output = new StringBuilder();
		for (int i = x; i < x + width; i++) {
			for (int j = y; j < y + height; j++) {
				output.append(this.getCursorString(i + 1, j + 1))
						.append(" ");
				this.screen[i][j] = null;
			}
		}
		System.out.write(output.toString().getBytes(), 0, output.length());
	}

	protected char getPixel(int brightnessLevel) { // zwraca znak odpowiadający gęstości pixeli na podstawie podanego
													// poziomu jasności //NIE UŻYWANE
		if (brightnessLevel < 0)
			brightnessLevel = 0;
		if (brightnessLevel > 255)
			brightnessLevel = 255;
		int stringLen = this.brightness.length();
		int index = (int) Math.round((brightnessLevel * (stringLen - 1)) / 255);
		return this.brightness.charAt(index);
	}

	private void setChar(int width, int height, char ch) { // ustawia znak w konsoli na podanej pozycji
		this.setCursor(width, height);
		System.out.print(ch);
	}

	private void setString(int width, int height, String ch) { // ustawia znak w konsoli na podanej pozycji
		System.out.print(getCursorString(width, height) + ch);
	}

	public void setCursor(int width, int height) { // ustawia kursor w konsoli na podanej pozycji
		System.out.print("\033[" + height + ";" + width + "H");
	}

	public static void setCursorStatic(int width, int height) { // ustawia kursor w konsoli na podanej pozycji
		System.out.print("\033[" + height + ";" + width + "H");
	}

	public void setPixel(int width, int height, int brightnessLevel) { // ustawia pixel o podanych współrzędnych na
																		// podaną jasność
		if (width < 0 || width >= this.getWidth() || height < 0 || height >= this.getHeight())
			return;
		screen[height][width] = this.getPixel(brightnessLevel) + "";
	}

	public void setPixel(int x, int y, char ch) {
		if (x < 0 || x >= this.getWidth() || y < 0 || y >= this.getHeight())
			return;
		screen[x][y] = ch + "";
	}

	public void setText(int x, int y, String text) {
		String[] colors = new String[text.split(this.ack).length];
		String[] tpm = text.split(this.ack);
		for (int i = 0; i < tpm.length; i++) {
			colors[i] = tpm[i].split(this.nack)[0];
		}
		String[] words = text.split("(?=\\" + this.ack + ")(.*?)(?<=\\" + this.nack + ")");
		colors[0] = "";
		// words[0] = "";
		outerloop: for (int i = 0; i < words.length; i++) {
			String textString = "";
			for (int j = 0; j < words[i].length(); j++) {
				if (x >= this.getWidth() || y >= this.getHeight())
					break outerloop;

				textString += colors[i] + words[i].charAt(j)
						+ this.ResetColors.replace(this.ack, "").replace(this.nack, "");
				this.screen[x][y] = textString;
				textString = "";
				x++;
			}
		}
	}

	public void setText(int x, int y, int maxX, int maxY, String text) {
		this.setText(x, y, maxX, maxY, text, false);
	}

	public void setText(int x, int y, int maxX, int maxY, String text, boolean forceSpace) {
		int InputtedX = x;
		int InputtedY = y;
		String[] colors = new String[text.split(this.ack).length];
		String[] tpm = text.split(this.ack);
		for (int i = 0; i < tpm.length; i++) {
			colors[i] = tpm[i].split(this.nack)[0];
		}
		String[] words = text.split("(?=\\" + this.ack + ")(.*?)(?<=\\" + this.nack + ")");
		colors[0] = "";
		// words[0] = "";
		outerloop: for (int i = 0; i < words.length; i++) {
			String textString = "";
			for (int j = 0; j < words[i].length(); j++) {
				try {
					if (words[i].charAt(j) == '\r')
						continue;
					textString += colors[i] + words[i].charAt(j)
							+ this.ResetColors.replace(this.ack, "").replace(this.nack, "");

					this.screen[x][y] = textString;

					textString = "";
					x++;
					if (x >= InputtedX + maxX && x != InputtedX || words[i].charAt(j) == '\n') {
						x = InputtedX;
						y++;
					}
					if (y >= InputtedY + maxY)
						break outerloop;
				} catch (Exception e) {
					I_prog.logger.error("Couldn't set text: " + e.getMessage());
				}
			}
		}
	}

	public void setSentence(int x, int y, int maxX, int maxY, String text) {
		String[] words = text.split(" ");
		int InputtedX = x;
		int InputtedY = y;
		for (int i = 0; i < words.length; i++) {
			try {
				if (x >= InputtedX + maxX) {
					x = InputtedX;
					y++;
				}
				if (y >= InputtedY + maxY)
					break;
				if (x + words[i].length() >= InputtedX + maxX && x != InputtedX) {
					x = InputtedX;
					y++;
				}
				if (y >= InputtedY + maxY)
					break;
				if (words[i] == "")
					continue;
				if (words[i].charAt(0) == '\n') {
					x = InputtedX;
					y++;
					continue;
				}
				this.setText(x, y, maxX, 1, words[i], false);
				x += words[i].length() + 1;
			} catch (Exception a) {
				I_prog.logger.error("Couldn't set sentence: " + a.getMessage());
			}
		}
	}

	public int getTextLines(String text, int maxX) {
		return (int) Math.ceil((double) text.length() / maxX);
	}

	public void drawMap(int x, int y, int sizeX, int sizeY) {
		for (int i = 0; i < sizeX; i++) {
			for (int j = 0; j < sizeY; j++) {
				this.setPixel(x + i, y + j, ' ');
			}
		}
	}

	public String getUserInput(int x, int y) {
		try {
			this.setCursor(x + 1, y + 1);
			String output = this.scanner.nextLine();
			for (int i = 0; i < output.length(); i++) {
				this.setString(x + i + 1, y + 1, this.ResetColors + " ");
			}
			return output;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	public String getUserInputForced(int x, int y) {
		scanner.close();
		scanner = new Scanner(System.in);
		return getUserInput(x, y);
	}

	public double getUserInputDouble(int x, int y) {
		this.setCursor(x, y);
		double doubleOutput = this.scanner.nextDouble();
		String output = doubleOutput + "";
		for (int i = 0; i < output.length(); i++) {
			this.setString(x + i + 1, y + 1, this.ResetColors + " ");
		}
		return doubleOutput;
	}

	public boolean hasUserInput() {
		return this.scanner.hasNextLine();
	}

	public boolean hasUserInputDouble() {
		return this.scanner.hasNextDouble();
	}

	public static void hideCursor() {
		System.out.print("\033[?25l");
	}

	public static void showCursor() {
		System.out.print("\033[?25h");
	}

	private static void saveCursor() {
		System.out.print("\033[s");
	}

	private static void loadCursor() {
		System.out.print("\033[u");
	}

	public String getCursorString(int x, int y) {
		return "\033[" + y + ";" + x + "H";
	}

	public int getWidth() { // zwraca szerokość konsoli
		return this.width;
	}

	public int getHeight() { // zwraca wysokość konsoli
		return this.height;
	}

	public String rainbow(String text, int offset) {
		return gradientText(text, offset, 0xff0000, 0xff7f00, 0xffff00, 0x00ff00, 0x0000ff, 0x4b0082, 0x9400d3);
	}

	public String gradientText(String text, int offset, int... hexColors) {
		String baseString = text;
		text = text.replace(" ", "");
		String output = new String();
		int[] colors = new int[text.length() * 2];
		int counter = 0;
		int lenghtDiff = baseString.length() - text.length();
		int lettersPerColor = text.length() / (hexColors.length - 1);
		for (int colorIndex = -(hexColors.length - 1); colorIndex < hexColors.length - 1; colorIndex++) {
			int ix = Math.abs(colorIndex);
			int nextix = Math.abs(colorIndex + 1) < hexColors.length ? Math.abs(colorIndex + 1) : 0;
			int color = hexColors[ix];
			int nextColor = hexColors[nextix];
			int r1 = (color >> 16) & 0xff;
			int g1 = (color >> 8) & 0xff;
			int b1 = color & 0xff;
			int r2 = (nextColor >> 16) & 0xff;
			int g2 = (nextColor >> 8) & 0xff;
			int b2 = nextColor & 0xff;
			for (int i = 0; i < lettersPerColor; i++) {
				int r = r1 + ((r2 - r1) / lettersPerColor * i);
				int g = g1 + ((g2 - g1) / lettersPerColor * i);
				int b = b1 + ((b2 - b1) / lettersPerColor * i);
				if (r <= 0) {
					r = 0;
				}
				// store color as hex
				colors[counter] = (r << 16) + (g << 8) + b;
				counter++;
			}
		}
		int numSpaces = 0;
		offset += text.length() + lenghtDiff;
		// setText(0, 0, Arrays.toString(colors));
		for (int i = 0; i < baseString.length(); i++) {
			if (baseString.charAt(i) == ' ')
				numSpaces++;

			int index = i - numSpaces + offset;
			if (index < 0)
				index = colors.length + index;
			while (index >= colors.length) {
				index = index - colors.length;
			}
			int r = (colors[index] >> 16) & 0xff;
			int g = (colors[index] >> 8) & 0xff;
			int b = colors[index] & 0xff;
			String color = this.getColor(r, g, b);
			output += color + baseString.charAt(i);
		}
		return output;
	}

	public void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (Exception e) {
			I_prog.logger.error("Couldn't delay: " + e.getMessage());
		}
	}

	public void render3D(I_asset3D asset, int width, int height, int frameX, int frameY, boolean wireFrame,
			boolean culling) {
		this.render3D(new I_Vertex3D(asset.getX(), asset.getY(), asset.getZ()),
				new I_Vertex3D(asset.getRx(), asset.getRy(), asset.getRz()),
				new I_Vertex3D(asset.getScaleX(), asset.getScaleY(), asset.getScaleZ()), asset,
				(float) Math.toRadians(90), width, height, frameX, frameY, wireFrame, culling, true);
	}

	public void render3D(I_asset3D asset, float FieldOfViewFactor, int width, int height, int frameX, int frameY,
			boolean wireFrame,
			boolean culling) {
		this.render3D(new I_Vertex3D(asset.getX(), asset.getY(), asset.getZ()),
				new I_Vertex3D(asset.getRx(), asset.getRy(), asset.getRz()),
				new I_Vertex3D(asset.getScaleX(), asset.getScaleY(), asset.getScaleZ()), asset, FieldOfViewFactor,
				width, height, frameX, frameY, wireFrame, culling, true);
	}

	public void render3D(I_Vertex3D pos, I_Vertex3D rot, I_Vertex3D scale, I_asset3D asset, float FieldOfViewFactor,
			int width, int height, int frameX, int frameY,
			boolean wireFrame,
			boolean culling, boolean zCull) {
		List<I_face> faces = asset.copyFaces();

		float x, y, z, rotationX, rotationY, rotationZ;
		x = pos.getX();
		y = pos.getY();
		z = pos.getZ();
		rotationX = rot.getX();
		rotationY = rot.getY();
		rotationZ = rot.getZ();

		for (I_face face : faces) {
			face = face.rotate(rotationX, rotationY, rotationZ);

			// continue if face is backfacing; using tmpVertexNormals
			if (culling) {
				try {
					I_Vertex3D normal = face.getVertexNormal(0);
					if (normal.getY() > 0)
						continue;
				} catch (Exception e) {
				}
			}
			if (wireFrame)
				for (int i = 0; i < face.getVertexCount(); i++) {
					// create all edges of the face
					int pointCount = face.getVertexCount();
					I_Vertex3D vertex1 = face.getVertex(i);
					I_Vertex3D vertex2 = face.getVertex((i + 1) % pointCount);

					vertex1.add(new I_Vertex3D(x, y, z));
					vertex2.add(new I_Vertex3D(x, y, z));

					vertex1 = vertex1.calculatePerspective(FieldOfViewFactor, vertex1.getZ());
					vertex2 = vertex2.calculatePerspective(FieldOfViewFactor, vertex2.getZ());

					// if z is negative meaning that the vertex is behind the camera continue the
					// loop
					if ((vertex1.getZ() < 0 || vertex2.getZ() < 0) && zCull)
						continue;

					int screenX1, screenY1, screenX2, screenY2;
					screenX1 = (int) ((vertex1.getX() * width) / (2 * vertex1.getZ()) + width / 2);
					screenY1 = (int) ((vertex1.getY() * height) / (2 * vertex1.getZ()) + height / 2);
					screenX2 = (int) ((vertex2.getX() * width) / (2 * vertex2.getZ()) + width / 2);
					screenY2 = (int) ((vertex2.getY() * height) / (2 * vertex2.getZ()) + height / 2);

					this.setText(1, 5, "x: " + vertex1.getX() + " y: " + vertex1.getY() + " z: " + vertex1.getZ());
					this.setText(1, 6, "x: " + vertex2.getX() + " y: " + vertex2.getY() + " z: " + vertex2.getZ());

					this.setText(1, 7, "sx: " + screenX1 + " sy: " + screenY1);
					this.setText(1, 8, "sx: " + screenX2 + " sy: " + screenY2);
					this.drawLine(screenX1, screenY1, screenX2, screenY2, I_colors.Color.White);
				}
			else {
				List<I_Vertex2D> outputPoints = new ArrayList<I_Vertex2D>();

				for (int i = 0; i < face.getVertexCount(); i++) {
					// create all edges of the face
					I_Vertex3D vertex1 = face.getVertex(i);

					vertex1.add(new I_Vertex3D(x, y, z));

					vertex1 = vertex1.calculatePerspective(FieldOfViewFactor, vertex1.getZ());

					if (vertex1.getZ() < 0 && zCull)
						continue;

					float screenX1, screenY1;
					screenX1 = (int) ((vertex1.getX() * width) / (2 * vertex1.getZ()) + width / 2);
					screenY1 = (int) ((vertex1.getY() * height) / (2 * vertex1.getZ()) + height / 2);
					outputPoints.add(new I_Vertex2D(screenX1, screenY1));
				}

				// get the color of the face
				I_texture material = face.getMaterial();
				I_colors.Color color = I_colors.Color.White;

				if (material != null) {
					float[] Kd = material.getKd();
					int tmp = 20;
					int col = (int) (Kd[0] * 255 + tmp) << 16 | (int) (Kd[1] * 255 + tmp) << 8
							| (int) (Kd[2] * 255 + tmp);
					color.setColor(col);
				}
				// fill polygon
				I_Vertex2D[] points = outputPoints.toArray(new I_Vertex2D[outputPoints.size()]);
				this.fillPolygon(points, color);
			}
		}
	}

	public void fillPolygon(I_Vertex2D[] points, I_colors.Color color) {
		int minX = Integer.MAX_VALUE;
		int minY = Integer.MAX_VALUE;
		int maxX = Integer.MIN_VALUE;
		int maxY = Integer.MIN_VALUE;

		for (int i = 0; i < points.length; i++) {
			int x = (int) points[i].getX();
			int y = (int) points[i].getY();

			if (x < minX)
				minX = x;
			if (x > maxX)
				maxX = x;
			if (y < minY)
				minY = y;
			if (y > maxY)
				maxY = y;
		}

		int dx = maxX - minX;
		int dy = maxY - minY;

		if (dx < 0 || dy < 0)
			return;
		if (dx > this.getWidth() || dy > this.getHeight())
			return;

		for (int y = minY; y <= maxY; y++) {
			for (int x = minX; x <= maxX; x++) {
				if (x < 0 || x >= this.getWidth() || y < 0 || y >= this.getHeight())
					continue;
				if (isPointInsidePolygon(x, y, points)) {
					this.screen[x][y] = color.getString() + "s";
				}
			}
		}
	}

	private boolean isPointInsidePolygon(int x, int y, I_Vertex2D[] cornersOfPolygon) {
		int i, j;
		boolean c = false;
		for (i = 0, j = cornersOfPolygon.length - 1; i < cornersOfPolygon.length; j = i++) {
			if (((cornersOfPolygon[i].getY() > y) != (cornersOfPolygon[j].getY() > y)) &&
					(x < (cornersOfPolygon[j].getX() - cornersOfPolygon[i].getX()) * (y - cornersOfPolygon[i].getY())
							/ (cornersOfPolygon[j].getY() - cornersOfPolygon[i].getY()) + cornersOfPolygon[i].getX())) {
				c = !c;
			}
		}
		return c;

	}

	public void drawLine(float x1, float y1, float x2, float y2) {
		this.drawLine((int) x1, (int) y1, (int) x2, (int) y2);
	}

	public void drawLine(int x1, int y1, int x2, int y2, I_colors.Color color) {
		int dx = Math.abs(x2 - x1);
		int dy = Math.abs(y2 - y1);

		if (dx > this.getWidth() || dy > this.getHeight())
			return;

		int sx = x1 < x2 ? 1 : -1;
		int sy = y1 < y2 ? 1 : -1;
		int err = dx - dy;

		while (x1 != x2 || y1 != y2) {
			double angle = Math.atan2(y2 - y1, x2 - x1);
			char ch = getCharacterForAngle(angle);

			if (x1 >= 0 && x1 < this.getWidth() && y1 >= 0 && y1 < this.getHeight()) {
				this.setText(x1, y1, color.getString() + ch);
			}

			int e2 = 2 * err;
			if (e2 > -dy) {
				err -= dy;
				x1 += sx;
			}
			if (e2 < dx) {
				err += dx;
				y1 += sy;
			}
		}
	}

	public I_Vertex2D[] getPolygonPoints(I_Vertex2D[] points) {
		List<I_Vertex2D> outputPoints = new ArrayList<I_Vertex2D>();
		for (int i = 0; i < points.length; i++) {
			I_Vertex2D[] linePoints = this.getLinePoints(points[i].getX(), points[i].getY(),
					i + 1 >= points.length ? points[0].getX() : points[i + 1].getX(),
					i + 1 >= points.length ? points[0].getY() : points[i + 1].getY());
			java.util.Collections.addAll(outputPoints, linePoints);
		}
		return outputPoints.toArray(new I_Vertex2D[outputPoints.size()]);
	}

	public I_Vertex2D[] getLinePoints(int x1, int y1, int x2, int y2) {
		List<I_Vertex2D> outputPoints = new ArrayList<I_Vertex2D>();

		int dx = Math.abs(x2 - x1);
		int dy = Math.abs(y2 - y1);
		int sx = x1 < x2 ? 1 : -1;
		int sy = y1 < y2 ? 1 : -1;
		int err = dx - dy;

		while (x1 != x2 || y1 != y2) {
			if (x1 >= 0 && x1 < this.getWidth() && y1 >= 0 && y1 < this.getHeight()) {
				outputPoints.add(new I_Vertex2D((float) x1, (float) x2));
			}

			int e2 = 2 * err;
			if (e2 > -dy) {
				err -= dy;
				x1 += sx;
			}
			if (e2 < dx) {
				err += dx;
				y1 += sy;
			}
		}
		return outputPoints.toArray(new I_Vertex2D[outputPoints.size()]);
	}

	public I_Vertex2D[] getLinePoints(float x1, float y1, float x2, float y2) {
		return this.getLinePoints((int) x1, (int) y1, (int) x2, (int) y2);
	}

	private char getCharacterForAngle(double angle) {
		double normalizedAngle = angle % (2 * Math.PI);

		if (normalizedAngle >= -Math.PI / 8 && normalizedAngle < Math.PI / 8)
			return '-';
		else if (normalizedAngle >= Math.PI / 8 && normalizedAngle < 3 * Math.PI / 8)
			return '\\';
		else if (normalizedAngle >= 3 * Math.PI / 8 && normalizedAngle < 5 * Math.PI / 8)
			return '|';
		else if (normalizedAngle >= 5 * Math.PI / 8 && normalizedAngle < 7 * Math.PI / 8)
			return '/';
		else if (normalizedAngle >= 7 * Math.PI / 8 || normalizedAngle < -7 * Math.PI / 8)
			return '-';
		else if (normalizedAngle >= -7 * Math.PI / 8 && normalizedAngle < -5 * Math.PI / 8)
			return '/';
		else if (normalizedAngle >= -5 * Math.PI / 8 && normalizedAngle < -3 * Math.PI / 8)
			return '|';
		else
			return '/';
	}

	public void resetScreen() {
		this.screen = new String[this.getWidth()][this.getHeight()];
	}

	public final String LightGray = this.getColor(0xd0d0d0);
}

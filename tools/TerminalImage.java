import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.*;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;

public class TerminalImage {
    public static void main(String[] args) throws Exception {
        String mode = args[0];
        BufferedImage image = new BufferedImage(500, 250, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 500, 250);
        draw(g, "T1", 40);
        if (mode.equals("update") || mode.equals("final")) {
            draw(g, "T2", 270);
        }
        g.dispose();

        ImageWriter writer = ImageIO.getImageWritersByFormatName("png").next();
        IIOMetadata metadata = writer.getDefaultImageMetadata(new ImageTypeSpecifier(image), null);
        if (mode.equals("meta") || mode.equals("final")) {
            IIOMetadataNode entry = new IIOMetadataNode("tEXtEntry");
            entry.setAttribute("keyword", "Author");
            entry.setAttribute("value", "Airport project");
            IIOMetadataNode text = new IIOMetadataNode("tEXt");
            text.appendChild(entry);
            IIOMetadataNode root = new IIOMetadataNode("javax_imageio_png_1.0");
            root.appendChild(text);
            metadata.mergeTree("javax_imageio_png_1.0", root);
        }

        new File("resources").mkdirs();
        File file = new File("resources/airport-terminal.png");
        file.delete();
        try (var out = ImageIO.createImageOutputStream(file)) {
            writer.setOutput(out);
            writer.write(new IIOImage(image, null, metadata));
        }
        System.out.println("Image: " + mode);
    }

    private static void draw(Graphics2D g, String name, int x) {
        g.setColor(new Color(40, 90, 160));
        g.fillRect(x, 60, 190, 130);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 40));
        g.drawString(name, x + 70, 140);
    }
}
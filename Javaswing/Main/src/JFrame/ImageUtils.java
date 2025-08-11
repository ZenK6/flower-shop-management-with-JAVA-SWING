// File: JFrame/ImageUtils.java
package JFrame;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.net.URL;

public class ImageUtils {

    /**
     * Tải hình ảnh từ tài nguyên và thay đổi kích thước.
     * @param path Đường dẫn đến hình ảnh (ví dụ: "/images/icon.png")
     * @param width Chiều rộng mong muốn
     * @param height Chiều cao mong muốn
     * @return ImageIcon đã được thay đổi kích thước, hoặc null nếu không tìm thấy ảnh
     */
    public static ImageIcon loadImageIcon(String path, int width, int height) {
        try {

            URL imgURL = ImageUtils.class.getResource(path);
            if (imgURL != null) {
                ImageIcon originalIcon = new ImageIcon(imgURL);
                Image img = originalIcon.getImage();
                Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(scaledImg);
            } else {
                System.err.println("Không tìm thấy tài nguyên ảnh: " + path);
                return null;
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi tải hoặc thay đổi kích thước ảnh: " + path + " - " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
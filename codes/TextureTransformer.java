import java.util.Arrays;

public class TextureTransformer {
    
    public static int[][] getFinalImage(int[][] image, int rotation, int verticalFlip, int horizontalFlip) {
        int n = image.length;
        int[][] current = new int[n][n];
        
        // Deep copy the original matrix
        for (int i = 0; i < n; i++) {
            current[i] = Arrays.copyOf(image[i], n);
        }

        // 1. Apply Clockwise Rotation
        if (rotation != 0) {
            int[][] rotated = new int[n][n];
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (rotation == 90) {
                        rotated[c][n - 1 - r] = current[r][c];
                    } else if (rotation == 180) {
                        rotated[n - 1 - r][n - 1 - c] = current[r][c];
                    } else if (rotation == 270) {
                        rotated[n - 1 - c][r] = current[r][c];
                    }
                }
            }
            current = rotated;
        }

        // 2. Apply Vertical Flip (Reverse rows)
        if (verticalFlip == 1) {
            for (int r = 0; r < n / 2; r++) {
                int[] temp = current[r];
                current[r] = current[n - 1 - r];
                current[n - 1 - r] = temp;
            }
        }

        // 3. Apply Horizontal Flip (Reverse columns within each row)
        if (horizontalFlip == 1) {
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n / 2; c++) {
                    int temp = current[r][c];
                    current[r][c] = current[r][n - 1 - c];
                    current[r][n - 1 - c] = temp;
                }
            }
        }

        return current;
    }

    public static void main(String[] args) {
        int[][] inputImage = {
            {1, 0, 0},
            {0, 1, 1},
            {0, 0, 1}
        };

        int[][] result = getFinalImage(inputImage, 270, 0, 1);

        // Expected output:
        // [1, 1, 0]
        // [0, 1, 0]
        // [0, 0, 1]
        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}

// public class binarryAndDecimal {
//     public static int Dec(int b) {
//         int dec = 0;
//         int po = 0;
//         while (b > 0) {
//             int ld = b % 10;
//             dec = dec + ld * (int)Math.pow(2, po);
//             b = b / 10;
//             po++;
//         }
//         return dec;
//     }
//     public static void main(String[] args) {
//         int b = 101;
//         System.out.println(Dec(b));
//     }
// }


//decimal to binarry
public class binarryAndDecimal {
    public static int Bin(int d) {
        int bin = 0;
        int po = 0;
        while (d > 0) {
            int rem = d%2;
            bin = bin + rem * (int)Math.pow(10, po);
            d = d / 2;
            po++;
        }
        return bin;
    }
    public static void main(String[] args) {
        int d = 16;
        System.out.println(Bin(d));
    }
}

import java.util.ArrayList;
import java.util.Arrays;

public class Comparison {
    private final String tableFormat = "| %-30s| %-20s| %-20s|\n";
    private final String dividerStr = "+-------------------------------+---------------------+---------------------+";

    public static double nanoToMilli(long val) {
        return (double)val / 1_000_000.0;
    }

    public static final Integer[] arrays() {
        Integer[] numbers = {
        907, 731, 644, 693, 81, 473, 765, 517, 866, 699, 213, 460, 468, 41, 62, 485, 917, 811, 451, 148,
        712, 176, 791, 984, 334, 450, 575, 729, 190, 625, 978, 861, 439, 518, 905, 409, 952, 164, 136, 490,
        430, 833, 27, 563, 945, 693, 602, 22, 444, 237, 963, 304, 672, 720, 70, 300, 402, 260, 406, 957,
        47, 22, 0, 362, 879, 901, 271, 166, 783, 560, 872, 509, 166, 506, 195, 571, 991, 443, 432, 327,
        326, 361, 231, 220, 179, 52, 120, 140, 871, 582, 537, 64, 705, 561, 21, 974, 575, 558, 882, 919,
        265, 781, 549, 976, 739, 937, 776, 394, 624, 67, 126, 624, 956, 522, 310, 1, 470, 441, 408, 685,
        77, 896, 744, 485, 258, 140, 610, 809, 479, 993, 13, 369, 29, 270, 902, 930, 124, 173, 162, 846,
        875, 669, 576, 496, 441, 761, 491, 944, 342, 361, 229, 880, 710, 270, 796, 679, 206, 751, 973, 961,
        488, 286, 552, 113, 784, 666, 82, 471, 4, 954, 796, 137, 989, 863, 889, 65, 62, 971, 437, 840,
        668, 659, 954, 626, 278, 930, 511, 273, 313, 972, 96, 89, 703, 189, 495, 813, 749, 712, 748, 106,
        534, 207, 20, 888, 318, 424, 580, 274, 764, 528, 269, 334, 256, 284, 533, 795, 14, 285, 245, 363,
        10, 600, 895, 800, 315, 20, 687, 89, 382, 823, 472, 405, 753, 272, 314, 630, 166, 456, 70, 890,
        796, 711, 266, 573, 48, 732, 694, 35, 981, 746, 310, 140, 671, 34, 416, 296, 877, 440, 960, 439,
        110, 481, 418, 735, 245, 59, 112, 516, 815, 939, 825, 811, 439, 40, 70, 813, 450, 192, 844, 948,
        509, 32, 641, 751, 57, 330, 385, 909, 408, 477, 716, 86, 35, 909, 35, 18, 710, 271, 315, 828,
        88, 456, 935, 55, 853, 565, 215, 103, 593, 551, 173, 967, 588, 76, 677, 486, 791, 529, 683, 413,
        336, 65, 942, 267, 383, 92, 0, 427, 492, 54, 601, 159, 356, 615, 821, 836, 467, 561, 560, 715,
        580, 811, 499, 605, 951, 654, 754, 883, 363, 209, 237, 563, 573, 556, 244, 424, 37, 766, 279, 776,
        448, 821, 993, 988, 681, 863, 651, 643, 505, 175, 33, 315, 320, 636, 510, 578, 1, 237, 552, 633,
        572, 27, 571, 316, 731, 82, 517, 928, 451, 550, 705, 801, 486, 955, 784, 273, 315, 378, 10, 416,
        237, 354, 639, 973, 579, 478, 892, 952, 98, 899, 912, 421, 138, 709, 191, 154, 815, 279, 542, 8,
        673, 361, 149, 677, 835, 487, 296, 274, 968, 53, 533, 68, 959, 234, 987, 807, 335, 226, 888, 272,
        953, 628, 66, 767, 362, 197, 364, 421, 951, 404, 630, 123, 642, 984, 849, 674, 309, 840, 972, 946,
        401, 877, 462, 290, 466, 513, 288, 468, 466, 945, 63, 748, 398, 580, 170, 522, 659, 520, 725, 439,
        137, 977, 346, 889, 676, 103, 195, 427, 46, 426, 670, 414, 566, 864, 499, 563, 0, 202, 445, 762,
        484, 354, 423, 317, 499, 72, 745, 85, 461, 710, 697, 30, 911, 380, 169, 137, 392, 628, 955, 150,
        819, 818, 958, 468, 117, 549, 574, 685, 501, 877, 481, 930, 772, 133, 236, 739, 149, 368, 520, 113,
        618, 257, 351, 365, 735, 65, 207, 436, 516, 162, 14, 584, 333, 201, 996, 420, 986, 944, 212, 631,
        523, 181, 94, 872, 524, 107, 362, 21, 400, 229, 187, 130, 587, 756, 669, 289, 728, 256, 221, 553,
        428, 715, 325, 579, 293, 717, 145, 107, 146, 406, 339, 400, 107, 679, 846, 511, 151, 709, 989, 803,
        969, 698, 469, 515, 137, 418, 862, 644, 5, 771, 77, 512, 502, 997, 144, 288, 286, 4, 64, 575,
        149, 746, 495, 286, 112, 383, 193, 375, 33, 406, 747, 703, 72, 709, 893, 717, 622, 926, 206, 641,
        496, 338, 395, 531, 617, 135, 662, 861, 909, 352, 285, 691, 656, 910, 944, 205, 475, 118, 180, 365,
        756, 613, 40, 184, 466, 499, 516, 128, 816, 155, 651, 299, 327, 778, 810, 804, 120, 527, 744, 83,
        477, 34, 277, 653, 462, 433, 147, 604, 970, 652, 659, 61, 868, 848, 47, 571, 953, 226, 199, 77,
        232, 64, 462, 70, 142, 886, 176, 564, 714, 953, 505, 582, 720, 727, 531, 840, 479, 522, 147, 693,
        655, 886, 827, 733, 163, 480, 934, 858, 250, 138, 909, 497, 268, 519, 122, 421, 790, 925, 849, 247,
        254, 982, 463, 860, 462, 134, 301, 16, 134, 853, 905, 473, 207, 251, 423, 927, 188, 241, 773, 557,
        974, 570, 92, 576, 65, 486, 362, 788, 869, 243, 730, 423, 608, 780, 369, 231, 822, 634, 544, 683,
        349, 163, 903, 707, 943, 811, 355, 588, 982, 195, 598, 263, 333, 294, 301, 957, 778, 782, 758, 886,
        838, 798, 467, 432, 619, 498, 255, 854, 995, 774, 41, 661, 997, 511, 391, 189, 235, 579, 724, 606,
        572, 951, 636, 752, 612, 684, 605, 550, 772, 299, 447, 443, 217, 257, 248, 818, 245, 29, 205, 25,
        42, 948, 540, 732, 608, 640, 574, 102, 127, 417, 119, 17, 620, 626, 691, 236, 962, 522, 214, 538,
        928, 782, 103, 116, 538, 49, 243, 222, 329, 242, 405, 187, 923, 923, 366, 546, 996, 887, 0, 456,
        20, 403, 702, 581, 682, 836, 827, 737, 1, 75, 741, 547, 76, 552, 565, 64, 216, 864, 168, 789,
        978, 772, 301, 534, 510, 874, 78, 926, 627, 79, 357, 235, 273, 378, 672, 971, 388, 695, 987, 426,
        647, 873, 324, 311, 797, 339, 666, 979, 755, 229, 905, 37, 926, 430, 212, 614, 466, 668, 435, 613,
        16, 700, 459, 932, 293, 10, 684, 689, 106, 645, 692, 316, 831, 860, 861, 608, 17, 89, 107, 569,
        939, 867, 243, 729, 394, 536, 249, 913, 566, 469, 498, 925, 376, 207, 171, 677, 286, 719, 615, 184,
        209, 765, 365, 462, 1, 626, 725, 961, 131, 513, 69, 512, 600, 413, 546, 292, 707, 198, 70, 646
        };

        return numbers;
    }

    public void main(String[] args) {
        ArrayOperations<Integer> arrayOperation = new ArrayOperations<>(arrays());
        ArrayListOperations<Integer> arrayListOperations = new ArrayListOperations<>(new ArrayList<>(Arrays.asList(arrays())));

        double[] traverseTime = this.traverse(arrayOperation, arrayListOperations);

        System.out.println(dividerStr);
        System.out.printf(tableFormat, "Operation", "Array", "ArrayList");
        System.out.println(dividerStr);

        System.out.printf(tableFormat, "Traversal", String.format("%.8fms", traverseTime[0]), String.format("%.8fms", traverseTime[1]));
        this.linearSearch(arrayOperation, arrayListOperations);
        this.insert(arrayOperation, arrayListOperations);
        this.binarySearch(arrayOperation, arrayListOperations);
        this.remove(arrayOperation, arrayListOperations);
        this.sort(arrayOperation, arrayListOperations);


        System.out.println(dividerStr);
    }

    private double[] traverse(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long a = time(() -> {
            System.out.println("Array Traversal: "+array.traversal());
        });

        long al = time(() -> {
            System.out.println("ArrayList Traversal: "+array.traversal());
        });

        return new double[]{nanoToMilli(a), nanoToMilli(al)};

    }

    private void linearSearch(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long a = time(() -> {
            array.linearSearch(666);
        });
        long al = time(() -> {
            arrayList.linearSearch(666);
        });

        System.out.printf(tableFormat, "Linear Search", String.format("%.8fms", nanoToMilli(a)), String.format("%.8fms", nanoToMilli(al)));
    }

    private void insert(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long a = time(() -> {
            array.insert(500, 25);
        });

        long al = time(() -> {
            arrayList.insert(500, 25);
        });

        System.out.printf(tableFormat, "Insert", String.format("%.8fms", nanoToMilli(a)), String.format("%.8fms", nanoToMilli(al)));
    }

    private void binarySearch(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long arrayOperationTime = time(() -> {
            array.binarySearch(666);
        });

        long arrayListOperationTime = time(() -> {
            arrayList.binarySearch(666);
        });

         System.out.printf(tableFormat, "Binary Search",
             String.format("%.8fms", nanoToMilli(arrayOperationTime)),
             String.format("%.8fms", nanoToMilli(arrayListOperationTime))
         );
    }

    private void remove(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long a = time(() -> {
            array.remove(765);
        });

        long al = time(() -> {
            arrayList.remove(765);
        });

        System.out.printf(tableFormat, "Remove at index", String.format("%.8fms", nanoToMilli(a)), String.format("%.8fms", nanoToMilli(al)));
    }

    private void sort(ArrayOperations<Integer> array, ArrayListOperations<Integer> arrayList) {
        long a = time(() -> {
            array.sort();
        });

        long al = time(() -> {
            arrayList.sort();
        });

        System.out.printf(tableFormat, "Built in sort", String.format("%.8fms", nanoToMilli(a)), String.format("%.8fms", nanoToMilli(al)));
    }


    private static long time(Runnable fn) {
        long start = System.nanoTime();
        fn.run();
        long end = System.nanoTime();
        long elapsed = end - start;

        return elapsed;
    }
}

public class SingletonClass {
    static class Solution {
        private Solution() {
        }

        static Solution s = new Solution();

        static Solution getSolution() {
            return s;
        }
    }

    public class singleton_class {
        public static void main(String[] args) {
            System.out.println("Main starts");
            Solution s = Solution.getSolution();
            System.out.println(s.hashCode());
            Solution s1 = Solution.getSolution();
            System.out.println(s1.hashCode());
            Solution s2 = Solution.getSolution();
            System.out.println(s2.hashCode());
            System.out.println("Main ends");
        }

    }
}
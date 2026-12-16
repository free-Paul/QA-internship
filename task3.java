public class HomeTask {
    public static void main(String[] args) {
        int count = 9;
        boolean is_search = true;
        
        while (is_search) {
            count++;
            
            if (count % 2 == 0) {
                continue;
            } 
            if (count % 7 == 0) {
                System.out.println(count);
                is_search = false;
            }
        }
    }
}

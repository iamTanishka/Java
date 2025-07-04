public class InnerclassDemo {
    void run(){
        System.out.println("outer class");
    }

    public static void main(String[] args) {

    }
    class innerclass{
        void run(){
            System.out.println("inner class");
        }
        public void main(String[] args){
            innerclass ob=new innerclass();
            ob.run();
        }
    }
}

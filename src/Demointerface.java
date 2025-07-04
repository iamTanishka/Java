public interface Demointerface {
    void run();
    void eat(int age);
    int age=90;
    static void main(String [] args){
        Demointerface ob=new Demointerface() {
            @Override
            public void run() {
              System.out.println("Running");
            }
            @Override
            public void eat(int age) {
            }
        };
        ob.run();
    }
}
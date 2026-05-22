public class Factory {
    private Allwork allwork;

    public Allwork getAllwork() {
        return allwork;
    }

    public void setAllwork(Allwork allwork) {
        this.allwork = allwork;
    }

    public void work(){
        System.out.println("开始生产");
        this.allwork.work();
    }

}


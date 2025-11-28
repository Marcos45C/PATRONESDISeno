package Singleton.ejemploYoutube;

public class Versiob {
    private final int major;

    private final int minor;

    private final int revision;

    private static final Versiob instance =  new Versiob();

   private  Versiob(){
       this.major=1;
       this.minor=0;
       this.revision=0;
   }

    public static Versiob getInstance() {
        return instance;
    }

    @Override
    public String toString(){ return major+ "-" + minor+ "-"+ revision + "-";}

}

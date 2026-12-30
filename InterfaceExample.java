
package interfaceexample;

class Phone
{
    public void call()
    {
        System.out.println(" phone call...");
    }
    public void sms()
    {
        System.out.println("phone sms send...");
    }
}

interface Camera
{
    public void click();
    public void record();
}

interface MusicPlayer
{
    public void play();
    public void pause();
    public void next();
            
}

class Smartphone extends Phone implements Camera, MusicPlayer
{
    public void call()
    {
        System.out.println("smartphone call...");
    }
    
   
    public void sms()
    {
        System.out.println("smartphone sms send...");
    }
    public void click()
    {
        System.out.println("Click picture...");
    }
    public void record()
    {
        System.out.println("Start recoding...");
    }
    public void play()
    {
        System.out.println("smartphone music play...");
    }
    public void pause()
    {
        System.out.println("smartphone music pause...");
    }
    public void next()
    {
        System.out.println("smartphone music change...play next music");
    }
    
}


public class InterfaceExample {

    
    public static void main(String[] args) {
        
        Smartphone s = new Smartphone();
        
        Phone p = new Smartphone();

        Camera c = new Smartphone();

        MusicPlayer m = new Smartphone();
        s.call();
        s.sms();
        s.click();
        s.record();
        s.play();
        s.pause();
        s.next();
        
    }
    
}

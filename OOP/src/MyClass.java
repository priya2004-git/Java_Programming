public class MyClass {

//    we have to assign variables with private because we avoid direct change from objects.
    private String anime;
    private String mainCharacter;

//    constructer name should be equals to class name
//    and this keyword is used to assign the data to the variables define in the class.

    MyClass(String anime,String mainCharacter){
        this.anime=anime;
        this.mainCharacter=mainCharacter;
    }

    public void setAnime(String anime){
        this.anime=anime;
    }

    public String getAnime(){
        return anime;
    }

    public void setMainCharacter(String mainCharacter){
        this.mainCharacter=mainCharacter;
    }

    public String getMainCharacter(){
        return mainCharacter;
    }
//     kept the method names as small as possible and method name should describe about verb(action).
    public void printMainCharacter(){
        System.out.println("Main Charater of "+anime+" anime is "+mainCharacter);
    }
}

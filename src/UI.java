import java.util.Scanner; 

	 

//  画⾯表⽰と⼊⼒ 
public class UI { 
        public static void printTitle() { 
                System.out.println("===  ペット育成シミュレーション：ソダテル ==="); 
        } 

 

        public static void waitStart(Scanner sc) {  
                boolean startFlag = false;   
                while (!startFlag) { 
                        System.out.print("「1」を押してゲームスタート  > ");    
                        int key = sc.nextInt();   

 

                        if (key == 1) {   
                                startFlag = true; 
                        } else {   
                        System.out.println("1 キーを押してください。");  
                        } 
                } 
        } 

 

        public static String inputName(Scanner sc) {   
                System.out.print("はじめに、ペットの名前を⼊⼒してください  > ");    
                return sc.next();   
        } 

 

        public static void printMenu() { 
                System.out.println("--------------------------------");   
                System.out.println("所持⾦：" + Pet.getOwnerMoney() + "円");   
                System.out.println("1:  ごはんをあげる    2:  遊ぶ    3:  休ませる    4:  働か せる    5:  観察する    9:  終了"); 
                System.out.print(">  コマンドを選んでください：");   
        }
        public static void printLine(String msg) {  
            System.out.println(msg); 
        } 
        public static int chooseFoodGrade(Scanner sc) { 
            printLine("【ごはんのランクを選んでください】"); //①  
            printLine("1:  並      2:  上      3:  特上"); 
            System.out.print (">  番号を⼊⼒："); 
            int g = sc.nextInt(); //② 
            if (g < 1 || g > 3) { //③ 
                    printLine("1〜3 を⼊⼒してください。（今回は「並(1)」にしま す）"); 
                    return 1; 
            } 
            return g; //④ 
        }

	}


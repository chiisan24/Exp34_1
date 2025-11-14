
public class Pet {
	private String name;      //  名前 
    private int energy;        //  元気（0〜100） 
    private int hunger;        //  満腹度（0〜100）  
    private int mood;            //  機嫌（0〜100） 
    private int foodCost;    //  餌のコスト（円） 



    //  飼い主の所持⾦（共有） 
    private static int ownerMoney = 1000; 



    public Pet(String name) {  
            this.name = name; 
            this.energy = 60; 
            this.hunger = 60; 
            this.mood = 60; 
            this.foodCost = 120; 
    } 



    //  所持⾦の参照⽤（UI から表⽰に使う）  
    public static int getOwnerMoney() { 
            return ownerMoney; 
    } 



    //  ⾃⼰紹介：ゲームスタート時に挨拶をする 
    public void selfIntro() { 
            UI.printLine("こんにちは！わたしは「" + name + "」です。よろしくね！！"); 
    } 



    //  ごはん：満腹度上昇＋体⼒減少 
    public void feed() { 
            ownerMoney = ownerMoney - foodCost;    
            hunger = hunger + 25; 
            energy = energy - 10;   
            UI.printLine(name + "はおいしそうにごはんを⾷べた！（-" + foodCost
            		+ "円）");   
            checkGameOver(); 
    } 
    public void feed(int grade) {
    	int cost;
    	switch(grade) {//nami
	    	case 1 ->{
	    		hunger = hunger + 15;
	    		cost = foodCost;
	    		
	    	}
	    	case 2 ->{//zyou
	    		hunger = hunger + 35;
	    		cost = (foodCost*2);
	    		
	    	}
	    	case 3 ->{//tokuzyou
	    		hunger = hunger + 50;
	    		cost =  (foodCost*3);
	    		
	    	}
	    	 default -> { //  想定外  →  並と同じ処理  
                 hunger = hunger + 15;   
                 cost = foodCost;   
	    	 }   
    	}
    	ownerMoney = ownerMoney - cost;            //  所持⾦ 
        energy -= 10;                        //  ⾏動ペナルティ：体⼒↓ 
        UI.printLine(name + "は【ランク" + grade + "】のごはんを⾷べた！（-"  
+ cost + "円）"); 
        checkGameOver(); 
    }



    //  遊ぶ：機嫌上昇＋体⼒減少  
    public void play() { 
            mood = mood + 15;   
            energy = energy - 10;   
            UI.printLine(name + "は楽しそうに遊んでいる！");    
            checkGameOver(); 
    } 



    //  休ませる：体⼒回復（唯⼀の例外）  
    public void rest() { 
            energy = energy + 20;   
            UI.printLine(name + "はゆっくり休んで元気を取り戻した。");    
    } 



    //  働かせる：所持⾦上昇＋体⼒減少  
    public void work() { 
            int pay = 200;   
            ownerMoney = ownerMoney + pay;    
            energy = energy - 30;   
            UI.printLine(name + "は⼀⽣けんめい働いて、" + pay + "円をかせいだ！"); // 
            checkGameOver(); 
    } 



    //  観察する：猫アートとパラメータを表⽰  
    public void observe() { 
         String art;
      // ①②疲労 
         if (energy <= 20) { 
                   art = """ 
                                 ／￣￣＼ 
                                 （  ；・ω・）…ねむい 
                                 ||  っ    c 
                                 ||           
                                 ￣Ｕ￣Ｕ 
                                 """; 
         //③空腹 
         } else if (hunger <= 50) { 
                 art = """ 
                                 A____A 
                                 |｀ㅅ´|    ぐぅ… 
                                 |っ    c| 
                                 |          | 
                                 U￣￣U 
                                 """; 
         // ④ご機嫌 
         } else if (energy >= 60 && hunger >= 60 && mood >= 80) {  
                 art = """ 
                                 A____A 
                                 |・ㅅ・|    にゃっ♪ 
                                 |っ    c| 
                                 |    ^    | 
                 				U￣￣U 
                 """; 
// ⑤デフォルト 
				} else { 
				 art = """ 
				                 A____A 
				                 |・ㅅ・|     
				                 |っ    c| 
				                 |          | 
				                 U￣￣U 
				                 """; 
				}     
				UI.printLine(art); 
				UI.printLine("【観察結果】"); 
				UI.printLine("元気：" + energy + "    満腹度：" + hunger + "    機嫌：" 
				+ mood); 
				} 
				         

            		 

            		        //  体⼒チェック：0 以下でゲームオーバー  
            		        private void checkGameOver() { 
            		                if (energy <= 0) { 
            		                        UI.printLine ("--------------------------------"); 
            		                        UI.printLine("⚠ " + name + "は疲れすぎて倒れてしまった…"); 
            		                        UI.printLine("⼊院してしまいました、ゲームオーバーです。ペット は⼤事にしよう。"); 
            		                        System.exit(0); //  プログラム終了 
            		                } 
            		        } 

}

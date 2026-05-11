import java.util.Scanner;
public class Homework14 {

    //编写一个main方法
    public static void main(String[] args) {

        //TOM 和电脑猜拳，需要显示输赢次数
        //规定 石头0 剪刀1 布2
        //要生成 0 ~ n-1 的随机整数：
        //(int)(Math.random() * n) 
        //或者 Random r = new Random(); comGuessNum = r.nextInt(n);

        
        int count_win = 0;
        int count_lose = 0;
        Scanner myScanner = new Scanner(System.in);
        Tom game = new Tom();

        int choose = 3;

        System.out.println("游戏时间！！！玩猜拳，规定 石头0 剪刀1 布2");
        System.out.println("准备好了吗！！");
        System.out.println("-1.我准备好了");
        System.out.println("3.我准备好溜了");
        choose = myScanner.nextInt();

        if(choose == 3) {
            System.out.println("可惜之，看来我们的缘分就到这了，拜拜~");
            System.out.println("但期待下次再见~");
            return;
        }


        //显示胜负
        do{
            if(game.play()) {
                count_win++;
                System.out.println("出卡欸，你赢了");
            } else {
                count_lose++;
                System.out.println("你输了，下把怀挺");
            }

            System.out.println("===========胜负已出===========");
            System.out.println("兄台，继续否？（继续扣3，不想玩扣-1）");
            choose = myScanner.nextInt();

            //检查输入是否合理
            if(choose == 3 || choose == -1) {
                
            } else {
                System.out.println("叫你扣啥，怎么不听话？重新扣");
                choose = myScanner.nextInt();
            }

        }while(choose != -1);
        

        System.out.println("Tom共赢了" + count_win + "把" + "\n" + "输了" + count_lose + "把");


    }
}

class Tom {

    //方法（猜拳游戏）
    public boolean play() {

        Scanner myScanner = new Scanner(System.in);
        int res_com = (int)(Math.random() * 3);
        System.out.println("===========新一把开始了===========");
        System.out.println("电脑出完");
        System.out.println("到你出了");
        int res_tom = myScanner.nextInt();
        if(res_tom == 0 || res_tom == 1 || res_tom == 2) {
           //平局时
            if(res_com == res_tom) {
                if(res_com == 0)System.out.println("你们都出了石头");
                if(res_com == 1)System.out.println("你们都出了剪刀");
                if(res_com == 2)System.out.println("你们都出了布");

                System.out.println("平局，再来一把");
                return play();
            }

            //显示我的结果
            if(res_tom == 0)System.out.println("你出了石头");
            if(res_tom == 1)System.out.println("你出了剪刀");
            if(res_tom == 2)System.out.println("你出了布");

            //显示电脑的结果并判断输赢
            if(res_com == 0 && res_tom == 1) {
                System.out.println("电脑出了石头");
                return false;
            } else if(res_com == 0 && res_tom == 2) {
                System.out.println("电脑出了石头");
                return true;
            } 

            if(res_com == 1 && res_tom == 0) {
                System.out.println("电脑出了剪刀");
                return true;
            } else if(res_com == 1 && res_tom == 2) {
                System.out.println("电脑出了剪刀");
                return false;
            }

            if(res_com == 2 && res_tom == 1) {
                System.out.println("电脑出了布");
                return true;
            } else if(res_com == 2 && res_tom == 0) {
                System.out.println("电脑出了布");
                return false;
            }

        } else {
            System.out.println("叫你扣啥，怎么不听话？重新扣");
            return play();
        }
            
        
        return true;

    }
}




import java.lang.Math;
public class day1testccode{
  public static void main(String[] args){


    String input = "L68\r\n" + //
            "L30\r\n" + //
            "R48\r\n" + //
            "L5\r\n" + //
            "R60\r\n" + //
            "L55\r\n" + //
            "L1\r\n" + //
            "L99\r\n" + //
            "R14\r\n" + //
            "L82";




/*There is a dial from 0->99
I have instructions to go left and right along the dial
Case 1: In between 0-99
Case 2: left of 0 -> 99
Case 3: right of 99 -> 0 */

//1. Put each instruction into an array
//2. Assign dial arrow variable = 50
//3. Extract number from each array index
//4. Convert String instruction number to int
//5. If left:
//    -subtract instruction number to dial arrow
//    -if dial reaches 0, change dial arrow to 99
//    -if dial reaches 99, change dial arrow to 0
//6. If right:
//    -add instruction number to dial arrow
//    -if dial reaches 99, change dial arrow to 0
//    
//7. initialize count = 0
//8. Count how many times dial arrow = 0
//9. print the dial


/* Example:
L68 a[0]
L30 a[1]
R48 a[2]
L5 a[3]
R60 a[4]
L55 a[5]
L1 a[6]
L99 a[7]
R14 a[8]
L82 a[9]



1. Formula for crossing 0 going left:

50-50 = 0
50-51 = -1 -> 1 + 98 -> 99 
50-52 = -2 -> 2 + 96 -> 98 
50-53 = -3 -> 3 + 94 -> 97  
50-54 = -4 -> 4 + 92-> 96  
50-55 = -5 -> 5 + 90 -> 95 

dialArrow = 50

dialArrow - 51 = -1 (-1) + 98
dialArrow - 52 = -2 (-1) + 96
dialArrow - 53 = -3 (-1) + 94

dialArrow - 51 = -1 (-1) + dialArrow + 48
dialArrow - 52 = -2 (-1) + dialArrow + 46
dialArrow - 53 = -3 (-1) + dialArrow + 44

y:0,2,4,6,...,44,46,48
x:0,1,2,3,...,22,23,24

1. Find slope: 6-4/3-2 = 2/1 = 2 = m
2. Find b
y=mx+b
y=2x+b
(0,0)
0=2(0)+b
0=b
3. y = 2x


dialArrow - 51 = -1 (-1) + dialArrow + 2(24)
dialArrow - 52 = -2 (-1) + dialArrow + 2(23)
dialArrow - 53 = -3 (-1) + dialArrow + 2(22)

dialArrow - 51 = -1 (-1) + dialArrow + 2(2(12))
dialArrow - 52 = -2 (-1) + dialArrow + 2(2(12)-1)
dialArrow - 53 = -3 (-1) + dialArrow + 2(2(12)-2)

dialArrow - 51 = -1 (-1) + dialArrow + 2(2(2(6)))
dialArrow - 52 = -2 (-1) + dialArrow + 2(2(2(6))-1)
dialArrow - 53 = -3 (-1) + dialArrow + 2(2(2(6))-2)


dialArrow - 51 = -1 (-1) + dialArrow + 2(2(2(2(3))))
dialArrow - 52 = -2 (-1) + dialArrow + 2(2(2(2(3)))-1)
dialArrow - 53 = -3 (-1) + dialArrow + 2(2(2(2(3)))-2)



newDialArrowNumber = dialArrow - TURN = ANSWER * -1 + dialArrow + [ [(2^4)*3] - (ANSWER + 1) ]





*/
    String[] instructions = input.split("\\R"); // "\\R" -> Any line break 

    int dialArrow = 50;
    int zeroCount = 0;
    for(int i = 0; i < instructions.length; i++){
      String leftOrRight = instructions[i].substring(0,1); //Tells you L or R
      
      //TURN ARROW LEFT
      if(leftOrRight.equals("L")){
        String num = instructions[i].substring(1); //Tells you the turning distance
        int TURN = Integer.parseInt(num); // Turning distance as a num
        int ANSWER = dialArrow-TURN;
        dialArrow = (ANSWER * (-1)) + dialArrow + ( ( (int)(Math.pow(2,4)) * 3 ) - (ANSWER + 1) );

        if(dialArrow == 0){
          zeroCount++;
        }

          
        }
        //TURN ARROW RIGHT
      else{
        System.out.println("RIGHT!");
      }
      }
      
    }

    
    /*
    
    */
    


  }

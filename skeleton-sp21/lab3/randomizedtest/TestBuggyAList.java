package randomizedtest;

import edu.princeton.cs.algs4.StdRandom;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Created by hug.
 */
public class TestBuggyAList {
  // YOUR TESTS HERE
   @Test
    public void testBuggyAList() {
       AListNoResizing<Integer> test = new AListNoResizing<>();
       BuggyAList<Integer> buggy = new BuggyAList<>();
       for(int i=0;i<5000;i++){
           int random=StdRandom.uniform(0,4);
           if(random==0){
               int randomnum=StdRandom.uniform(0,4);
               test.addLast(randomnum);
               buggy.addLast(randomnum);
           }else if(random==1){
               int a= test.size();
               int b= buggy.size();
               assertEquals(a,b);
           }else if(random==2){
               if(test.size()>0){
                   int a= test.getLast();
                   int b= buggy.getLast();
                   assertEquals(a,b);
               }

           }else if(random==3){
               if(test.size()>0){
                   assertEquals(test.removeLast(),buggy.removeLast());

               }
           }
       }

   }
}

package CodeReadingAndDubugging;

import java.util.Arrays;
import java.util.List;

public class IntelliJShortcuts {
    static void main(String[] args) {
/*

- alt+enter
  fix the code
  List<Integer> list = Arrays.asList(1, 2, 3);

- f2 --> next error suggetion

-ctrl + e --> open recent file

- ctrl + d --> copy

- ctrl + shift + f
  search anything

- ctrl + shift + a
  search any short cut or any action

- ctrl + alt + L

- ctrl + alt + t
  if we want to surround code with any like if , else , try - catch , etc,..


//---> I'll use shortcuts in daily coding life - learning theory may not enough - this making confusion

*/

        try {
            List<Integer> list = Arrays.asList(1, 2, 3);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}

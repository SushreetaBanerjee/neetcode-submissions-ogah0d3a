class Solution {
    public int[] plusOne(int[] digits) {
        int hold=0;
        for(int i=digits.length-1;i>=0;i--){
            if(digits[i]==9){
                hold=1;
                digits[i]=0;
                
            }
            else{
                digits[i]++;
                hold=0;
                break;
            }
        }
        if(hold ==1){
            int []newArr = new int[digits.length+1];
            newArr[0]=hold;
            for(int i=1;i<newArr.length;i++){
                newArr[i]=digits[i-1];
            }
            return newArr;
        }
        return digits;
    }
}

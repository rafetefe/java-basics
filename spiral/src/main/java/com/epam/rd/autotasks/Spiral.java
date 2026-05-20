package com.epam.rd.autotasks;

class Spiral {
    static int[][] spiral(int rows, int columns) {
        //scan vertical
        int[][] map = new int[rows][columns];

        int i = 0;
        int j = 0;
        int step = 1;
        int finalStep = rows*columns;
        while(step<=finalStep){

            if(map[i][j] == 0){
                map[i][j]=step;
                step++;
            }else{
                if(j<columns-1 && map[i][j+1] == 0){//look right
                    j++;
                } else if (i <rows-1 && map[i+1][j] == 0) {//look down
                    i++;
                }else if (j > 0 && map[i][j-1] == 0){//look left
                    j--;
                }else if(i > 0 && map[i-1][j] == 0){//up until reset point
                    while (i > 0 && map[i-1][j] == 0){
                        i--;
                        map[i][j]=step;
                        step++;
                    }
                }else {
                    columns--;
                    rows--;
                }
            }
        }

        return map;
    }
}

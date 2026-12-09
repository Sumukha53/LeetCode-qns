class Solution {
    class Tri{
        int i,j,v;
        Tri(int i,int j,int v){
            this.i=i;
            this.j=j;
            this.v=v;
        }
    }
    private boolean isValid(int[][] grid,int i,int j){
        return i>=0 && j>=0 && i<grid.length && j<grid[0].length;
    }
    public int minStepsToTarget(int[][] grid, int[] target) {
        Queue<Tri>q=new LinkedList<>();
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] vis=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 && (grid[i][j]&1)==1){
                    q.offer(new Tri(i,j,1));
                    vis[i][j]=true;
                }
                else if(i==n-1 && (grid[i][j]&4)==4){
                    q.offer(new Tri(i,j,1));
                    vis[i][j]=true;
                }
                else if(j==0 && (grid[i][j]&8)==8){
                    q.offer(new Tri(i,j,1));
                    vis[i][j]=true;
                }
                else if(j==m-1 && (grid[i][j]&2)==2){
                    q.offer(new Tri(i,j,1));
                    vis[i][j]=true;

                }
            }
        }
        int[][] dir=new int[][]{{-1,0},{0,1},{1,0},{0,-1}};
        while(!q.isEmpty()){
            Tri top=q.poll();
            int i=top.i,j=top.j;
            if(i==target[0] && j==target[1])return top.v;
            for(int d=0;d<4;d++){
                int ni=i+dir[d][0],nj=j+dir[d][1];
                if(isValid(grid,ni,nj) && !vis[ni][nj] && (grid[i][j]&(1<<d))>0 && (grid[ni][nj]&(1<<((d+2)%4)))>0){
                    q.offer(new Tri(ni,nj,top.v+1));
                    vis[ni][nj]=true;
                }
            }
        }
        return -1;
    }
}
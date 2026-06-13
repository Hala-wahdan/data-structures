package application;

public class AVLTreeNode {
	
	 private Movie movie;
	 private AVLTreeNode left; 
	private AVLTreeNode right; 
	private int height;
	
	public AVLTreeNode(Movie movie){
	this(movie, null, null);
	}
	
	public AVLTreeNode(Movie movie, AVLTreeNode left, AVLTreeNode right){
	this.movie=movie;
	this.left=left;
	this.right=right;
	this.height=0;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public AVLTreeNode getLeft() {
		return left;
	}

	public void setLeft(AVLTreeNode left) {
		this.left = left;
	}

	public AVLTreeNode getRight() {
		return right;
	}

	public void setRight(AVLTreeNode right) {
		this.right = right;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}
	
	

}

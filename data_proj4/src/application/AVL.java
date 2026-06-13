package application;

import java.util.ArrayList;

public class AVL {

    private AVLTreeNode root;

    public AVL() {
        root = null;
    }

   

    private int height(AVLTreeNode e) {
    	
        if (e == null)
            return -1;
        return e.getHeight();
    }

    public int getHeight() {
    	
        return height(root);
    }

    
    private AVLTreeNode findMin(AVLTreeNode node) {
        while (node.getLeft() != null)
            node = node.getLeft();
        return node;
    }

    //rotation methods 

    private AVLTreeNode rotateWithLeftChild(AVLTreeNode k2) {
        AVLTreeNode k1 = k2.getLeft();
        k2.setLeft(k1.getRight());
        k1.setRight(k2);
        k2.setHeight(Math.max(height(k2.getLeft()), height(k2.getRight())) + 1);
        k1.setHeight(Math.max(height(k1.getLeft()), k2.getHeight()) + 1);
        return k1;
    }

    private AVLTreeNode rotateWithRightChild(AVLTreeNode k1) {
        AVLTreeNode k2 = k1.getRight();
        k1.setRight(k2.getLeft());
        k2.setLeft(k1);
        k1.setHeight(Math.max(height(k1.getLeft()), height(k1.getRight())) + 1);
        k2.setHeight(Math.max(height(k2.getRight()), k1.getHeight()) + 1);
        return k2;
    }

    private AVLTreeNode DoubleWithLeftChild(AVLTreeNode k3) {
        k3.setLeft(rotateWithRightChild(k3.getLeft()));
        return rotateWithLeftChild(k3);
    }

    private AVLTreeNode DoubleWithRightChild(AVLTreeNode k1) {
        k1.setRight(rotateWithLeftChild(k1.getRight()));
        return rotateWithRightChild(k1);
    }

    //insert

    public void insert(Movie movie) {
    	
        root = insert(movie, root);
    }

    private AVLTreeNode insert(Movie movie, AVLTreeNode current) {
        
        if (current == null) {
            return new AVLTreeNode(movie);
        }

        int compare = movie.getTitle().compareToIgnoreCase(current.getMovie().getTitle());
        
        if (compare < 0) {
            current.setLeft(insert(movie, current.getLeft()));
            
        } else if (compare > 0) {
            current.setRight(insert(movie, current.getRight()));
            
        } else {
            return current;
        }

        current.setHeight(Math.max(height(current.getLeft()), height(current.getRight())) + 1);
        int balance = height(current.getLeft()) - height(current.getRight());

        if (balance > 1) {
            if (movie.getTitle().compareToIgnoreCase(current.getLeft().getMovie().getTitle()) < 0) {
                return rotateWithLeftChild(current);
            } else {
                return DoubleWithLeftChild(current);
            }
        }

        if (balance < -1) {
        	
            if (movie.getTitle().compareToIgnoreCase(current.getRight().getMovie().getTitle()) > 0) {
                return rotateWithRightChild(current);
                
            } else {
            	
                return DoubleWithRightChild(current);
            }
        }

        return current;
    }


    //delete

    public void delete(String title) {
    	
        root = delete(title, root);
    }

    private AVLTreeNode delete(String title, AVLTreeNode current) {
    	
        if (current == null)
            return null;

        int compare = title.compareToIgnoreCase(current.getMovie().getTitle());

        if (compare < 0)
            current.setLeft(delete(title, current.getLeft()));
        else if (compare > 0)
            current.setRight(delete(title, current.getRight()));
        else {
            if (current.getLeft() == null || current.getRight() == null) {
                current = (current.getLeft() != null) ? current.getLeft() : current.getRight();
            } else {
                AVLTreeNode successor = findMin(current.getRight());
                current.setMovie(successor.getMovie());
                current.setRight(delete(successor.getMovie().getTitle(), current.getRight()));
            }
        }

        if (current == null)
            return null;

        current.setHeight(Math.max(height(current.getLeft()), height(current.getRight())) + 1);
        int balance = height(current.getLeft()) - height(current.getRight());

        if (balance > 1) {
            if (height(current.getLeft().getLeft()) >= height(current.getLeft().getRight()))
                return rotateWithLeftChild(current);
            else
                return DoubleWithLeftChild(current);
        }

        if (balance < -1) {
            if (height(current.getRight().getRight()) >= height(current.getRight().getLeft()))
                return rotateWithRightChild(current);
            else
                return DoubleWithRightChild(current);
        }

        return current;
    }
    

    //  search method 

    public Movie search(String title) {
        
        AVLTreeNode current = root;
        
        while (current != null) {
            
            int cmp = title.compareToIgnoreCase(current.getMovie().getTitle());
            
            if (cmp < 0) {
                current = current.getLeft();
            } else if (cmp > 0) {
                current = current.getRight();
            } else {
                return current.getMovie();
            }
        }
        return null;
    }



    
    
    
    
    public void collectMovies(ArrayList<Movie> list) {
        collectInOrder(root, list);
    }

    private void collectInOrder(AVLTreeNode node, ArrayList<Movie> list) {
    	
        if (node == null)
            return;
        collectInOrder(node.getLeft(), list);
        list.add(node.getMovie());
        collectInOrder(node.getRight(), list);
    }

    public void Ascending(ArrayList<Movie> list) {
    	
        AscendingTraversal(root, list);
    }

    private void AscendingTraversal(AVLTreeNode node, ArrayList<Movie> list) {
    	
        if (node != null) {
        	
            AscendingTraversal(node.getLeft(), list);
            list.add(node.getMovie());
            AscendingTraversal(node.getRight(), list);
        }
    }

    public void Descending(ArrayList<Movie> list) {
    	
        DescendingTraversal(root, list);
    }

    private void DescendingTraversal(AVLTreeNode node, ArrayList<Movie> list) {
    	
        if (node != null) {
        	
            DescendingTraversal(node.getRight(), list);
            list.add(node.getMovie());
            DescendingTraversal(node.getLeft(), list);
        }
    }
    
    
    
    

    //rating methods

    public Movie getMaxRatedMovie() {
    	
        return getMaxRatedMovie(root, null);
    }

    private Movie getMaxRatedMovie(AVLTreeNode node, Movie currentMax) {
        
        if (node == null) {
            return currentMax;
        }
        
        Movie max = currentMax;
        
        if (max == null || node.getMovie().getRating() > max.getRating()) {
            max = node.getMovie();
        }
        
        max = getMaxRatedMovie(node.getLeft(), max);
        max = getMaxRatedMovie(node.getRight(), max);
        
        return max;
    }


    public Movie getMinRatedMovie() {
    	
        return getMinRatedMovie(root, null);
    }

    private Movie getMinRatedMovie(AVLTreeNode node, Movie currentMin) {
        if (node == null) {
            return currentMin;
        }
        Movie min = currentMin;
        if (min == null || node.getMovie().getRating() < min.getRating()) {
            min = node.getMovie();
        }
        min = getMinRatedMovie(node.getLeft(), min);
        min = getMinRatedMovie(node.getRight(), min);
        return min;
    }

}

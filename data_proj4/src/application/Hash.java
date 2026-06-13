package application;

import java.util.ArrayList;

public class Hash {

    AVL[] arrayOfAVL;
    int max_Size = 23;

    public Hash() {
    	
        arrayOfAVL = new AVL[max_Size];
        for (int i = 0; i < max_Size; i++) {
            arrayOfAVL[i] = new AVL();
        }
    }

    
    public int getHashSize() {
        return max_Size;
    }

    
    public AVL getTreeAt(int index) {
        if (index >= 0 && index < max_Size)
            return arrayOfAVL[index];
        return new AVL();
    }

    
    private int hashFunction(String key) {
    	
    	int hashCode = 0;
    	int len = key.length();
    	for (int i = 0; i < len; i++) {
         hashCode += key.charAt(i);
    	}
    	return hashCode % max_Size;
    }
    

    //add
    public void add(Movie movie) {
        int index = hashFunction(movie.getTitle());
        arrayOfAVL[index].insert(movie);
        if (getAverageHeight() > 3.0) {
            Rehash();
        }
    }

    //delete
    public void delete(String title) {
        int index = hashFunction(title);
        arrayOfAVL[index].delete(title);
    }
    
  //get
    
    public Movie get(String title) {
    	
        int index = hashFunction(title);
        return arrayOfAVL[index].search(title);
    }


    // checks if the movie is exist
    public boolean find(String title) {
    	
        int index = hashFunction(title);
        return arrayOfAVL[index].search(title) != null;
    }

  
    // Collects all movies from all AVL trees in the hash table
    public ArrayList<Movie> getAllMovies() {
        ArrayList<Movie> all = new ArrayList<>();
        for (int i = 0; i < max_Size; i++) {
            arrayOfAVL[i].collectMovies(all);
        }
        return all;
    }

    // Calculates the average height of all AVL trees
    public double getAverageHeight() {
        int total = 0;
        for (int i = 0; i < max_Size; i++) {
            total += arrayOfAVL[i].getHeight();
        }
        return (double) total / max_Size;
    }

    //rehash
    private void Rehash() {
    	
        ArrayList<Movie> allMovies = new ArrayList<>();
        for (int i = 0; i < max_Size; i++) {
            arrayOfAVL[i].collectMovies(allMovies);
        }
        int newSize = getReHashPrime();
        allocate(newSize);
        
        for (int i = 0; i < allMovies.size(); i++) {
            Movie m = allMovies.get(i);
            add(m);
        }

    }
    
//    public void reHash() {
//        Node[] oldHash = hash;
//        int oldSize = size;
//
//        size = getReHashPrime();
//        hash = new Node[size];
//
//        for (int i = 0; i < size; i++) {
//            hash[i] = new Node();
//            hash[i].setStatus(empty);
//        }
//
//        for (int i = 0; i < oldSize; i++) {
//            if (oldHash[i].getStatus() == visited) {
//                insert(oldHash[i].getKey(), oldHash[i].getData());
//            }
//        }
//    }




    //initializes the hash table with a new prime size
    public void allocate(int size) {
        if (!isPrime(size)) {
            size =nextPrime(size) ;
        }
        max_Size = size;
        arrayOfAVL = new AVL[max_Size];
        for (int i = 0; i < max_Size; i++) {
            arrayOfAVL[i] = new AVL();
        }
    }

   
    private boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i < n; i++)
            if (n % i == 0)
                return false;

        return true;
    }

    private int getReHashPrime() {
        int p = max_Size * 2;

        while (!isPrime(p))
            p++;

        return p;
    }
   
    private int nextPrime(int n) {
        while (!isPrime(n)) 
        	n++;
        return n;
    }

    
    // تفضية كل الهاش تيبل 
    
    
    public void deallocate() {
        for (int i = 0; i < max_Size; i++) {
            arrayOfAVL[i] = new AVL(); 
        }
    }

}

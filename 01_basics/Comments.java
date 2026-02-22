package src.basics;

/**
 * ============================================
 *  LESSON 2: Comments in Java
 * ============================================
 * 
 * Three types of comments:
 * 1. Single-line    //
 * 2. Multi-line     /* ... * /
 * 3. Javadoc        /** ... * /  (used for documentation)
 */
public class Comments {
    
    // This is a single-line comment (same as C++ and JS)
    
    /*
     * This is a multi-line comment
     * Same syntax as C++ and JS
     * Can span multiple lines
     */
    
    /**
     * This is a Javadoc comment - UNIQUE to Java!
     * Used to generate HTML documentation automatically.
     * 
     * @param args command line arguments
     * @return nothing (void)
     * @author Junaid
     * @version 1.0
     */
    public static void main(String[] args) {
        System.out.println("Check the source code for comment examples!");
        
        // TIP: In VS Code, type /** above a method and press Enter
        // to auto-generate a Javadoc template
    }
}

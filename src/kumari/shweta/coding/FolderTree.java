package kumari.shweta.coding;
import java.util.*;

class TreeNode {

    String name;
    boolean isFile;

    Map<String, TreeNode> children;

    TreeNode(String name, boolean isFile) {
        this.name = name;
        this.isFile = isFile;
        this.children = new HashMap<String, TreeNode>();
    }
}
public class FolderTree {

    public static void main(String[] args) {

        String[][] input = {
                {"src", "/src"},
                {"components", "/src/components"},
                {"App.jsx", "/src/components/App.jsx"},
                {"Header.jsx", "/src/components/Header.jsx"},
                {"Footer.jsx", "/src/components/Footer.jsx"},

                {"pages", "/src/pages"},
                {"Home.jsx", "/src/pages/Home.jsx"},
                {"About.jsx", "/src/pages/About.jsx"},

                {"services", "/src/services"},
                {"api.js", "/src/services/api.js"},

                {"utils", "/src/utils"},
                {"helpers.js", "/src/utils/helpers.js"},

                {"public", "/public"},
                {"index.html", "/public/index.html"},
                {"favicon.ico", "/public/favicon.ico"},

                {"package.json", "/package.json"},
                {"README.md", "/README.md"},
                {"vite.config.js", "/vite.config.js"}
        };

        TreeNode root = new TreeNode("/", false);

        buildTree(input, root);

        System.out.println("/");
        printTree(root, "");
    }

    // Step 1: Build tree
    static void buildTree(String[][] input, TreeNode root) {

        for (int i = 0; i < input.length; i++) {

            String path = input[i][1];

            String[] parts = path.split("/");

            TreeNode current = root;

            for (int j = 1; j < parts.length; j++) {

                String part = parts[j];

                boolean isFile =
                        (j == parts.length - 1)
                                && part.contains(".");

                TreeNode child = current.children.get(part);

                // Check whether node already exists
                if (child == null) {

                    child = new TreeNode(part, isFile);

                    current.children.put(part, child);
                }

                current = child;
            }
        }
    }

    // Step 2: Get sorted children
    static List<TreeNode> getSortedChildren(TreeNode node) {

        List<TreeNode> children =
                new ArrayList<TreeNode>(node.children.values());

        Collections.sort(children, new Comparator<TreeNode>() {

            @Override
            public int compare(TreeNode a, TreeNode b) {

                // Directories first
                if (a.isFile != b.isFile) {

                    if (a.isFile) {
                        return 1;
                    } else {
                        return -1;
                    }
                }

                // Alphabetical order
                return a.name.compareToIgnoreCase(b.name);
            }
        });

        return children;
    }

    // Step 3: Print tree using DFS
    static void printTree(TreeNode node, String prefix) {

        List<TreeNode> children = getSortedChildren(node);

        for (int i = 0; i < children.size(); i++) {

            TreeNode child = children.get(i);

            boolean isLast = (i == children.size() - 1);

            if (isLast) {
                System.out.println(
                        prefix + "└── " + child.name
                                + (child.isFile ? "" : "/")
                );
            } else {
                System.out.println(
                        prefix + "├── " + child.name
                                + (child.isFile ? "" : "/")
                );
            }

            String newPrefix;

            if (isLast) {
                newPrefix = prefix + "    ";
            } else {
                newPrefix = prefix + "│   ";
            }

            printTree(child, newPrefix);
        }
    }
}

package trees;

public class BinarySearchTree {
	public BSTNode insertRecursive(BSTNode root, int data) {
		if (root == null)
			return new BSTNode(data);
		if (data < root.getData())
			root.setLeft(insertRecursive(root.getLeft(), data));
		else if (data > root.getData())
			root.setRight(insertRecursive(root.getRight(), data));

		return root;
	}

	public BSTNode insert(BSTNode root, int data) {
		return insertRecursive(root, data);
	}

	public void inOrder(BSTNode node) {
		if (node != null) {
			inOrder(node.getLeft());
			System.out.print(" " + node.getData());
			inOrder(node.getRight());
		}
	}

	public void preOrder(BSTNode node) {
		if (node != null) {
			System.out.print(" " + node.getData());
			preOrder(node.getLeft());
			preOrder(node.getRight());
		}
	}

	public void postOrder(BSTNode node) {
		if (node != null) {
			postOrder(node.getLeft());
			postOrder(node.getRight());
			System.out.print(" " + node.getData());
		}
	}

	public int max(BSTNode node) {
		int max = 0;
		if (node != null) {
			int lMax = max(node.getLeft());
			int rMax = max(node.getRight());

			if (lMax > rMax)
				max = lMax;
			else
				max = rMax;

			if (node.getData() > max)
				max = node.getData();

		}
		return max;
	}

	public boolean search(BSTNode root, int data) {
		if (root == null)
			return false;
		if (root.getData() == data)
			return true;

		return search(root.getLeft(), data) || search(root.getRight(), data);
	}

	public int depth(BSTNode root) {
		if (root == null)
			return 0;

		int lDepth = depth(root.getLeft());
		int rDepth = depth(root.getRight());

		return (lDepth > rDepth) ? lDepth + 1 : rDepth + 1;
	}

	public int size(BSTNode node) {
		int lCount = node.getLeft() == null ? 0 : size(node.getLeft());
		int rCount = node.getRight() == null ? 0 : size(node.getRight());
		return lCount + rCount + 1;
	}

	public BSTNode find(BSTNode root, int data) {
		if (root == null)
			return null;

		if (data < root.getData())
			return find(root.getLeft(), data);
		else if (data > root.getData())
			return find(root.getRight(), data);

		return root;

	}

	public BSTNode findMinBST(BSTNode root) {
		if (root == null)
			return null;
		else if (root.getLeft() == null)
			return root;
		else
			return findMinBST(root.getLeft());
	}
	
	public BSTNode findMaxBST(BSTNode root) {
		if (root == null)
			return null;
		else if (root.getRight() == null)
			return root;
		else
			return findMaxBST(root.getRight());
	}

	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		BSTNode root = bst.insert(null, 5);
		root = bst.insert(root, 3);
		root = bst.insert(root, 4);
		root = bst.insert(root, 2);
		root = bst.insert(root, 6);
		root = bst.insert(root, 7);
		root = bst.insert(root, 8);

		System.out.println(" inOrder");
		bst.inOrder(root);
		System.out.println("\n preOrder");
		bst.preOrder(root);
		System.out.println("\n postOrder");
		bst.postOrder(root);
		System.out.println("\n max");
		System.out.println(" " + bst.max(root));
		System.out.println(" search");
		System.out.println(" " + bst.search(root, 6) + ", " + bst.search(root, 16));
		System.out.println(" depth");
		System.out.println(" " + bst.depth(root));
		System.out.println(" size");
		System.out.println(" " + bst.size(root));
		System.out.println(" find");
		BSTNode node = bst.find(root, 4);
		System.out.println(" " + node.getData());
		System.out.println(" findMinBST");
		BSTNode min = bst.findMinBST(root);
		System.out.println(" " + min.getData());
		System.out.println(" findMaxBST");
		BSTNode max = bst.findMaxBST(root);
		System.out.println(" " + max.getData());
	}

}

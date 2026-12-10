/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var maxDiameter = 0

    fun diameterOfBinaryTree(root: TreeNode?): Int {
        calculateHeight(root)
        return maxDiameter
    }

    private fun calculateHeight(node: TreeNode?): Int {
        // Base case: a null node has a height of 0
        if (node == null) return 0

        // Recursively find the height of the left and right subtrees
        val leftHeight = calculateHeight(node.left)
        val rightHeight = calculateHeight(node.right)

        // Update the max diameter if the path through the current node is longer
        maxDiameter = maxOf(maxDiameter, leftHeight + rightHeight)

        // Return the height of the current node to its parent
        return 1 + maxOf(leftHeight, rightHeight)
    }
}

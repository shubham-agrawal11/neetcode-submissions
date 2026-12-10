/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun diameterOfBinaryTree(root: TreeNode?): Int {
        if (root == null) return 0

        var stack = ArrayDeque<TreeNode>()
        stack.addLast(root)

        val map = HashMap<TreeNode?, Pair<Int, Int>>()
        map[null] = Pair(0, 0)

        while (stack.isNotEmpty()) {
            val node = stack.last()

            when {
                node.left != null && !map.contains(node.left) -> {
                    stack.addLast(node.left)
                }

                node.right != null && !map.contains(node.right) -> {
                    stack.addLast(node.right)
                }

                else -> {
                    stack.removeLast()

                    val (leftHeight, leftDiameter) = map[node.left] ?: Pair(0, 0)
                    val (rightHeight, rightDiameter) = map[node.right] ?: Pair(0, 0)

                    val height = 1 + maxOf(leftHeight, rightHeight)
                    val diameter = maxOf(leftHeight+rightHeight, leftDiameter, rightDiameter)

                    map[node] = Pair(height, diameter)
                }
            }
        }

        return map[root]?.second ?: 0
    }
}

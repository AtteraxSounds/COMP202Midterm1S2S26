package q2;

class TreeBuilder {
    private Tree tree;

    public TreeBuilder() {
        this.reset();
    }

    public void reset() {
        this.tree = new Tree();
    }

    public TreeBuilder setPosition(int x, int y) {
        tree.setX(x);
        tree.setY(y);
        return this;
    }

    public TreeBuilder setType(String species, String texture) {
        if(tree.getModel()!=null){
            reset();
        }
        tree.setModel(TreeFactory.getTreeType(species,texture));

        return this;
    }

    public TreeBuilder setHealth(int health) {
        tree.setHealth(health);
        return this;
    }

    public Tree build() {
        return tree;
    }
}

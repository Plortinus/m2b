package io.github.plortinus.model2blockly.blocklyspec;

import java.util.ArrayList;
import java.util.List;

public class CategorySpec {

	private String name;
	private String label;
	private int colour = 200;
	private List<CategorySpec> children = new ArrayList<>();
	private List<BlockTypeSpec> blockTypes = new ArrayList<>();

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getLabel() { return label; }
	public void setLabel(String label) { this.label = label; }

	public int getColour() { return colour; }
	public void setColour(int colour) { this.colour = colour; }

	public List<CategorySpec> getChildren() { return children; }
	public void setChildren(List<CategorySpec> children) {
		this.children = children != null ? children : new ArrayList<>();
	}

	public List<BlockTypeSpec> getBlockTypes() { return blockTypes; }
	public void setBlockTypes(List<BlockTypeSpec> blockTypes) {
		this.blockTypes = blockTypes != null ? blockTypes : new ArrayList<>();
		for (BlockTypeSpec blockType : this.blockTypes) {
			blockType.setCategory(this);
		}
	}

	public void addBlockType(BlockTypeSpec blockType) {
		if (blockType == null) return;
		if (blockType.getCategory() != null && blockType.getCategory() != this) {
			blockType.getCategory().getBlockTypes().remove(blockType);
		}
		if (!blockTypes.contains(blockType)) blockTypes.add(blockType);
		blockType.setCategory(this);
	}

	/**
	 * Recursively find or create a child category by name.
	 * Used by adapters to build nested hierarchies from path notation (e.g. "Control/Loop").
	 */
	public CategorySpec getOrCreateChild(String childName) {
		for (CategorySpec child : children) {
			if (childName.equals(child.getName())) return child;
		}
		CategorySpec child = new CategorySpec();
		child.setName(childName);
		child.setLabel(childName);
		child.setColour(this.colour);
		children.add(child);
		return child;
	}

	/** Collects all category names in the subtree (this + descendants). */
	public List<String> allCategoryNames() {
		List<String> names = new ArrayList<>();
		names.add(name);
		for (CategorySpec child : children) {
			names.addAll(child.allCategoryNames());
		}
		return names;
	}

	/** Collects all block types owned by this category and its descendants. */
	public List<BlockTypeSpec> allBlockTypes() {
		List<BlockTypeSpec> blocks = new ArrayList<>(blockTypes);
		for (CategorySpec child : children) blocks.addAll(child.allBlockTypes());
		return blocks;
	}
}

// Validations for domain "Umldiagram".
// Auto-generated from metamodel.
function computeValidationWarnings(workspace) {
	var warnings = [];
	if (!workspace) return warnings;
	function queueWarn(block, text) {
		if (!block) return;
		warnings.push({ block: block, blockId: block.id, message: text });
	}
	function fieldMultiplicityCount(value) {
		if (typeof parseBlocklyListField === 'function') return parseBlocklyListField(value).length;
		if (value === null || value === undefined || value === '') return 0;
		return String(value).split(/[,\n]/).map(function(part) { return part.trim(); }).filter(function(part) { return part.length > 0; }).length;
	}
	function fieldValues(value) {
		if (typeof parseBlocklyListField === 'function') return parseBlocklyListField(value);
		if (value === null || value === undefined || value === '') return [];
		return String(value).split(/[,\n]/).map(function(part) { return part.trim(); }).filter(function(part) { return part.length > 0; });
	}
	function duplicateValues(values) {
		var seen = {};
		var duplicates = [];
		values.forEach(function(value) {
			if (seen[value] && duplicates.indexOf(value) === -1) duplicates.push(value);
			seen[value] = true;
		});
		return duplicates;
	}
	function validationValue(block, name) {
		var value = block && block.getFieldValue ? block.getFieldValue(name) : '';
		if (value === null || value === undefined) return '';
		return String(value).trim();
	}
	function validationBool(block, name) {
		var text = validationValue(block, name).toLowerCase();
		return text === 'true' || text === '1' || text === 'yes';
	}
	function validationNumber(block, name) {
		var number = Number(validationValue(block, name));
		return isFinite(number) ? number : 0;
	}
	function validationStatementCount(block, name) {
		var count = 0;
		var child = block && block.getInputTargetBlock ? block.getInputTargetBlock(name) : null;
		while (child) {
			count += 1;
			child = child.getNextBlock ? child.getNextBlock() : null;
		}
		return count;
	}
	function validationSize(block, name) {
		var fieldCount = fieldMultiplicityCount(block && block.getFieldValue ? block.getFieldValue(name) : '');
		if (fieldCount > 0) return fieldCount;
		if (block && block.getField && block.getField(name)) {
			return validationValue(block, name) !== '' ? 1 : 0;
		}
		return validationStatementCount(block, name);
	}
	function validationHas(block, name) {
		if (block && block.getInput && block.getInput(name) && !(block.getField && block.getField(name))) {
			return validationStatementCount(block, name) > 0;
		}
		return validationSize(block, name) > 0 && validationValue(block, name) !== '';
	}
	function validationIncludes(block, name, item) {
		return fieldValues(block && block.getFieldValue ? block.getFieldValue(name) : '').indexOf(String(item)) !== -1;
	}
	function evaluateValidationExpression(block, expression) {
		var value = function(name) { return validationValue(block, name); };
		var bool = function(name) { return validationBool(block, name); };
		var number = function(name) { return validationNumber(block, name); };
		var size = function(name) { return validationSize(block, name); };
		var has = function(name) { return validationHas(block, name); };
		var includes = function(name, item) { return validationIncludes(block, name, item); };
		try {
			return { ok: !!(new Function('value', 'bool', 'number', 'size', 'has', 'includes', 'block', 'return (' + expression + ');'))(value, bool, number, size, has, includes, block) };
		} catch(e) {
			return { ok: false, error: e && e.message ? e.message : String(e) };
		}
	}
	function validationRuntimeApi() {
		if (typeof Model2BlocklyValidationRuntime !== 'undefined') return Model2BlocklyValidationRuntime;
		if (typeof window !== 'undefined' && window.Model2BlocklyValidationRuntime) return window.Model2BlocklyValidationRuntime;
		return null;
	}
	function activeValidationBlockModel() {
		if (typeof window !== 'undefined' && window.__activeValidationBlockModel) return window.__activeValidationBlockModel;
		if (typeof window !== 'undefined' && window.BLOCKLY_VALIDATION_BLOCK_MODEL) return window.BLOCKLY_VALIDATION_BLOCK_MODEL;
		return null;
	}
	function setActiveValidationBlockModel(model) {
		if (!model || typeof model !== 'object') return false;
		window.__activeValidationBlockModel = model;
		window.BLOCKLY_VALIDATION_BLOCK_MODEL = model;
		if (typeof workspace !== 'undefined' && typeof applyValidationWarnings === 'function') {
			applyValidationWarnings(workspace);
		}
		return true;
	}
	function syncValidationBlocksFromFrame() {
		var iframe = document.querySelector('#validationBlocksView iframe');
		if (!iframe || !iframe.contentWindow || typeof iframe.contentWindow.workspaceToValidationBlockModel !== 'function') return false;
		try {
			return setActiveValidationBlockModel(iframe.contentWindow.workspaceToValidationBlockModel());
		} catch (e) {
			return false;
		}
	}
	window.setActiveValidationBlockModel = setActiveValidationBlockModel;
	window.syncValidationBlocksFromFrame = syncValidationBlocksFromFrame;
	window.addEventListener('message', function(event) {
		var iframe = document.querySelector('#validationBlocksView iframe');
		if (iframe && event.source !== iframe.contentWindow) return;
		var data = event.data || {};
		if (data.type !== 'model2blockly.validationModelChanged') return;
		setActiveValidationBlockModel(data.model);
	});
	function computeRuntimeValidationWarnings(workspace, queueWarn) {
		var runtime = validationRuntimeApi();
		if (!runtime ||
			typeof runtime.generateValidationRuntimeRules !== 'function' ||
			typeof runtime.evaluateRuntimeExpression !== 'function') return false;
		var rules = runtime.generateValidationRuntimeRules(activeValidationBlockModel());
		if (!rules || !rules.length) return false;
		var runnableRules = rules.filter(function(rule) {
			return rule && rule.runtimeExpression && String(rule.runtimeExpression).trim();
		});
		if (runnableRules.length !== rules.length) return false;
		workspace.getAllBlocks(false).forEach(function(block) {
			runnableRules.forEach(function(rule) {
				if (rule.targetType && block.type !== rule.targetType) return;
				var result = runtime.evaluateRuntimeExpression(block, workspace, rule.runtimeExpression);
				if (!result.ok) {
					var message = rule.message || (rule.name ? rule.name + ' is violated.' : 'Validation rule is violated.');
					if (result.error) message += ' Expression error: ' + result.error;
					queueWarn(block, message);
				}
			});
		});
		return true;
	}
	function computeTypedMultiValueWarnings(workspace, queueWarn) {
		workspace.getAllBlocks(false).forEach(function(block) {
			(block.inputList || []).forEach(function(input) {
				(input.fieldRow || []).forEach(function(field) {
					if (!field || typeof field.getValidationErrors !== 'function') return;
					field.getValidationErrors().forEach(function(message) {
						queueWarn(block, '"' + block.type + '.' + (field.name || 'values') + '": ' + message);
					});
				});
			});
		});
	}
	computeTypedMultiValueWarnings(workspace, queueWarn);
	if (computeRuntimeValidationWarnings(workspace, queueWarn)) return warnings;
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'UMLDiagram') {
			var count = 0;
			var child = block.getInputTargetBlock('classdiagram');
			while (child) { count++; child = child.getNextBlock(); }
			if (count > 1)
				queueWarn(block, '"UMLDiagram.classdiagram" allows at most 1 element(s). Has: ' + count);
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'UMLDiagram') {
			var count = 0;
			var child = block.getInputTargetBlock('objectdiagram');
			while (child) { count++; child = child.getNextBlock(); }
			if (count > 1)
				queueWarn(block, '"UMLDiagram.objectdiagram" allows at most 1 element(s). Has: ' + count);
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Attribute') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Attribute.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Attribute') {
			var val = block.getFieldValue('public');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Attribute.public" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Connection') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Connection.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Operation') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Operation.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Operation') {
			var val = block.getFieldValue('public');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Operation.public" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'DataType') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"DataType.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'DataType') {
			var val = block.getFieldValue('public');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"DataType.public" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Class') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Class.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Class') {
			var val = block.getFieldValue('public');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Class.public" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassDependency') {
			var val = block.getFieldValue('dependee');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassDependency.dependee" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassDependency') {
			var val = block.getFieldValue('depender');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassDependency.depender" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAssociation') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAssociation.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAssociation') {
			var val = block.getFieldValue('source');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAssociation.source" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAssociation') {
			var val = block.getFieldValue('target');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAssociation.target" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassComposition') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassComposition.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassComposition') {
			var val = block.getFieldValue('constituent');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassComposition.constituent" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassComposition') {
			var val = block.getFieldValue('composite');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassComposition.composite" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAggregation') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAggregation.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAggregation') {
			var val = block.getFieldValue('source');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAggregation.source" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ClassAggregation') {
			var val = block.getFieldValue('target');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ClassAggregation.target" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Object') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Object.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Object') {
			var val = block.getFieldValue('public');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"Object.public" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectDependency') {
			var val = block.getFieldValue('dependee');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectDependency.dependee" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectDependency') {
			var val = block.getFieldValue('depender');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectDependency.depender" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAssociation') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAssociation.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAssociation') {
			var val = block.getFieldValue('source');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAssociation.source" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAssociation') {
			var val = block.getFieldValue('target');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAssociation.target" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectComposition') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectComposition.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectComposition') {
			var val = block.getFieldValue('constituent');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectComposition.constituent" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectComposition') {
			var val = block.getFieldValue('composite');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectComposition.composite" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAggregation') {
			var val = block.getFieldValue('name');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAggregation.name" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAggregation') {
			var val = block.getFieldValue('source');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAggregation.source" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'ObjectAggregation') {
			var val = block.getFieldValue('target');
			if (val === null || val === undefined || val === '')
				queueWarn(block, '"ObjectAggregation.target" is required (cannot be empty).');
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Operation') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('parameterTypes')));
			if (duplicates.length)
				queueWarn(block, '"Operation.parameterTypes" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Class') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('nested')));
			if (duplicates.length)
				queueWarn(block, '"Class.nested" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Class') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('subclasses')));
			if (duplicates.length)
				queueWarn(block, '"Class.subclasses" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Object') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('ownedAttributeValues')));
			if (duplicates.length)
				queueWarn(block, '"Object.ownedAttributeValues" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Object') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('ownedOperationValues')));
			if (duplicates.length)
				queueWarn(block, '"Object.ownedOperationValues" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	workspace.getAllBlocks(false).forEach(function(block) {
		if (block.type === 'Object') {
			var duplicates = duplicateValues(fieldValues(block.getFieldValue('nested')));
			if (duplicates.length)
				queueWarn(block, '"Object.nested" values must be unique. Duplicate: ' + duplicates.join(', '));
		}
	});
	return warnings;
}

function applyValidationWarnings(workspace) {
	if (!workspace) return [];
	workspace.getAllBlocks(false).forEach(function(b) { b.setWarningText(null); });
	var warnings = computeValidationWarnings(workspace);
	var pending = {};
	warnings.forEach(function(w) {
		if (!w.block) return;
		if (!pending[w.block.id]) pending[w.block.id] = { b: w.block, msgs: [] };
		pending[w.block.id].msgs.push(w.message);
	});
	Object.keys(pending).forEach(function(k) {
		var p = pending[k];
		p.b.setWarningText(p.msgs.join('\n'));
	});
	renderValidationIssues(warnings);
	return warnings;
}

function renderValidationIssues(warnings) {
	var view = document.getElementById('issuesView');
	var badge = document.getElementById('issuesBadge');
	if (badge) badge.textContent = warnings && warnings.length ? '(' + warnings.length + ')' : '';
	if (!view) return;
	view.innerHTML = '';
	if (!warnings || warnings.length === 0) {
		var empty = document.createElement('div');
		empty.className = 'validation-empty';
		empty.textContent = 'No validation issues';
		view.appendChild(empty);
		return;
	}
	var summary = document.createElement('div');
	summary.className = 'validation-summary';
	summary.textContent = warnings.length + ' validation issue' + (warnings.length === 1 ? '' : 's');
	view.appendChild(summary);
	var list = document.createElement('div');
	list.className = 'validation-list';
	warnings.forEach(function(w) {
		var item = document.createElement('button');
		item.type = 'button';
		item.className = 'validation-item';
		item.addEventListener('click', function() { focusValidationBlock(w.blockId); });
		var type = document.createElement('div');
		type.className = 'validation-item-type';
		type.textContent = w.block ? w.block.type : 'Model';
		var msg = document.createElement('div');
		msg.className = 'validation-item-message';
		msg.textContent = w.message;
		item.appendChild(type);
		item.appendChild(msg);
		list.appendChild(item);
	});
	view.appendChild(list);
}

function focusValidationBlock(blockId) {
	if (!blockId || !workspace) return;
	var block = workspace.getBlockById(blockId);
	if (!block) return;
	if (typeof switchTab === 'function') switchTab('issues');
	if (workspace.centerOnBlock) workspace.centerOnBlock(blockId);
	if (block.select) block.select();
	workspace.highlightBlock(blockId);
	window.setTimeout(function() { workspace.highlightBlock(null); }, 1200);
}

function confirmExportIfInvalid(workspace) {
	var warnings = applyValidationWarnings(workspace);
	if (!warnings.length) return true;
	var preview = warnings.slice(0, 5).map(function(w) { return '- ' + w.message; }).join('\n');
	if (warnings.length > 5) preview += '\n- ...and ' + (warnings.length - 5) + ' more.';
	return confirm('This workspace has validation warnings:\n\n' + preview + '\n\nExport anyway?');
}

function initValidations(workspace) {
	applyValidationWarnings(workspace);
	workspace.addChangeListener(function(event) {
		if (event.type !== Blockly.Events.BLOCK_MOVE &&
			event.type !== Blockly.Events.BLOCK_CREATE &&
			event.type !== Blockly.Events.BLOCK_DELETE &&
			event.type !== Blockly.Events.BLOCK_CHANGE) return;
		applyValidationWarnings(workspace);
	});
}

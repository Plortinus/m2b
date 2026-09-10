// Code generators for domain "Turtle".
// Auto-generated from metamodel.
function parseBlocklyListField(value) {
  if (Array.isArray(value)) return value;
  if (value === null || value === undefined) return [];
  var text = String(value).trim();
  if (!text) return [];
  if (text.charAt(0) === '[') {
    try {
      var parsed = JSON.parse(text);
      if (Array.isArray(parsed)) return parsed;
    } catch (ignored) {}
  }
  return text.split(/[,\n]/).map(function(part) { return part.trim(); }).filter(function(part) { return part.length > 0; });
}
window.parseBlocklyListField = parseBlocklyListField;

function parseBlocklyTypedListField(value, type) {
  var itemType = String(type || 'TEXT').toUpperCase();
  return parseBlocklyListField(value).map(function(item) {
    if (itemType === 'INTEGER' || itemType === 'ANGLE') {
      if (typeof item === 'number' && Number.isInteger(item)) return item;
      var integerText = String(item).trim();
      return /^[+-]?\d+$/.test(integerText) ? Number(integerText) : item;
    }
    if (itemType === 'FLOAT') {
      if (typeof item === 'number' && Number.isFinite(item)) return item;
      var floatText = String(item).trim();
      return floatText !== '' && Number.isFinite(Number(floatText)) ? Number(floatText) : item;
    }
    if (itemType === 'BOOLEAN') {
      if (item === true || item === false) return item;
      var booleanText = String(item).trim().toLowerCase();
      if (booleanText === 'true' || booleanText === '1' || booleanText === 'yes') return true;
      if (booleanText === 'false' || booleanText === '0' || booleanText === 'no') return false;
    }
    return item === null || item === undefined ? '' : String(item);
  });
}
window.parseBlocklyTypedListField = parseBlocklyTypedListField;
var modelJsonGenerator = new Blockly.Generator('MODEL_JSON');

	/* ── Built-in block generators (JSON AST output) ── */
	(function(javascript) {

/* --- Logic --- */
javascript.javascriptGenerator.forBlock['controls_if'] = function(block) {
  var branches = [];
  var i = 0;
  while (block.getInput('IF' + i)) {
    var cond = javascript.javascriptGenerator.valueToCode(block, 'IF' + i, 0) || 'null';
    var body = javascript.javascriptGenerator.statementToCode(block, 'DO' + i);
    var bodyArr = (body || '').trim().replace(/,\s*$/, '');
    branches.push('{"condition": ' + cond + ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + '}');
    i++;
  }
  var elseBody = javascript.javascriptGenerator.statementToCode(block, 'ELSE');
  var elseArr = (elseBody || '').trim().replace(/,\s*$/, '');
  var elsePart = elseArr ? ', "else": [' + elseArr + ']' : '';
  return '{' + '"_type": "controls_if", "_blockId": ' + JSON.stringify(block.id) +
    ', "branches": [' + branches.join(',') + ']' + elsePart + ' },\n';
};
javascript.javascriptGenerator.forBlock['logic_compare'] = function(block) {
  var op = block.getFieldValue('OP');
  var a = javascript.javascriptGenerator.valueToCode(block, 'A', 0) || 'null';
  var b = javascript.javascriptGenerator.valueToCode(block, 'B', 0) || 'null';
  var code = '{' + '"_type": "logic_compare", "_blockId": ' + JSON.stringify(block.id) +
    ', "op": ' + JSON.stringify(op) + ', "left": ' + a + ', "right": ' + b + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['logic_operation'] = function(block) {
  var op = block.getFieldValue('OP');
  var a = javascript.javascriptGenerator.valueToCode(block, 'A', 0) || 'null';
  var b = javascript.javascriptGenerator.valueToCode(block, 'B', 0) || 'null';
  var code = '{' + '"_type": "logic_operation", "_blockId": ' + JSON.stringify(block.id) +
    ', "op": ' + JSON.stringify(op) + ', "left": ' + a + ', "right": ' + b + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['logic_negate'] = function(block) {
  var val = javascript.javascriptGenerator.valueToCode(block, 'BOOL', 0) || 'null';
  var code = '{' + '"_type": "logic_negate", "_blockId": ' + JSON.stringify(block.id) +
    ', "value": ' + val + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['logic_boolean'] = function(block) {
  var val = block.getFieldValue('BOOL');
  var code = '{' + '"_type": "logic_boolean", "_blockId": ' + JSON.stringify(block.id) +
    ', "value": ' + (val === 'TRUE' ? 'true' : 'false') + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['logic_null'] = function(block) {
  var code = '{' + '"_type": "logic_null", "_blockId": ' + JSON.stringify(block.id) + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['logic_ternary'] = function(block) {
  var cond = javascript.javascriptGenerator.valueToCode(block, 'IF', 0) || 'null';
  var thenVal = javascript.javascriptGenerator.valueToCode(block, 'THEN', 0) || 'null';
  var elseVal = javascript.javascriptGenerator.valueToCode(block, 'ELSE', 0) || 'null';
  var code = '{' + '"_type": "logic_ternary", "_blockId": ' + JSON.stringify(block.id) +
    ', "condition": ' + cond + ', "then": ' + thenVal + ', "else": ' + elseVal + ' }';
  return [code, 0];
};

/* --- Loops --- */
javascript.javascriptGenerator.forBlock['controls_repeat_ext'] = function(block) {
  var times = javascript.javascriptGenerator.valueToCode(block, 'TIMES', 0) || 'null';
  var body = javascript.javascriptGenerator.statementToCode(block, 'DO');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  return '{' + '"_type": "controls_repeat", "_blockId": ' + JSON.stringify(block.id) +
    ', "times": ' + times + ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + ' },\n';
};
javascript.javascriptGenerator.forBlock['controls_whileUntil'] = function(block) {
  var mode = block.getFieldValue('MODE');
  var cond = javascript.javascriptGenerator.valueToCode(block, 'BOOL', 0) || 'null';
  var body = javascript.javascriptGenerator.statementToCode(block, 'DO');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  return '{' + '"_type": "controls_whileUntil", "_blockId": ' + JSON.stringify(block.id) +
    ', "mode": ' + JSON.stringify(mode) + ', "condition": ' + cond +
    ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + ' },\n';
};
javascript.javascriptGenerator.forBlock['controls_for'] = function(block) {
  var varName = block.getField('VAR').getText();
  var from = javascript.javascriptGenerator.valueToCode(block, 'FROM', 0) || 'null';
  var to = javascript.javascriptGenerator.valueToCode(block, 'TO', 0) || 'null';
  var by = javascript.javascriptGenerator.valueToCode(block, 'BY', 0) || 'null';
  var body = javascript.javascriptGenerator.statementToCode(block, 'DO');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  return '{' + '"_type": "controls_for", "_blockId": ' + JSON.stringify(block.id) +
    ', "variable": ' + JSON.stringify(varName) +
    ', "from": ' + from + ', "to": ' + to + ', "by": ' + by +
    ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + ' },\n';
};
javascript.javascriptGenerator.forBlock['controls_forEach'] = function(block) {
  var varName = block.getField('VAR').getText();
  var list = javascript.javascriptGenerator.valueToCode(block, 'LIST', 0) || 'null';
  var body = javascript.javascriptGenerator.statementToCode(block, 'DO');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  return '{' + '"_type": "controls_forEach", "_blockId": ' + JSON.stringify(block.id) +
    ', "variable": ' + JSON.stringify(varName) + ', "list": ' + list +
    ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + ' },\n';
};
javascript.javascriptGenerator.forBlock['controls_flow_statements'] = function(block) {
  var flow = block.getFieldValue('FLOW');
  return '{' + '"_type": "controls_flow", "_blockId": ' + JSON.stringify(block.id) +
    ', "flow": ' + JSON.stringify(flow) + ' },\n';
};

/* --- Math --- */
javascript.javascriptGenerator.forBlock['math_number'] = function(block) {
  var num = block.getFieldValue('NUM');
  var code = '{' + '"_type": "math_number", "_blockId": ' + JSON.stringify(block.id) +
    ', "value": ' + Number(num) + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_arithmetic'] = function(block) {
  var op = block.getFieldValue('OP');
  var a = javascript.javascriptGenerator.valueToCode(block, 'A', 0) || 'null';
  var b = javascript.javascriptGenerator.valueToCode(block, 'B', 0) || 'null';
  var code = '{' + '"_type": "math_arithmetic", "_blockId": ' + JSON.stringify(block.id) +
    ', "op": ' + JSON.stringify(op) + ', "left": ' + a + ', "right": ' + b + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_single'] = function(block) {
  var op = block.getFieldValue('OP');
  var num = javascript.javascriptGenerator.valueToCode(block, 'NUM', 0) || 'null';
  var code = '{' + '"_type": "math_single", "_blockId": ' + JSON.stringify(block.id) +
    ', "op": ' + JSON.stringify(op) + ', "value": ' + num + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_round'] = function(block) {
  var op = block.getFieldValue('OP');
  var num = javascript.javascriptGenerator.valueToCode(block, 'NUM', 0) || 'null';
  var code = '{' + '"_type": "math_round", "_blockId": ' + JSON.stringify(block.id) +
    ', "op": ' + JSON.stringify(op) + ', "value": ' + num + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_modulo'] = function(block) {
  var a = javascript.javascriptGenerator.valueToCode(block, 'DIVIDEND', 0) || 'null';
  var b = javascript.javascriptGenerator.valueToCode(block, 'DIVISOR', 0) || 'null';
  var code = '{' + '"_type": "math_modulo", "_blockId": ' + JSON.stringify(block.id) +
    ', "dividend": ' + a + ', "divisor": ' + b + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_constrain'] = function(block) {
  var val = javascript.javascriptGenerator.valueToCode(block, 'VALUE', 0) || 'null';
  var lo = javascript.javascriptGenerator.valueToCode(block, 'LOW', 0) || 'null';
  var hi = javascript.javascriptGenerator.valueToCode(block, 'HIGH', 0) || 'null';
  var code = '{' + '"_type": "math_constrain", "_blockId": ' + JSON.stringify(block.id) +
    ', "value": ' + val + ', "low": ' + lo + ', "high": ' + hi + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_random_int'] = function(block) {
  var from = javascript.javascriptGenerator.valueToCode(block, 'FROM', 0) || 'null';
  var to = javascript.javascriptGenerator.valueToCode(block, 'TO', 0) || 'null';
  var code = '{' + '"_type": "math_random_int", "_blockId": ' + JSON.stringify(block.id) +
    ', "from": ' + from + ', "to": ' + to + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['math_random_float'] = function(block) {
  var code = '{' + '"_type": "math_random_float", "_blockId": ' + JSON.stringify(block.id) + ' }';
  return [code, 0];
};

/* --- Variables --- */
javascript.javascriptGenerator.forBlock['variables_get'] = function(block) {
  var varName = block.getField('VAR').getText();
  var code = '{' + '"_type": "variables_get", "_blockId": ' + JSON.stringify(block.id) +
    ', "variable": ' + JSON.stringify(varName) + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['variables_set'] = function(block) {
  var varName = block.getField('VAR').getText();
  var val = javascript.javascriptGenerator.valueToCode(block, 'VALUE', 0) || 'null';
  return '{' + '"_type": "variables_set", "_blockId": ' + JSON.stringify(block.id) +
    ', "variable": ' + JSON.stringify(varName) + ', "value": ' + val + ' },\n';
};

/* --- Procedures (Functions) --- */
javascript.javascriptGenerator.forBlock['procedures_defnoreturn'] = function(block) {
  var name = block.getFieldValue('NAME');
  var params = block.arguments_ || [];
  var body = javascript.javascriptGenerator.statementToCode(block, 'STACK');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  return '{' + '"_type": "procedures_def", "_blockId": ' + JSON.stringify(block.id) +
    ', "name": ' + JSON.stringify(name) +
    ', "params": ' + JSON.stringify(params) +
    ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') + ' },\n';
};
javascript.javascriptGenerator.forBlock['procedures_defreturn'] = function(block) {
  var name = block.getFieldValue('NAME');
  var params = block.arguments_ || [];
  var body = javascript.javascriptGenerator.statementToCode(block, 'STACK');
  var bodyArr = (body || '').trim().replace(/,\s*$/, '');
  var ret = javascript.javascriptGenerator.valueToCode(block, 'RETURN', 0) || 'null';
  return '{' + '"_type": "procedures_def", "_blockId": ' + JSON.stringify(block.id) +
    ', "name": ' + JSON.stringify(name) +
    ', "params": ' + JSON.stringify(params) +
    ', "body": ' + (bodyArr ? '[' + bodyArr + ']' : '[]') +
    ', "return": ' + ret + ' },\n';
};
javascript.javascriptGenerator.forBlock['procedures_callnoreturn'] = function(block) {
  var name = block.getFieldValue('NAME');
  var args = {};
  for (var i = 0; i < (block.arguments_ ? block.arguments_.length : 0); i++) {
    args[block.arguments_[i]] = JSON.parse(
      javascript.javascriptGenerator.valueToCode(block, 'ARG' + i, 0) || 'null'
    );
  }
  return '{' + '"_type": "procedures_call", "_blockId": ' + JSON.stringify(block.id) +
    ', "name": ' + JSON.stringify(name) +
    ', "args": ' + JSON.stringify(args) + ' },\n';
};
javascript.javascriptGenerator.forBlock['procedures_callreturn'] = function(block) {
  var name = block.getFieldValue('NAME');
  var args = {};
  for (var i = 0; i < (block.arguments_ ? block.arguments_.length : 0); i++) {
    args[block.arguments_[i]] = JSON.parse(
      javascript.javascriptGenerator.valueToCode(block, 'ARG' + i, 0) || 'null'
    );
  }
  var code = '{' + '"_type": "procedures_call", "_blockId": ' + JSON.stringify(block.id) +
    ', "name": ' + JSON.stringify(name) +
    ', "args": ' + JSON.stringify(args) + ' }';
  return [code, 0];
};
javascript.javascriptGenerator.forBlock['procedures_ifreturn'] = function(block) {
  var cond = javascript.javascriptGenerator.valueToCode(block, 'CONDITION', 0) || 'null';
  var val = javascript.javascriptGenerator.valueToCode(block, 'VALUE', 0) || 'null';
  return '{' + '"_type": "procedures_ifreturn", "_blockId": ' + JSON.stringify(block.id) +
    ', "condition": ' + cond + ', "value": ' + val + ' },\n';
};

/* ── Type compatibility: allow built-in expression blocks to connect
   to domain value inputs that check for "Expression" ── */
(function() {
  var exprTypes = [
    'math_number','math_arithmetic','math_single','math_round',
    'math_modulo','math_constrain','math_random_int','math_random_float',
    'logic_compare','logic_operation','logic_negate','logic_boolean',
    'logic_null','logic_ternary','variables_get','procedures_callreturn'
  ];
  exprTypes.forEach(function(type) {
    var def = Blockly.Blocks[type];
    if (def && def.init) {
      var origInit = def.init;
      def.init = function() {
        origInit.call(this);
        this.setOutput(true, null);
      };
    }
  });
	})();
	})({ javascriptGenerator: modelJsonGenerator });
	modelJsonGenerator.forBlock['turtle_move'] = function(block) {
  var DIR = block.getFieldValue('DIR');
  var VALUE_code = modelJsonGenerator.valueToCode(block, 'VALUE', 0) || 'null';
  return '{' +   '"_type": "turtle_move", "_blockId": ' + JSON.stringify(block.id) +  ', "DIR": ' + JSON.stringify(DIR) +  ', "VALUE": ' + VALUE_code + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_move_internal'] = function(block) {
  var DIR = block.getFieldValue('DIR');
  var VALUE = block.getFieldValue('VALUE');
  return '{' +   '"_type": "turtle_move_internal", "_blockId": ' + JSON.stringify(block.id) +  ', "DIR": ' + JSON.stringify(DIR) +  ', "VALUE": ' + JSON.stringify(VALUE) + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_turn'] = function(block) {
  var DIR = block.getFieldValue('DIR');
  var VALUE_code = modelJsonGenerator.valueToCode(block, 'VALUE', 0) || 'null';
  return '{' +   '"_type": "turtle_turn", "_blockId": ' + JSON.stringify(block.id) +  ', "DIR": ' + JSON.stringify(DIR) +  ', "VALUE": ' + VALUE_code + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_turn_internal'] = function(block) {
  var DIR = block.getFieldValue('DIR');
  var VALUE = block.getFieldValue('VALUE');
  return '{' +   '"_type": "turtle_turn_internal", "_blockId": ' + JSON.stringify(block.id) +  ', "DIR": ' + JSON.stringify(DIR) +  ', "VALUE": ' + JSON.stringify(VALUE) + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_width'] = function(block) {
  var WIDTH_code = modelJsonGenerator.valueToCode(block, 'WIDTH', 0) || 'null';
  return '{' +   '"_type": "turtle_width", "_blockId": ' + JSON.stringify(block.id) +  ', "WIDTH": ' + WIDTH_code + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_pen'] = function(block) {
  var PEN = block.getFieldValue('PEN');
  return '{' +   '"_type": "turtle_pen", "_blockId": ' + JSON.stringify(block.id) +  ', "PEN": ' + JSON.stringify(PEN) + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_visibility'] = function(block) {
  var VISIBILITY = block.getFieldValue('VISIBILITY');
  return '{' +   '"_type": "turtle_visibility", "_blockId": ' + JSON.stringify(block.id) +  ', "VISIBILITY": ' + JSON.stringify(VISIBILITY) + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_print'] = function(block) {
  var TEXT_code = modelJsonGenerator.valueToCode(block, 'TEXT', 0) || 'null';
  return '{' +   '"_type": "turtle_print", "_blockId": ' + JSON.stringify(block.id) +  ', "TEXT": ' + TEXT_code + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_font'] = function(block) {
  var FONT = block.getFieldValue('FONT');
  var FONTSIZE = block.getFieldValue('FONTSIZE');
  var FONTSTYLE = block.getFieldValue('FONTSTYLE');
  return '{' +   '"_type": "turtle_font", "_blockId": ' + JSON.stringify(block.id) +  ', "FONT": ' + JSON.stringify(FONT) +  ', "FONTSIZE": ' + JSON.stringify(FONTSIZE) +  ', "FONTSTYLE": ' + JSON.stringify(FONTSTYLE) + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_repeat_internal'] = function(block) {
  var TIMES = block.getFieldValue('TIMES');
  var DO_code = modelJsonGenerator.statementToCode(block, 'DO');
  var DO_stmt = (DO_code || '').trim().replace(/,\\s*$/, '');
  return '{' +   '"_type": "turtle_repeat_internal", "_blockId": ' + JSON.stringify(block.id) +  ', "TIMES": ' + JSON.stringify(TIMES) +   ', "DO": ' + (DO_stmt ? '[' + DO_stmt + ']' : '[]') + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_colour'] = function(block) {
  var COLOUR_code = modelJsonGenerator.valueToCode(block, 'COLOUR', 0) || 'null';
  return '{' +   '"_type": "turtle_colour", "_blockId": ' + JSON.stringify(block.id) +  ', "COLOUR": ' + COLOUR_code + ' },\n';
};
	modelJsonGenerator.forBlock['turtle_colour_internal'] = function(block) {
  var COLOUR = block.getFieldValue('COLOUR');
  return '{' +   '"_type": "turtle_colour_internal", "_blockId": ' + JSON.stringify(block.id) +  ', "COLOUR": ' + JSON.stringify(COLOUR) + ' },\n';
};
/* ── Target-language code generation ── */
window.BLOCKLY_DOMAIN_CODEGEN = {
  language: 'javascript',
  fileExtension: 'js',
  blocks: {
'turtle_move': {
  label: 'move',
  templates: {'javascript': '{{DIR}}({{value:VALUE}});'},
  output: false,
  fields: ['DIR'],
  fieldTypes: {'DIR': 'DROPDOWN'},
		      references: [],
		      values: ['VALUE'],
		      statements: []
		    },
'turtle_move_internal': {
  label: 'move with fixed distance',
  templates: {'javascript': '{{DIR}}({{VALUE}});'},
  output: false,
  fields: ['DIR', 'VALUE'],
  fieldTypes: {'DIR': 'DROPDOWN', 'VALUE': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: []
		    },
'turtle_turn': {
  label: 'turn',
  templates: {'javascript': '{{DIR}}({{value:VALUE}});'},
  output: false,
  fields: ['DIR'],
  fieldTypes: {'DIR': 'DROPDOWN'},
		      references: [],
		      values: ['VALUE'],
		      statements: []
		    },
'turtle_turn_internal': {
  label: 'turn with fixed angle',
  templates: {'javascript': '{{DIR}}({{VALUE}});'},
  output: false,
  fields: ['DIR', 'VALUE'],
  fieldTypes: {'DIR': 'DROPDOWN', 'VALUE': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: []
		    },
'turtle_width': {
  label: 'set width',
  templates: {'javascript': 'penWidth({{value:WIDTH}});'},
  output: false,
  fields: [],
  fieldTypes: {},
		      references: [],
		      values: ['WIDTH'],
		      statements: []
		    },
'turtle_pen': {
  label: 'pen',
  templates: {'javascript': '{{PEN}}();'},
  output: false,
  fields: ['PEN'],
  fieldTypes: {'PEN': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: []
		    },
'turtle_visibility': {
  label: 'turtle visibility',
  templates: {'javascript': '{{VISIBILITY}}();'},
  output: false,
  fields: ['VISIBILITY'],
  fieldTypes: {'VISIBILITY': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: []
		    },
'turtle_print': {
  label: 'print',
  templates: {'javascript': 'print({{value:TEXT}});'},
  output: false,
  fields: [],
  fieldTypes: {},
		      references: [],
		      values: ['TEXT'],
		      statements: []
		    },
'turtle_font': {
  label: 'font',
  templates: {'javascript': 'font(\'{{FONT}}\', {{FONTSIZE}}, \'{{FONTSTYLE}}\');'},
  output: false,
  fields: ['FONT', 'FONTSIZE', 'FONTSTYLE'],
  fieldTypes: {'FONT': 'DROPDOWN', 'FONTSIZE': 'FLOAT', 'FONTSTYLE': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: []
		    },
'turtle_repeat_internal': {
  label: 'repeat',
  templates: {'javascript': 'for (let count = 0; count < {{TIMES}}; count++) {\n{{statements:DO}}\n}'},
  output: false,
  fields: ['TIMES'],
  fieldTypes: {'TIMES': 'DROPDOWN'},
		      references: [],
		      values: [],
		      statements: ['DO']
		    },
'turtle_colour': {
  label: 'set colour',
  templates: {'javascript': 'penColour({{value:COLOUR}});'},
  output: false,
  fields: [],
  fieldTypes: {},
		      references: [],
		      values: ['COLOUR'],
		      statements: []
		    },
'turtle_colour_internal': {
  label: 'set fixed colour',
  templates: {'javascript': 'penColour(\'{{COLOUR}}\');'},
  output: false,
  fields: ['COLOUR'],
  fieldTypes: {'COLOUR': 'COLOUR'},
		      references: [],
		      values: [],
		      statements: []
		    }
  }
};

window.BLOCKLY_CODE_TARGETS = {
  javascript: { label: 'JavaScript', extension: 'js', generator: javascript.javascriptGenerator },
  python: { label: 'Python', extension: 'py', generator: python.pythonGenerator },
  lua: { label: 'Lua', extension: 'lua', generator: lua.luaGenerator },
  php: { label: 'PHP', extension: 'php', generator: php.phpGenerator },
  dart: { label: 'Dart', extension: 'dart', generator: dart.dartGenerator }
};

function configuredCodeLanguage() {
  var configured = window.BLOCKLY_DOMAIN_CODEGEN.language;
  return window.BLOCKLY_CODE_TARGETS[configured] ? configured : 'javascript';
}

function domainTemplateFor(config, language) {
  return config && config.templates ? config.templates[language] || null : null;
}

function applyDomainTemplate(block, config, template, generator, language) {
  return template
    .replace(/\{\{\s*(value|statement|statements|children):\s*([A-Za-z_][\w-]*)\s*\}\}/g, function(_, kind, name) {
      if (kind === 'value') return generator.valueToCode(block, name, 0) || '';
      return generator.statementToCode(block, name) || '';
    })
    .replace(/\{\{\s*type\s*\}\}/g, block.type)
    .replace(/\{\{\s*([A-Za-z_][\w-]*)\s*\}\}/g, function(_, name) {
      return domainFieldText(block, config, name, language);
    });
}

function domainFieldText(block, config, name, language) {
  var value = block.getFieldValue(name);
  if (value === null || value === undefined) return '';
  var type = config && config.fieldTypes ? config.fieldTypes[name] : null;
  if (type === 'BOOLEAN') {
    var truthy = value === true || value === 'TRUE' || value === 'true';
    if (language === 'python') return truthy ? 'True' : 'False';
    return truthy ? 'true' : 'false';
  }
  return String(value);
}

function registerDomainCodeGenerators() {
  Object.keys(window.BLOCKLY_CODE_TARGETS).forEach(function(language) {
    var target = window.BLOCKLY_CODE_TARGETS[language];
    Object.keys(window.BLOCKLY_DOMAIN_CODEGEN.blocks).forEach(function(type) {
      var config = window.BLOCKLY_DOMAIN_CODEGEN.blocks[type];
      target.generator.forBlock[type] = function(block, generator) {
        var template = domainTemplateFor(config, language);
        if (!template) {
          throw new Error('No ' + target.label + ' code template is configured for custom block "' + type + '".');
        }
        var code = applyDomainTemplate(block, config, template, generator, language);
        if (config.output) return [code, 0];
        return code && !code.endsWith('\n') ? code + '\n' : code;
      };
    });
  });
}

function generateCodeForTarget(workspace, language) {
  var target = window.BLOCKLY_CODE_TARGETS[language];
  if (!target) throw new Error('Unsupported code language: ' + language);
  return target.generator.workspaceToCode(workspace);
}

function generateDomainCode(workspace) {
  return generateCodeForTarget(workspace, configuredCodeLanguage());
}

registerDomainCodeGenerators();

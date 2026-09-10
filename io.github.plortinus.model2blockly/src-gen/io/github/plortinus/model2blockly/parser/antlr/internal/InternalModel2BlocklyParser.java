package io.github.plortinus.model2blockly.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import io.github.plortinus.model2blockly.services.Model2BlocklyGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalModel2BlocklyParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'domain'", "'codeLanguage'", "'codeFileExtension'", "'runtimeKind'", "'category'", "'label'", "'colour'", "'{'", "'}'", "'abstract'", "'output'", "'as'", "'class'", "'extends'", "'message0'", "'tooltip'", "'helpUrl'", "'inputsInline'", "'inline'", "'code'", "'attribute'", "':'", "'default'", "'min'", "'max'", "'src'", "'width'", "'height'", "'alt'", "'required'", "'modelId'", "'unique'", "'nonUnique'", "'ordered'", "'unordered'", "'contains'", "'['", "'..'", "']'", "'reference'", "'opposite'", "'value'", "'shadow'", "'widget'", "'uiLabel'", "'help'", "'placeholder'", "'group'", "'order'", "'readonly'", "'hidden'", "'variant'", "'referenceLabelField'", "'enum'", "','", "'='", "'constraint'", "'on'", "'must'", "'follow'", "'validation'", "'errorMessage'", "'workspace'", "'text'", "'textarea'", "'number'", "'slider'", "'switch'", "'checkbox'", "'select'", "'radio'", "'color'", "'angle'", "'image'", "'reference-select'", "'slot'", "'expression-slot'", "'compact'", "'prominent'", "'string'", "'int'", "'boolean'", "'float'", "'expression'", "'condition'", "'js'", "'ocl'", "'true'", "'false'"
    };
    public static final int T__50=50;
    public static final int T__59=59;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__57=57;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=4;
    public static final int RULE_INT=6;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__67=67;
    public static final int T__68=68;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__64=64;
    public static final int T__65=65;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;
    public static final int T__91=91;
    public static final int T__92=92;
    public static final int T__93=93;
    public static final int T__94=94;
    public static final int T__90=90;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__99=99;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__95=95;
    public static final int T__96=96;
    public static final int T__97=97;
    public static final int T__98=98;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__77=77;
    public static final int T__78=78;
    public static final int T__79=79;
    public static final int T__73=73;
    public static final int EOF=-1;
    public static final int T__74=74;
    public static final int T__75=75;
    public static final int T__76=76;
    public static final int T__80=80;
    public static final int T__81=81;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__88=88;
    public static final int T__89=89;
    public static final int T__84=84;
    public static final int T__85=85;
    public static final int T__86=86;
    public static final int T__87=87;

    // delegates
    // delegators


        public InternalModel2BlocklyParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalModel2BlocklyParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalModel2BlocklyParser.tokenNames; }
    public String getGrammarFileName() { return "InternalModel2Blockly.g"; }



     	private Model2BlocklyGrammarAccess grammarAccess;

        public InternalModel2BlocklyParser(TokenStream input, Model2BlocklyGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "DomainModel";
       	}

       	@Override
       	protected Model2BlocklyGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleDomainModel"
    // InternalModel2Blockly.g:65:1: entryRuleDomainModel returns [EObject current=null] : iv_ruleDomainModel= ruleDomainModel EOF ;
    public final EObject entryRuleDomainModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDomainModel = null;


        try {
            // InternalModel2Blockly.g:65:52: (iv_ruleDomainModel= ruleDomainModel EOF )
            // InternalModel2Blockly.g:66:2: iv_ruleDomainModel= ruleDomainModel EOF
            {
             newCompositeNode(grammarAccess.getDomainModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDomainModel=ruleDomainModel();

            state._fsp--;

             current =iv_ruleDomainModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDomainModel"


    // $ANTLR start "ruleDomainModel"
    // InternalModel2Blockly.g:72:1: ruleDomainModel returns [EObject current=null] : (otherlv_0= 'domain' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )? (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )? (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )? ( (lv_workspace_8_0= ruleWorkspaceConfig ) )? ( (lv_categories_9_0= ruleCategoryDef ) )* ( (lv_classes_10_0= ruleClassDef ) )* ( (lv_constraints_11_0= ruleConstraintDef ) )* ( (lv_validations_12_0= ruleValidationDef ) )* ) ;
    public final EObject ruleDomainModel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_codeLanguage_3_0=null;
        Token otherlv_4=null;
        Token lv_codeFileExtension_5_0=null;
        Token otherlv_6=null;
        Token lv_runtimeKind_7_0=null;
        EObject lv_workspace_8_0 = null;

        EObject lv_categories_9_0 = null;

        EObject lv_classes_10_0 = null;

        EObject lv_constraints_11_0 = null;

        EObject lv_validations_12_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:78:2: ( (otherlv_0= 'domain' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )? (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )? (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )? ( (lv_workspace_8_0= ruleWorkspaceConfig ) )? ( (lv_categories_9_0= ruleCategoryDef ) )* ( (lv_classes_10_0= ruleClassDef ) )* ( (lv_constraints_11_0= ruleConstraintDef ) )* ( (lv_validations_12_0= ruleValidationDef ) )* ) )
            // InternalModel2Blockly.g:79:2: (otherlv_0= 'domain' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )? (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )? (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )? ( (lv_workspace_8_0= ruleWorkspaceConfig ) )? ( (lv_categories_9_0= ruleCategoryDef ) )* ( (lv_classes_10_0= ruleClassDef ) )* ( (lv_constraints_11_0= ruleConstraintDef ) )* ( (lv_validations_12_0= ruleValidationDef ) )* )
            {
            // InternalModel2Blockly.g:79:2: (otherlv_0= 'domain' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )? (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )? (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )? ( (lv_workspace_8_0= ruleWorkspaceConfig ) )? ( (lv_categories_9_0= ruleCategoryDef ) )* ( (lv_classes_10_0= ruleClassDef ) )* ( (lv_constraints_11_0= ruleConstraintDef ) )* ( (lv_validations_12_0= ruleValidationDef ) )* )
            // InternalModel2Blockly.g:80:3: otherlv_0= 'domain' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )? (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )? (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )? ( (lv_workspace_8_0= ruleWorkspaceConfig ) )? ( (lv_categories_9_0= ruleCategoryDef ) )* ( (lv_classes_10_0= ruleClassDef ) )* ( (lv_constraints_11_0= ruleConstraintDef ) )* ( (lv_validations_12_0= ruleValidationDef ) )*
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getDomainModelAccess().getDomainKeyword_0());
            		
            // InternalModel2Blockly.g:84:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalModel2Blockly.g:85:4: (lv_name_1_0= RULE_ID )
            {
            // InternalModel2Blockly.g:85:4: (lv_name_1_0= RULE_ID )
            // InternalModel2Blockly.g:86:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getDomainModelAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDomainModelRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:102:3: (otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==12) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalModel2Blockly.g:103:4: otherlv_2= 'codeLanguage' ( (lv_codeLanguage_3_0= RULE_STRING ) )
                    {
                    otherlv_2=(Token)match(input,12,FOLLOW_5); 

                    				newLeafNode(otherlv_2, grammarAccess.getDomainModelAccess().getCodeLanguageKeyword_2_0());
                    			
                    // InternalModel2Blockly.g:107:4: ( (lv_codeLanguage_3_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:108:5: (lv_codeLanguage_3_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:108:5: (lv_codeLanguage_3_0= RULE_STRING )
                    // InternalModel2Blockly.g:109:6: lv_codeLanguage_3_0= RULE_STRING
                    {
                    lv_codeLanguage_3_0=(Token)match(input,RULE_STRING,FOLLOW_6); 

                    						newLeafNode(lv_codeLanguage_3_0, grammarAccess.getDomainModelAccess().getCodeLanguageSTRINGTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDomainModelRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"codeLanguage",
                    							lv_codeLanguage_3_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:126:3: (otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) ) )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==13) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalModel2Blockly.g:127:4: otherlv_4= 'codeFileExtension' ( (lv_codeFileExtension_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,13,FOLLOW_5); 

                    				newLeafNode(otherlv_4, grammarAccess.getDomainModelAccess().getCodeFileExtensionKeyword_3_0());
                    			
                    // InternalModel2Blockly.g:131:4: ( (lv_codeFileExtension_5_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:132:5: (lv_codeFileExtension_5_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:132:5: (lv_codeFileExtension_5_0= RULE_STRING )
                    // InternalModel2Blockly.g:133:6: lv_codeFileExtension_5_0= RULE_STRING
                    {
                    lv_codeFileExtension_5_0=(Token)match(input,RULE_STRING,FOLLOW_7); 

                    						newLeafNode(lv_codeFileExtension_5_0, grammarAccess.getDomainModelAccess().getCodeFileExtensionSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDomainModelRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"codeFileExtension",
                    							lv_codeFileExtension_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:150:3: (otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==14) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalModel2Blockly.g:151:4: otherlv_6= 'runtimeKind' ( (lv_runtimeKind_7_0= RULE_STRING ) )
                    {
                    otherlv_6=(Token)match(input,14,FOLLOW_5); 

                    				newLeafNode(otherlv_6, grammarAccess.getDomainModelAccess().getRuntimeKindKeyword_4_0());
                    			
                    // InternalModel2Blockly.g:155:4: ( (lv_runtimeKind_7_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:156:5: (lv_runtimeKind_7_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:156:5: (lv_runtimeKind_7_0= RULE_STRING )
                    // InternalModel2Blockly.g:157:6: lv_runtimeKind_7_0= RULE_STRING
                    {
                    lv_runtimeKind_7_0=(Token)match(input,RULE_STRING,FOLLOW_8); 

                    						newLeafNode(lv_runtimeKind_7_0, grammarAccess.getDomainModelAccess().getRuntimeKindSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDomainModelRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"runtimeKind",
                    							lv_runtimeKind_7_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:174:3: ( (lv_workspace_8_0= ruleWorkspaceConfig ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==73) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalModel2Blockly.g:175:4: (lv_workspace_8_0= ruleWorkspaceConfig )
                    {
                    // InternalModel2Blockly.g:175:4: (lv_workspace_8_0= ruleWorkspaceConfig )
                    // InternalModel2Blockly.g:176:5: lv_workspace_8_0= ruleWorkspaceConfig
                    {

                    					newCompositeNode(grammarAccess.getDomainModelAccess().getWorkspaceWorkspaceConfigParserRuleCall_5_0());
                    				
                    pushFollow(FOLLOW_9);
                    lv_workspace_8_0=ruleWorkspaceConfig();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDomainModelRule());
                    					}
                    					set(
                    						current,
                    						"workspace",
                    						lv_workspace_8_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.WorkspaceConfig");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:193:3: ( (lv_categories_9_0= ruleCategoryDef ) )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==15) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalModel2Blockly.g:194:4: (lv_categories_9_0= ruleCategoryDef )
            	    {
            	    // InternalModel2Blockly.g:194:4: (lv_categories_9_0= ruleCategoryDef )
            	    // InternalModel2Blockly.g:195:5: lv_categories_9_0= ruleCategoryDef
            	    {

            	    					newCompositeNode(grammarAccess.getDomainModelAccess().getCategoriesCategoryDefParserRuleCall_6_0());
            	    				
            	    pushFollow(FOLLOW_9);
            	    lv_categories_9_0=ruleCategoryDef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDomainModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"categories",
            	    						lv_categories_9_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.CategoryDef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

            // InternalModel2Blockly.g:212:3: ( (lv_classes_10_0= ruleClassDef ) )*
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( ((LA6_0>=20 && LA6_0<=21)||LA6_0==23) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalModel2Blockly.g:213:4: (lv_classes_10_0= ruleClassDef )
            	    {
            	    // InternalModel2Blockly.g:213:4: (lv_classes_10_0= ruleClassDef )
            	    // InternalModel2Blockly.g:214:5: lv_classes_10_0= ruleClassDef
            	    {

            	    					newCompositeNode(grammarAccess.getDomainModelAccess().getClassesClassDefParserRuleCall_7_0());
            	    				
            	    pushFollow(FOLLOW_10);
            	    lv_classes_10_0=ruleClassDef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDomainModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"classes",
            	    						lv_classes_10_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.ClassDef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop6;
                }
            } while (true);

            // InternalModel2Blockly.g:231:3: ( (lv_constraints_11_0= ruleConstraintDef ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0==67) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalModel2Blockly.g:232:4: (lv_constraints_11_0= ruleConstraintDef )
            	    {
            	    // InternalModel2Blockly.g:232:4: (lv_constraints_11_0= ruleConstraintDef )
            	    // InternalModel2Blockly.g:233:5: lv_constraints_11_0= ruleConstraintDef
            	    {

            	    					newCompositeNode(grammarAccess.getDomainModelAccess().getConstraintsConstraintDefParserRuleCall_8_0());
            	    				
            	    pushFollow(FOLLOW_11);
            	    lv_constraints_11_0=ruleConstraintDef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDomainModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"constraints",
            	    						lv_constraints_11_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.ConstraintDef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            // InternalModel2Blockly.g:250:3: ( (lv_validations_12_0= ruleValidationDef ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==71) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalModel2Blockly.g:251:4: (lv_validations_12_0= ruleValidationDef )
            	    {
            	    // InternalModel2Blockly.g:251:4: (lv_validations_12_0= ruleValidationDef )
            	    // InternalModel2Blockly.g:252:5: lv_validations_12_0= ruleValidationDef
            	    {

            	    					newCompositeNode(grammarAccess.getDomainModelAccess().getValidationsValidationDefParserRuleCall_9_0());
            	    				
            	    pushFollow(FOLLOW_12);
            	    lv_validations_12_0=ruleValidationDef();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDomainModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"validations",
            	    						lv_validations_12_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.ValidationDef");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDomainModel"


    // $ANTLR start "entryRuleCategoryDef"
    // InternalModel2Blockly.g:273:1: entryRuleCategoryDef returns [EObject current=null] : iv_ruleCategoryDef= ruleCategoryDef EOF ;
    public final EObject entryRuleCategoryDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCategoryDef = null;


        try {
            // InternalModel2Blockly.g:273:52: (iv_ruleCategoryDef= ruleCategoryDef EOF )
            // InternalModel2Blockly.g:274:2: iv_ruleCategoryDef= ruleCategoryDef EOF
            {
             newCompositeNode(grammarAccess.getCategoryDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCategoryDef=ruleCategoryDef();

            state._fsp--;

             current =iv_ruleCategoryDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCategoryDef"


    // $ANTLR start "ruleCategoryDef"
    // InternalModel2Blockly.g:280:1: ruleCategoryDef returns [EObject current=null] : (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )? (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )? (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )? ) ;
    public final EObject ruleCategoryDef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_label_3_0=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        AntlrDatatypeRuleToken lv_colour_5_0 = null;

        EObject lv_subcategories_7_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:286:2: ( (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )? (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )? (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )? ) )
            // InternalModel2Blockly.g:287:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )? (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )? (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )? )
            {
            // InternalModel2Blockly.g:287:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )? (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )? (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )? )
            // InternalModel2Blockly.g:288:3: otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )? (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )? (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )?
            {
            otherlv_0=(Token)match(input,15,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCategoryDefAccess().getCategoryKeyword_0());
            		
            // InternalModel2Blockly.g:292:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalModel2Blockly.g:293:4: (lv_name_1_0= RULE_ID )
            {
            // InternalModel2Blockly.g:293:4: (lv_name_1_0= RULE_ID )
            // InternalModel2Blockly.g:294:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_13); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCategoryDefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCategoryDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:310:3: (otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==16) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalModel2Blockly.g:311:4: otherlv_2= 'label' ( (lv_label_3_0= RULE_STRING ) )
                    {
                    otherlv_2=(Token)match(input,16,FOLLOW_5); 

                    				newLeafNode(otherlv_2, grammarAccess.getCategoryDefAccess().getLabelKeyword_2_0());
                    			
                    // InternalModel2Blockly.g:315:4: ( (lv_label_3_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:316:5: (lv_label_3_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:316:5: (lv_label_3_0= RULE_STRING )
                    // InternalModel2Blockly.g:317:6: lv_label_3_0= RULE_STRING
                    {
                    lv_label_3_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

                    						newLeafNode(lv_label_3_0, grammarAccess.getCategoryDefAccess().getLabelSTRINGTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCategoryDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"label",
                    							lv_label_3_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:334:3: (otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==17) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalModel2Blockly.g:335:4: otherlv_4= 'colour' ( (lv_colour_5_0= ruleColourValue ) )
                    {
                    otherlv_4=(Token)match(input,17,FOLLOW_15); 

                    				newLeafNode(otherlv_4, grammarAccess.getCategoryDefAccess().getColourKeyword_3_0());
                    			
                    // InternalModel2Blockly.g:339:4: ( (lv_colour_5_0= ruleColourValue ) )
                    // InternalModel2Blockly.g:340:5: (lv_colour_5_0= ruleColourValue )
                    {
                    // InternalModel2Blockly.g:340:5: (lv_colour_5_0= ruleColourValue )
                    // InternalModel2Blockly.g:341:6: lv_colour_5_0= ruleColourValue
                    {

                    						newCompositeNode(grammarAccess.getCategoryDefAccess().getColourColourValueParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_16);
                    lv_colour_5_0=ruleColourValue();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCategoryDefRule());
                    						}
                    						set(
                    							current,
                    							"colour",
                    							lv_colour_5_0,
                    							"io.github.plortinus.model2blockly.Model2Blockly.ColourValue");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:359:3: (otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}' )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==18) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalModel2Blockly.g:360:4: otherlv_6= '{' ( (lv_subcategories_7_0= ruleCategoryDef ) )* otherlv_8= '}'
                    {
                    otherlv_6=(Token)match(input,18,FOLLOW_17); 

                    				newLeafNode(otherlv_6, grammarAccess.getCategoryDefAccess().getLeftCurlyBracketKeyword_4_0());
                    			
                    // InternalModel2Blockly.g:364:4: ( (lv_subcategories_7_0= ruleCategoryDef ) )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( (LA11_0==15) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalModel2Blockly.g:365:5: (lv_subcategories_7_0= ruleCategoryDef )
                    	    {
                    	    // InternalModel2Blockly.g:365:5: (lv_subcategories_7_0= ruleCategoryDef )
                    	    // InternalModel2Blockly.g:366:6: lv_subcategories_7_0= ruleCategoryDef
                    	    {

                    	    						newCompositeNode(grammarAccess.getCategoryDefAccess().getSubcategoriesCategoryDefParserRuleCall_4_1_0());
                    	    					
                    	    pushFollow(FOLLOW_17);
                    	    lv_subcategories_7_0=ruleCategoryDef();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getCategoryDefRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"subcategories",
                    	    							lv_subcategories_7_0,
                    	    							"io.github.plortinus.model2blockly.Model2Blockly.CategoryDef");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);

                    otherlv_8=(Token)match(input,19,FOLLOW_2); 

                    				newLeafNode(otherlv_8, grammarAccess.getCategoryDefAccess().getRightCurlyBracketKeyword_4_2());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCategoryDef"


    // $ANTLR start "entryRuleClassDef"
    // InternalModel2Blockly.g:392:1: entryRuleClassDef returns [EObject current=null] : iv_ruleClassDef= ruleClassDef EOF ;
    public final EObject entryRuleClassDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassDef = null;


        try {
            // InternalModel2Blockly.g:392:49: (iv_ruleClassDef= ruleClassDef EOF )
            // InternalModel2Blockly.g:393:2: iv_ruleClassDef= ruleClassDef EOF
            {
             newCompositeNode(grammarAccess.getClassDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassDef=ruleClassDef();

            state._fsp--;

             current =iv_ruleClassDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassDef"


    // $ANTLR start "ruleClassDef"
    // InternalModel2Blockly.g:399:1: ruleClassDef returns [EObject current=null] : ( ( (lv_abstract_0_0= 'abstract' ) )? ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )? otherlv_4= 'class' ( (lv_name_5_0= RULE_ID ) ) (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )? (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )? (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )? (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )? (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )? (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )? (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )? (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )? ( (lv_inline_22_0= 'inline' ) )? (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )? otherlv_25= '{' ( (lv_features_26_0= ruleFeature ) )* otherlv_27= '}' ) ;
    public final EObject ruleClassDef() throws RecognitionException {
        EObject current = null;

        Token lv_abstract_0_0=null;
        Token lv_output_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_name_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_12=null;
        Token lv_label_13_0=null;
        Token otherlv_14=null;
        Token lv_message0_15_0=null;
        Token otherlv_16=null;
        Token lv_tooltip_17_0=null;
        Token otherlv_18=null;
        Token lv_helpUrl_19_0=null;
        Token otherlv_20=null;
        Token lv_inline_22_0=null;
        Token otherlv_23=null;
        Token lv_codeTemplate_24_0=null;
        Token otherlv_25=null;
        Token otherlv_27=null;
        AntlrDatatypeRuleToken lv_colour_11_0 = null;

        Enumerator lv_inputsInline_21_0 = null;

        EObject lv_features_26_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:405:2: ( ( ( (lv_abstract_0_0= 'abstract' ) )? ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )? otherlv_4= 'class' ( (lv_name_5_0= RULE_ID ) ) (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )? (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )? (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )? (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )? (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )? (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )? (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )? (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )? ( (lv_inline_22_0= 'inline' ) )? (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )? otherlv_25= '{' ( (lv_features_26_0= ruleFeature ) )* otherlv_27= '}' ) )
            // InternalModel2Blockly.g:406:2: ( ( (lv_abstract_0_0= 'abstract' ) )? ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )? otherlv_4= 'class' ( (lv_name_5_0= RULE_ID ) ) (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )? (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )? (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )? (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )? (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )? (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )? (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )? (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )? ( (lv_inline_22_0= 'inline' ) )? (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )? otherlv_25= '{' ( (lv_features_26_0= ruleFeature ) )* otherlv_27= '}' )
            {
            // InternalModel2Blockly.g:406:2: ( ( (lv_abstract_0_0= 'abstract' ) )? ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )? otherlv_4= 'class' ( (lv_name_5_0= RULE_ID ) ) (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )? (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )? (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )? (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )? (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )? (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )? (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )? (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )? ( (lv_inline_22_0= 'inline' ) )? (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )? otherlv_25= '{' ( (lv_features_26_0= ruleFeature ) )* otherlv_27= '}' )
            // InternalModel2Blockly.g:407:3: ( (lv_abstract_0_0= 'abstract' ) )? ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )? otherlv_4= 'class' ( (lv_name_5_0= RULE_ID ) ) (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )? (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )? (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )? (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )? (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )? (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )? (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )? (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )? ( (lv_inline_22_0= 'inline' ) )? (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )? otherlv_25= '{' ( (lv_features_26_0= ruleFeature ) )* otherlv_27= '}'
            {
            // InternalModel2Blockly.g:407:3: ( (lv_abstract_0_0= 'abstract' ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==20) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalModel2Blockly.g:408:4: (lv_abstract_0_0= 'abstract' )
                    {
                    // InternalModel2Blockly.g:408:4: (lv_abstract_0_0= 'abstract' )
                    // InternalModel2Blockly.g:409:5: lv_abstract_0_0= 'abstract'
                    {
                    lv_abstract_0_0=(Token)match(input,20,FOLLOW_18); 

                    					newLeafNode(lv_abstract_0_0, grammarAccess.getClassDefAccess().getAbstractAbstractKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getClassDefRule());
                    					}
                    					setWithLastConsumed(current, "abstract", lv_abstract_0_0 != null, "abstract");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:421:3: ( ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )? )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==21) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalModel2Blockly.g:422:4: ( (lv_output_1_0= 'output' ) ) (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )?
                    {
                    // InternalModel2Blockly.g:422:4: ( (lv_output_1_0= 'output' ) )
                    // InternalModel2Blockly.g:423:5: (lv_output_1_0= 'output' )
                    {
                    // InternalModel2Blockly.g:423:5: (lv_output_1_0= 'output' )
                    // InternalModel2Blockly.g:424:6: lv_output_1_0= 'output'
                    {
                    lv_output_1_0=(Token)match(input,21,FOLLOW_19); 

                    						newLeafNode(lv_output_1_0, grammarAccess.getClassDefAccess().getOutputOutputKeyword_1_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(current, "output", lv_output_1_0 != null, "output");
                    					

                    }


                    }

                    // InternalModel2Blockly.g:436:4: (otherlv_2= 'as' ( (otherlv_3= RULE_ID ) ) )?
                    int alt14=2;
                    int LA14_0 = input.LA(1);

                    if ( (LA14_0==22) ) {
                        alt14=1;
                    }
                    switch (alt14) {
                        case 1 :
                            // InternalModel2Blockly.g:437:5: otherlv_2= 'as' ( (otherlv_3= RULE_ID ) )
                            {
                            otherlv_2=(Token)match(input,22,FOLLOW_3); 

                            					newLeafNode(otherlv_2, grammarAccess.getClassDefAccess().getAsKeyword_1_1_0());
                            				
                            // InternalModel2Blockly.g:441:5: ( (otherlv_3= RULE_ID ) )
                            // InternalModel2Blockly.g:442:6: (otherlv_3= RULE_ID )
                            {
                            // InternalModel2Blockly.g:442:6: (otherlv_3= RULE_ID )
                            // InternalModel2Blockly.g:443:7: otherlv_3= RULE_ID
                            {

                            							if (current==null) {
                            								current = createModelElement(grammarAccess.getClassDefRule());
                            							}
                            						
                            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_20); 

                            							newLeafNode(otherlv_3, grammarAccess.getClassDefAccess().getOutputTypeClassDefCrossReference_1_1_1_0());
                            						

                            }


                            }


                            }
                            break;

                    }


                    }
                    break;

            }

            otherlv_4=(Token)match(input,23,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getClassDefAccess().getClassKeyword_2());
            		
            // InternalModel2Blockly.g:460:3: ( (lv_name_5_0= RULE_ID ) )
            // InternalModel2Blockly.g:461:4: (lv_name_5_0= RULE_ID )
            {
            // InternalModel2Blockly.g:461:4: (lv_name_5_0= RULE_ID )
            // InternalModel2Blockly.g:462:5: lv_name_5_0= RULE_ID
            {
            lv_name_5_0=(Token)match(input,RULE_ID,FOLLOW_21); 

            					newLeafNode(lv_name_5_0, grammarAccess.getClassDefAccess().getNameIDTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getClassDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_5_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:478:3: (otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==24) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalModel2Blockly.g:479:4: otherlv_6= 'extends' ( (otherlv_7= RULE_ID ) )
                    {
                    otherlv_6=(Token)match(input,24,FOLLOW_3); 

                    				newLeafNode(otherlv_6, grammarAccess.getClassDefAccess().getExtendsKeyword_4_0());
                    			
                    // InternalModel2Blockly.g:483:4: ( (otherlv_7= RULE_ID ) )
                    // InternalModel2Blockly.g:484:5: (otherlv_7= RULE_ID )
                    {
                    // InternalModel2Blockly.g:484:5: (otherlv_7= RULE_ID )
                    // InternalModel2Blockly.g:485:6: otherlv_7= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    					
                    otherlv_7=(Token)match(input,RULE_ID,FOLLOW_22); 

                    						newLeafNode(otherlv_7, grammarAccess.getClassDefAccess().getSuperClassClassDefCrossReference_4_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:497:3: (otherlv_8= 'category' ( (otherlv_9= RULE_ID ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==15) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalModel2Blockly.g:498:4: otherlv_8= 'category' ( (otherlv_9= RULE_ID ) )
                    {
                    otherlv_8=(Token)match(input,15,FOLLOW_3); 

                    				newLeafNode(otherlv_8, grammarAccess.getClassDefAccess().getCategoryKeyword_5_0());
                    			
                    // InternalModel2Blockly.g:502:4: ( (otherlv_9= RULE_ID ) )
                    // InternalModel2Blockly.g:503:5: (otherlv_9= RULE_ID )
                    {
                    // InternalModel2Blockly.g:503:5: (otherlv_9= RULE_ID )
                    // InternalModel2Blockly.g:504:6: otherlv_9= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    					
                    otherlv_9=(Token)match(input,RULE_ID,FOLLOW_23); 

                    						newLeafNode(otherlv_9, grammarAccess.getClassDefAccess().getCategoryCategoryDefCrossReference_5_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:516:3: (otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==17) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalModel2Blockly.g:517:4: otherlv_10= 'colour' ( (lv_colour_11_0= ruleColourValue ) )
                    {
                    otherlv_10=(Token)match(input,17,FOLLOW_15); 

                    				newLeafNode(otherlv_10, grammarAccess.getClassDefAccess().getColourKeyword_6_0());
                    			
                    // InternalModel2Blockly.g:521:4: ( (lv_colour_11_0= ruleColourValue ) )
                    // InternalModel2Blockly.g:522:5: (lv_colour_11_0= ruleColourValue )
                    {
                    // InternalModel2Blockly.g:522:5: (lv_colour_11_0= ruleColourValue )
                    // InternalModel2Blockly.g:523:6: lv_colour_11_0= ruleColourValue
                    {

                    						newCompositeNode(grammarAccess.getClassDefAccess().getColourColourValueParserRuleCall_6_1_0());
                    					
                    pushFollow(FOLLOW_24);
                    lv_colour_11_0=ruleColourValue();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getClassDefRule());
                    						}
                    						set(
                    							current,
                    							"colour",
                    							lv_colour_11_0,
                    							"io.github.plortinus.model2blockly.Model2Blockly.ColourValue");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:541:3: (otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==16) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalModel2Blockly.g:542:4: otherlv_12= 'label' ( (lv_label_13_0= RULE_STRING ) )
                    {
                    otherlv_12=(Token)match(input,16,FOLLOW_5); 

                    				newLeafNode(otherlv_12, grammarAccess.getClassDefAccess().getLabelKeyword_7_0());
                    			
                    // InternalModel2Blockly.g:546:4: ( (lv_label_13_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:547:5: (lv_label_13_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:547:5: (lv_label_13_0= RULE_STRING )
                    // InternalModel2Blockly.g:548:6: lv_label_13_0= RULE_STRING
                    {
                    lv_label_13_0=(Token)match(input,RULE_STRING,FOLLOW_25); 

                    						newLeafNode(lv_label_13_0, grammarAccess.getClassDefAccess().getLabelSTRINGTerminalRuleCall_7_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"label",
                    							lv_label_13_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:565:3: (otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) ) )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==25) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalModel2Blockly.g:566:4: otherlv_14= 'message0' ( (lv_message0_15_0= RULE_STRING ) )
                    {
                    otherlv_14=(Token)match(input,25,FOLLOW_5); 

                    				newLeafNode(otherlv_14, grammarAccess.getClassDefAccess().getMessage0Keyword_8_0());
                    			
                    // InternalModel2Blockly.g:570:4: ( (lv_message0_15_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:571:5: (lv_message0_15_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:571:5: (lv_message0_15_0= RULE_STRING )
                    // InternalModel2Blockly.g:572:6: lv_message0_15_0= RULE_STRING
                    {
                    lv_message0_15_0=(Token)match(input,RULE_STRING,FOLLOW_26); 

                    						newLeafNode(lv_message0_15_0, grammarAccess.getClassDefAccess().getMessage0STRINGTerminalRuleCall_8_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"message0",
                    							lv_message0_15_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:589:3: (otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) ) )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==26) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalModel2Blockly.g:590:4: otherlv_16= 'tooltip' ( (lv_tooltip_17_0= RULE_STRING ) )
                    {
                    otherlv_16=(Token)match(input,26,FOLLOW_5); 

                    				newLeafNode(otherlv_16, grammarAccess.getClassDefAccess().getTooltipKeyword_9_0());
                    			
                    // InternalModel2Blockly.g:594:4: ( (lv_tooltip_17_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:595:5: (lv_tooltip_17_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:595:5: (lv_tooltip_17_0= RULE_STRING )
                    // InternalModel2Blockly.g:596:6: lv_tooltip_17_0= RULE_STRING
                    {
                    lv_tooltip_17_0=(Token)match(input,RULE_STRING,FOLLOW_27); 

                    						newLeafNode(lv_tooltip_17_0, grammarAccess.getClassDefAccess().getTooltipSTRINGTerminalRuleCall_9_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"tooltip",
                    							lv_tooltip_17_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:613:3: (otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) ) )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==27) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalModel2Blockly.g:614:4: otherlv_18= 'helpUrl' ( (lv_helpUrl_19_0= RULE_STRING ) )
                    {
                    otherlv_18=(Token)match(input,27,FOLLOW_5); 

                    				newLeafNode(otherlv_18, grammarAccess.getClassDefAccess().getHelpUrlKeyword_10_0());
                    			
                    // InternalModel2Blockly.g:618:4: ( (lv_helpUrl_19_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:619:5: (lv_helpUrl_19_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:619:5: (lv_helpUrl_19_0= RULE_STRING )
                    // InternalModel2Blockly.g:620:6: lv_helpUrl_19_0= RULE_STRING
                    {
                    lv_helpUrl_19_0=(Token)match(input,RULE_STRING,FOLLOW_28); 

                    						newLeafNode(lv_helpUrl_19_0, grammarAccess.getClassDefAccess().getHelpUrlSTRINGTerminalRuleCall_10_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"helpUrl",
                    							lv_helpUrl_19_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:637:3: (otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) ) )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==28) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalModel2Blockly.g:638:4: otherlv_20= 'inputsInline' ( (lv_inputsInline_21_0= ruleBoolVal ) )
                    {
                    otherlv_20=(Token)match(input,28,FOLLOW_29); 

                    				newLeafNode(otherlv_20, grammarAccess.getClassDefAccess().getInputsInlineKeyword_11_0());
                    			
                    // InternalModel2Blockly.g:642:4: ( (lv_inputsInline_21_0= ruleBoolVal ) )
                    // InternalModel2Blockly.g:643:5: (lv_inputsInline_21_0= ruleBoolVal )
                    {
                    // InternalModel2Blockly.g:643:5: (lv_inputsInline_21_0= ruleBoolVal )
                    // InternalModel2Blockly.g:644:6: lv_inputsInline_21_0= ruleBoolVal
                    {

                    						newCompositeNode(grammarAccess.getClassDefAccess().getInputsInlineBoolValEnumRuleCall_11_1_0());
                    					
                    pushFollow(FOLLOW_30);
                    lv_inputsInline_21_0=ruleBoolVal();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getClassDefRule());
                    						}
                    						set(
                    							current,
                    							"inputsInline",
                    							lv_inputsInline_21_0,
                    							"io.github.plortinus.model2blockly.Model2Blockly.BoolVal");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:662:3: ( (lv_inline_22_0= 'inline' ) )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==29) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalModel2Blockly.g:663:4: (lv_inline_22_0= 'inline' )
                    {
                    // InternalModel2Blockly.g:663:4: (lv_inline_22_0= 'inline' )
                    // InternalModel2Blockly.g:664:5: lv_inline_22_0= 'inline'
                    {
                    lv_inline_22_0=(Token)match(input,29,FOLLOW_31); 

                    					newLeafNode(lv_inline_22_0, grammarAccess.getClassDefAccess().getInlineInlineKeyword_12_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getClassDefRule());
                    					}
                    					setWithLastConsumed(current, "inline", lv_inline_22_0 != null, "inline");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:676:3: (otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) ) )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==30) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalModel2Blockly.g:677:4: otherlv_23= 'code' ( (lv_codeTemplate_24_0= RULE_STRING ) )
                    {
                    otherlv_23=(Token)match(input,30,FOLLOW_5); 

                    				newLeafNode(otherlv_23, grammarAccess.getClassDefAccess().getCodeKeyword_13_0());
                    			
                    // InternalModel2Blockly.g:681:4: ( (lv_codeTemplate_24_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:682:5: (lv_codeTemplate_24_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:682:5: (lv_codeTemplate_24_0= RULE_STRING )
                    // InternalModel2Blockly.g:683:6: lv_codeTemplate_24_0= RULE_STRING
                    {
                    lv_codeTemplate_24_0=(Token)match(input,RULE_STRING,FOLLOW_32); 

                    						newLeafNode(lv_codeTemplate_24_0, grammarAccess.getClassDefAccess().getCodeTemplateSTRINGTerminalRuleCall_13_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getClassDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"codeTemplate",
                    							lv_codeTemplate_24_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_25=(Token)match(input,18,FOLLOW_33); 

            			newLeafNode(otherlv_25, grammarAccess.getClassDefAccess().getLeftCurlyBracketKeyword_14());
            		
            // InternalModel2Blockly.g:704:3: ( (lv_features_26_0= ruleFeature ) )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( (LA26_0==31||LA26_0==46||LA26_0==50||LA26_0==52) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalModel2Blockly.g:705:4: (lv_features_26_0= ruleFeature )
            	    {
            	    // InternalModel2Blockly.g:705:4: (lv_features_26_0= ruleFeature )
            	    // InternalModel2Blockly.g:706:5: lv_features_26_0= ruleFeature
            	    {

            	    					newCompositeNode(grammarAccess.getClassDefAccess().getFeaturesFeatureParserRuleCall_15_0());
            	    				
            	    pushFollow(FOLLOW_33);
            	    lv_features_26_0=ruleFeature();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getClassDefRule());
            	    					}
            	    					add(
            	    						current,
            	    						"features",
            	    						lv_features_26_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.Feature");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);

            otherlv_27=(Token)match(input,19,FOLLOW_2); 

            			newLeafNode(otherlv_27, grammarAccess.getClassDefAccess().getRightCurlyBracketKeyword_16());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassDef"


    // $ANTLR start "entryRuleFeature"
    // InternalModel2Blockly.g:731:1: entryRuleFeature returns [EObject current=null] : iv_ruleFeature= ruleFeature EOF ;
    public final EObject entryRuleFeature() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFeature = null;


        try {
            // InternalModel2Blockly.g:731:48: (iv_ruleFeature= ruleFeature EOF )
            // InternalModel2Blockly.g:732:2: iv_ruleFeature= ruleFeature EOF
            {
             newCompositeNode(grammarAccess.getFeatureRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFeature=ruleFeature();

            state._fsp--;

             current =iv_ruleFeature; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFeature"


    // $ANTLR start "ruleFeature"
    // InternalModel2Blockly.g:738:1: ruleFeature returns [EObject current=null] : (this_Attribute_0= ruleAttribute | this_Containment_1= ruleContainment | this_Reference_2= ruleReference | this_ValueInput_3= ruleValueInput ) ;
    public final EObject ruleFeature() throws RecognitionException {
        EObject current = null;

        EObject this_Attribute_0 = null;

        EObject this_Containment_1 = null;

        EObject this_Reference_2 = null;

        EObject this_ValueInput_3 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:744:2: ( (this_Attribute_0= ruleAttribute | this_Containment_1= ruleContainment | this_Reference_2= ruleReference | this_ValueInput_3= ruleValueInput ) )
            // InternalModel2Blockly.g:745:2: (this_Attribute_0= ruleAttribute | this_Containment_1= ruleContainment | this_Reference_2= ruleReference | this_ValueInput_3= ruleValueInput )
            {
            // InternalModel2Blockly.g:745:2: (this_Attribute_0= ruleAttribute | this_Containment_1= ruleContainment | this_Reference_2= ruleReference | this_ValueInput_3= ruleValueInput )
            int alt27=4;
            switch ( input.LA(1) ) {
            case 31:
                {
                alt27=1;
                }
                break;
            case 46:
                {
                alt27=2;
                }
                break;
            case 50:
                {
                alt27=3;
                }
                break;
            case 52:
                {
                alt27=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }

            switch (alt27) {
                case 1 :
                    // InternalModel2Blockly.g:746:3: this_Attribute_0= ruleAttribute
                    {

                    			newCompositeNode(grammarAccess.getFeatureAccess().getAttributeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Attribute_0=ruleAttribute();

                    state._fsp--;


                    			current = this_Attribute_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:755:3: this_Containment_1= ruleContainment
                    {

                    			newCompositeNode(grammarAccess.getFeatureAccess().getContainmentParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Containment_1=ruleContainment();

                    state._fsp--;


                    			current = this_Containment_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:764:3: this_Reference_2= ruleReference
                    {

                    			newCompositeNode(grammarAccess.getFeatureAccess().getReferenceParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Reference_2=ruleReference();

                    state._fsp--;


                    			current = this_Reference_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:773:3: this_ValueInput_3= ruleValueInput
                    {

                    			newCompositeNode(grammarAccess.getFeatureAccess().getValueInputParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_ValueInput_3=ruleValueInput();

                    state._fsp--;


                    			current = this_ValueInput_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFeature"


    // $ANTLR start "entryRuleAttribute"
    // InternalModel2Blockly.g:785:1: entryRuleAttribute returns [EObject current=null] : iv_ruleAttribute= ruleAttribute EOF ;
    public final EObject entryRuleAttribute() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAttribute = null;


        try {
            // InternalModel2Blockly.g:785:50: (iv_ruleAttribute= ruleAttribute EOF )
            // InternalModel2Blockly.g:786:2: iv_ruleAttribute= ruleAttribute EOF
            {
             newCompositeNode(grammarAccess.getAttributeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAttribute=ruleAttribute();

            state._fsp--;

             current =iv_ruleAttribute; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAttribute"


    // $ANTLR start "ruleAttribute"
    // InternalModel2Blockly.g:792:1: ruleAttribute returns [EObject current=null] : (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleAttributeType ) ) ( (lv_cardinality_4_0= ruleCardinality ) )? (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )? (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )? (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )? (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )? (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )? (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )? (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )? ( (lv_required_19_0= 'required' ) )? ( (lv_id_20_0= 'modelId' ) )? ( (lv_unique_21_0= 'unique' ) )? ( (lv_nonUnique_22_0= 'nonUnique' ) )? ( (lv_ordered_23_0= 'ordered' ) )? ( (lv_unordered_24_0= 'unordered' ) )? ( (lv_ui_25_0= ruleUiOptions ) )? ) ;
    public final EObject ruleAttribute() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        Token lv_defaultValue_6_0=null;
        Token otherlv_7=null;
        Token lv_min_8_0=null;
        Token otherlv_9=null;
        Token lv_max_10_0=null;
        Token otherlv_11=null;
        Token lv_imageUrl_12_0=null;
        Token otherlv_13=null;
        Token lv_imageWidth_14_0=null;
        Token otherlv_15=null;
        Token lv_imageHeight_16_0=null;
        Token otherlv_17=null;
        Token lv_imageAlt_18_0=null;
        Token lv_required_19_0=null;
        Token lv_id_20_0=null;
        Token lv_unique_21_0=null;
        Token lv_nonUnique_22_0=null;
        Token lv_ordered_23_0=null;
        Token lv_unordered_24_0=null;
        EObject lv_type_3_0 = null;

        EObject lv_cardinality_4_0 = null;

        EObject lv_ui_25_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:798:2: ( (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleAttributeType ) ) ( (lv_cardinality_4_0= ruleCardinality ) )? (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )? (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )? (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )? (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )? (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )? (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )? (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )? ( (lv_required_19_0= 'required' ) )? ( (lv_id_20_0= 'modelId' ) )? ( (lv_unique_21_0= 'unique' ) )? ( (lv_nonUnique_22_0= 'nonUnique' ) )? ( (lv_ordered_23_0= 'ordered' ) )? ( (lv_unordered_24_0= 'unordered' ) )? ( (lv_ui_25_0= ruleUiOptions ) )? ) )
            // InternalModel2Blockly.g:799:2: (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleAttributeType ) ) ( (lv_cardinality_4_0= ruleCardinality ) )? (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )? (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )? (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )? (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )? (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )? (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )? (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )? ( (lv_required_19_0= 'required' ) )? ( (lv_id_20_0= 'modelId' ) )? ( (lv_unique_21_0= 'unique' ) )? ( (lv_nonUnique_22_0= 'nonUnique' ) )? ( (lv_ordered_23_0= 'ordered' ) )? ( (lv_unordered_24_0= 'unordered' ) )? ( (lv_ui_25_0= ruleUiOptions ) )? )
            {
            // InternalModel2Blockly.g:799:2: (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleAttributeType ) ) ( (lv_cardinality_4_0= ruleCardinality ) )? (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )? (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )? (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )? (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )? (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )? (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )? (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )? ( (lv_required_19_0= 'required' ) )? ( (lv_id_20_0= 'modelId' ) )? ( (lv_unique_21_0= 'unique' ) )? ( (lv_nonUnique_22_0= 'nonUnique' ) )? ( (lv_ordered_23_0= 'ordered' ) )? ( (lv_unordered_24_0= 'unordered' ) )? ( (lv_ui_25_0= ruleUiOptions ) )? )
            // InternalModel2Blockly.g:800:3: otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleAttributeType ) ) ( (lv_cardinality_4_0= ruleCardinality ) )? (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )? (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )? (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )? (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )? (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )? (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )? (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )? ( (lv_required_19_0= 'required' ) )? ( (lv_id_20_0= 'modelId' ) )? ( (lv_unique_21_0= 'unique' ) )? ( (lv_nonUnique_22_0= 'nonUnique' ) )? ( (lv_ordered_23_0= 'ordered' ) )? ( (lv_unordered_24_0= 'unordered' ) )? ( (lv_ui_25_0= ruleUiOptions ) )?
            {
            otherlv_0=(Token)match(input,31,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getAttributeAccess().getAttributeKeyword_0());
            		
            // InternalModel2Blockly.g:804:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalModel2Blockly.g:805:4: (lv_name_1_0= RULE_ID )
            {
            // InternalModel2Blockly.g:805:4: (lv_name_1_0= RULE_ID )
            // InternalModel2Blockly.g:806:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_name_1_0, grammarAccess.getAttributeAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAttributeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,32,FOLLOW_35); 

            			newLeafNode(otherlv_2, grammarAccess.getAttributeAccess().getColonKeyword_2());
            		
            // InternalModel2Blockly.g:826:3: ( (lv_type_3_0= ruleAttributeType ) )
            // InternalModel2Blockly.g:827:4: (lv_type_3_0= ruleAttributeType )
            {
            // InternalModel2Blockly.g:827:4: (lv_type_3_0= ruleAttributeType )
            // InternalModel2Blockly.g:828:5: lv_type_3_0= ruleAttributeType
            {

            					newCompositeNode(grammarAccess.getAttributeAccess().getTypeAttributeTypeParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_36);
            lv_type_3_0=ruleAttributeType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAttributeRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_3_0,
            						"io.github.plortinus.model2blockly.Model2Blockly.AttributeType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalModel2Blockly.g:845:3: ( (lv_cardinality_4_0= ruleCardinality ) )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==47) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalModel2Blockly.g:846:4: (lv_cardinality_4_0= ruleCardinality )
                    {
                    // InternalModel2Blockly.g:846:4: (lv_cardinality_4_0= ruleCardinality )
                    // InternalModel2Blockly.g:847:5: lv_cardinality_4_0= ruleCardinality
                    {

                    					newCompositeNode(grammarAccess.getAttributeAccess().getCardinalityCardinalityParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_37);
                    lv_cardinality_4_0=ruleCardinality();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getAttributeRule());
                    					}
                    					set(
                    						current,
                    						"cardinality",
                    						lv_cardinality_4_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.Cardinality");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:864:3: (otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) ) )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==33) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalModel2Blockly.g:865:4: otherlv_5= 'default' ( (lv_defaultValue_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,33,FOLLOW_5); 

                    				newLeafNode(otherlv_5, grammarAccess.getAttributeAccess().getDefaultKeyword_5_0());
                    			
                    // InternalModel2Blockly.g:869:4: ( (lv_defaultValue_6_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:870:5: (lv_defaultValue_6_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:870:5: (lv_defaultValue_6_0= RULE_STRING )
                    // InternalModel2Blockly.g:871:6: lv_defaultValue_6_0= RULE_STRING
                    {
                    lv_defaultValue_6_0=(Token)match(input,RULE_STRING,FOLLOW_38); 

                    						newLeafNode(lv_defaultValue_6_0, grammarAccess.getAttributeAccess().getDefaultValueSTRINGTerminalRuleCall_5_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"defaultValue",
                    							lv_defaultValue_6_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:888:3: (otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) ) )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==34) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // InternalModel2Blockly.g:889:4: otherlv_7= 'min' ( (lv_min_8_0= RULE_STRING ) )
                    {
                    otherlv_7=(Token)match(input,34,FOLLOW_5); 

                    				newLeafNode(otherlv_7, grammarAccess.getAttributeAccess().getMinKeyword_6_0());
                    			
                    // InternalModel2Blockly.g:893:4: ( (lv_min_8_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:894:5: (lv_min_8_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:894:5: (lv_min_8_0= RULE_STRING )
                    // InternalModel2Blockly.g:895:6: lv_min_8_0= RULE_STRING
                    {
                    lv_min_8_0=(Token)match(input,RULE_STRING,FOLLOW_39); 

                    						newLeafNode(lv_min_8_0, grammarAccess.getAttributeAccess().getMinSTRINGTerminalRuleCall_6_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"min",
                    							lv_min_8_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:912:3: (otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) ) )?
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==35) ) {
                alt31=1;
            }
            switch (alt31) {
                case 1 :
                    // InternalModel2Blockly.g:913:4: otherlv_9= 'max' ( (lv_max_10_0= RULE_STRING ) )
                    {
                    otherlv_9=(Token)match(input,35,FOLLOW_5); 

                    				newLeafNode(otherlv_9, grammarAccess.getAttributeAccess().getMaxKeyword_7_0());
                    			
                    // InternalModel2Blockly.g:917:4: ( (lv_max_10_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:918:5: (lv_max_10_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:918:5: (lv_max_10_0= RULE_STRING )
                    // InternalModel2Blockly.g:919:6: lv_max_10_0= RULE_STRING
                    {
                    lv_max_10_0=(Token)match(input,RULE_STRING,FOLLOW_40); 

                    						newLeafNode(lv_max_10_0, grammarAccess.getAttributeAccess().getMaxSTRINGTerminalRuleCall_7_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"max",
                    							lv_max_10_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:936:3: (otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) ) )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==36) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalModel2Blockly.g:937:4: otherlv_11= 'src' ( (lv_imageUrl_12_0= RULE_STRING ) )
                    {
                    otherlv_11=(Token)match(input,36,FOLLOW_5); 

                    				newLeafNode(otherlv_11, grammarAccess.getAttributeAccess().getSrcKeyword_8_0());
                    			
                    // InternalModel2Blockly.g:941:4: ( (lv_imageUrl_12_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:942:5: (lv_imageUrl_12_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:942:5: (lv_imageUrl_12_0= RULE_STRING )
                    // InternalModel2Blockly.g:943:6: lv_imageUrl_12_0= RULE_STRING
                    {
                    lv_imageUrl_12_0=(Token)match(input,RULE_STRING,FOLLOW_41); 

                    						newLeafNode(lv_imageUrl_12_0, grammarAccess.getAttributeAccess().getImageUrlSTRINGTerminalRuleCall_8_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"imageUrl",
                    							lv_imageUrl_12_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:960:3: (otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) ) )?
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==37) ) {
                alt33=1;
            }
            switch (alt33) {
                case 1 :
                    // InternalModel2Blockly.g:961:4: otherlv_13= 'width' ( (lv_imageWidth_14_0= RULE_INT ) )
                    {
                    otherlv_13=(Token)match(input,37,FOLLOW_42); 

                    				newLeafNode(otherlv_13, grammarAccess.getAttributeAccess().getWidthKeyword_9_0());
                    			
                    // InternalModel2Blockly.g:965:4: ( (lv_imageWidth_14_0= RULE_INT ) )
                    // InternalModel2Blockly.g:966:5: (lv_imageWidth_14_0= RULE_INT )
                    {
                    // InternalModel2Blockly.g:966:5: (lv_imageWidth_14_0= RULE_INT )
                    // InternalModel2Blockly.g:967:6: lv_imageWidth_14_0= RULE_INT
                    {
                    lv_imageWidth_14_0=(Token)match(input,RULE_INT,FOLLOW_43); 

                    						newLeafNode(lv_imageWidth_14_0, grammarAccess.getAttributeAccess().getImageWidthINTTerminalRuleCall_9_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"imageWidth",
                    							lv_imageWidth_14_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:984:3: (otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) ) )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==38) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalModel2Blockly.g:985:4: otherlv_15= 'height' ( (lv_imageHeight_16_0= RULE_INT ) )
                    {
                    otherlv_15=(Token)match(input,38,FOLLOW_42); 

                    				newLeafNode(otherlv_15, grammarAccess.getAttributeAccess().getHeightKeyword_10_0());
                    			
                    // InternalModel2Blockly.g:989:4: ( (lv_imageHeight_16_0= RULE_INT ) )
                    // InternalModel2Blockly.g:990:5: (lv_imageHeight_16_0= RULE_INT )
                    {
                    // InternalModel2Blockly.g:990:5: (lv_imageHeight_16_0= RULE_INT )
                    // InternalModel2Blockly.g:991:6: lv_imageHeight_16_0= RULE_INT
                    {
                    lv_imageHeight_16_0=(Token)match(input,RULE_INT,FOLLOW_44); 

                    						newLeafNode(lv_imageHeight_16_0, grammarAccess.getAttributeAccess().getImageHeightINTTerminalRuleCall_10_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"imageHeight",
                    							lv_imageHeight_16_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1008:3: (otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) ) )?
            int alt35=2;
            int LA35_0 = input.LA(1);

            if ( (LA35_0==39) ) {
                alt35=1;
            }
            switch (alt35) {
                case 1 :
                    // InternalModel2Blockly.g:1009:4: otherlv_17= 'alt' ( (lv_imageAlt_18_0= RULE_STRING ) )
                    {
                    otherlv_17=(Token)match(input,39,FOLLOW_5); 

                    				newLeafNode(otherlv_17, grammarAccess.getAttributeAccess().getAltKeyword_11_0());
                    			
                    // InternalModel2Blockly.g:1013:4: ( (lv_imageAlt_18_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:1014:5: (lv_imageAlt_18_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:1014:5: (lv_imageAlt_18_0= RULE_STRING )
                    // InternalModel2Blockly.g:1015:6: lv_imageAlt_18_0= RULE_STRING
                    {
                    lv_imageAlt_18_0=(Token)match(input,RULE_STRING,FOLLOW_45); 

                    						newLeafNode(lv_imageAlt_18_0, grammarAccess.getAttributeAccess().getImageAltSTRINGTerminalRuleCall_11_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAttributeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"imageAlt",
                    							lv_imageAlt_18_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1032:3: ( (lv_required_19_0= 'required' ) )?
            int alt36=2;
            int LA36_0 = input.LA(1);

            if ( (LA36_0==40) ) {
                alt36=1;
            }
            switch (alt36) {
                case 1 :
                    // InternalModel2Blockly.g:1033:4: (lv_required_19_0= 'required' )
                    {
                    // InternalModel2Blockly.g:1033:4: (lv_required_19_0= 'required' )
                    // InternalModel2Blockly.g:1034:5: lv_required_19_0= 'required'
                    {
                    lv_required_19_0=(Token)match(input,40,FOLLOW_46); 

                    					newLeafNode(lv_required_19_0, grammarAccess.getAttributeAccess().getRequiredRequiredKeyword_12_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "required", lv_required_19_0 != null, "required");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1046:3: ( (lv_id_20_0= 'modelId' ) )?
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==41) ) {
                alt37=1;
            }
            switch (alt37) {
                case 1 :
                    // InternalModel2Blockly.g:1047:4: (lv_id_20_0= 'modelId' )
                    {
                    // InternalModel2Blockly.g:1047:4: (lv_id_20_0= 'modelId' )
                    // InternalModel2Blockly.g:1048:5: lv_id_20_0= 'modelId'
                    {
                    lv_id_20_0=(Token)match(input,41,FOLLOW_47); 

                    					newLeafNode(lv_id_20_0, grammarAccess.getAttributeAccess().getIdModelIdKeyword_13_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "id", lv_id_20_0 != null, "modelId");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1060:3: ( (lv_unique_21_0= 'unique' ) )?
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==42) ) {
                alt38=1;
            }
            switch (alt38) {
                case 1 :
                    // InternalModel2Blockly.g:1061:4: (lv_unique_21_0= 'unique' )
                    {
                    // InternalModel2Blockly.g:1061:4: (lv_unique_21_0= 'unique' )
                    // InternalModel2Blockly.g:1062:5: lv_unique_21_0= 'unique'
                    {
                    lv_unique_21_0=(Token)match(input,42,FOLLOW_48); 

                    					newLeafNode(lv_unique_21_0, grammarAccess.getAttributeAccess().getUniqueUniqueKeyword_14_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "unique", lv_unique_21_0 != null, "unique");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1074:3: ( (lv_nonUnique_22_0= 'nonUnique' ) )?
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==43) ) {
                alt39=1;
            }
            switch (alt39) {
                case 1 :
                    // InternalModel2Blockly.g:1075:4: (lv_nonUnique_22_0= 'nonUnique' )
                    {
                    // InternalModel2Blockly.g:1075:4: (lv_nonUnique_22_0= 'nonUnique' )
                    // InternalModel2Blockly.g:1076:5: lv_nonUnique_22_0= 'nonUnique'
                    {
                    lv_nonUnique_22_0=(Token)match(input,43,FOLLOW_49); 

                    					newLeafNode(lv_nonUnique_22_0, grammarAccess.getAttributeAccess().getNonUniqueNonUniqueKeyword_15_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "nonUnique", lv_nonUnique_22_0 != null, "nonUnique");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1088:3: ( (lv_ordered_23_0= 'ordered' ) )?
            int alt40=2;
            int LA40_0 = input.LA(1);

            if ( (LA40_0==44) ) {
                alt40=1;
            }
            switch (alt40) {
                case 1 :
                    // InternalModel2Blockly.g:1089:4: (lv_ordered_23_0= 'ordered' )
                    {
                    // InternalModel2Blockly.g:1089:4: (lv_ordered_23_0= 'ordered' )
                    // InternalModel2Blockly.g:1090:5: lv_ordered_23_0= 'ordered'
                    {
                    lv_ordered_23_0=(Token)match(input,44,FOLLOW_50); 

                    					newLeafNode(lv_ordered_23_0, grammarAccess.getAttributeAccess().getOrderedOrderedKeyword_16_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "ordered", lv_ordered_23_0 != null, "ordered");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1102:3: ( (lv_unordered_24_0= 'unordered' ) )?
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==45) ) {
                alt41=1;
            }
            switch (alt41) {
                case 1 :
                    // InternalModel2Blockly.g:1103:4: (lv_unordered_24_0= 'unordered' )
                    {
                    // InternalModel2Blockly.g:1103:4: (lv_unordered_24_0= 'unordered' )
                    // InternalModel2Blockly.g:1104:5: lv_unordered_24_0= 'unordered'
                    {
                    lv_unordered_24_0=(Token)match(input,45,FOLLOW_51); 

                    					newLeafNode(lv_unordered_24_0, grammarAccess.getAttributeAccess().getUnorderedUnorderedKeyword_17_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getAttributeRule());
                    					}
                    					setWithLastConsumed(current, "unordered", lv_unordered_24_0 != null, "unordered");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1116:3: ( (lv_ui_25_0= ruleUiOptions ) )?
            int alt42=2;
            int LA42_0 = input.LA(1);

            if ( ((LA42_0>=54 && LA42_0<=63)) ) {
                alt42=1;
            }
            switch (alt42) {
                case 1 :
                    // InternalModel2Blockly.g:1117:4: (lv_ui_25_0= ruleUiOptions )
                    {
                    // InternalModel2Blockly.g:1117:4: (lv_ui_25_0= ruleUiOptions )
                    // InternalModel2Blockly.g:1118:5: lv_ui_25_0= ruleUiOptions
                    {

                    					newCompositeNode(grammarAccess.getAttributeAccess().getUiUiOptionsParserRuleCall_18_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_ui_25_0=ruleUiOptions();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getAttributeRule());
                    					}
                    					set(
                    						current,
                    						"ui",
                    						lv_ui_25_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.UiOptions");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAttribute"


    // $ANTLR start "entryRuleContainment"
    // InternalModel2Blockly.g:1139:1: entryRuleContainment returns [EObject current=null] : iv_ruleContainment= ruleContainment EOF ;
    public final EObject entryRuleContainment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleContainment = null;


        try {
            // InternalModel2Blockly.g:1139:52: (iv_ruleContainment= ruleContainment EOF )
            // InternalModel2Blockly.g:1140:2: iv_ruleContainment= ruleContainment EOF
            {
             newCompositeNode(grammarAccess.getContainmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleContainment=ruleContainment();

            state._fsp--;

             current =iv_ruleContainment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleContainment"


    // $ANTLR start "ruleContainment"
    // InternalModel2Blockly.g:1146:1: ruleContainment returns [EObject current=null] : (otherlv_0= 'contains' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )? ( (lv_ui_8_0= ruleUiOptions ) )? ) ;
    public final EObject ruleContainment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token lv_lower_4_0=null;
        Token otherlv_5=null;
        Token lv_upper_6_0=null;
        Token otherlv_7=null;
        EObject lv_ui_8_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1152:2: ( (otherlv_0= 'contains' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )? ( (lv_ui_8_0= ruleUiOptions ) )? ) )
            // InternalModel2Blockly.g:1153:2: (otherlv_0= 'contains' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )? ( (lv_ui_8_0= ruleUiOptions ) )? )
            {
            // InternalModel2Blockly.g:1153:2: (otherlv_0= 'contains' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )? ( (lv_ui_8_0= ruleUiOptions ) )? )
            // InternalModel2Blockly.g:1154:3: otherlv_0= 'contains' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )? ( (lv_ui_8_0= ruleUiOptions ) )?
            {
            otherlv_0=(Token)match(input,46,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getContainmentAccess().getContainsKeyword_0());
            		
            // InternalModel2Blockly.g:1158:3: ( (otherlv_1= RULE_ID ) )
            // InternalModel2Blockly.g:1159:4: (otherlv_1= RULE_ID )
            {
            // InternalModel2Blockly.g:1159:4: (otherlv_1= RULE_ID )
            // InternalModel2Blockly.g:1160:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getContainmentRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_3); 

            					newLeafNode(otherlv_1, grammarAccess.getContainmentAccess().getTypeClassDefCrossReference_1_0());
            				

            }


            }

            // InternalModel2Blockly.g:1171:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalModel2Blockly.g:1172:4: (lv_name_2_0= RULE_ID )
            {
            // InternalModel2Blockly.g:1172:4: (lv_name_2_0= RULE_ID )
            // InternalModel2Blockly.g:1173:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_52); 

            					newLeafNode(lv_name_2_0, grammarAccess.getContainmentAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getContainmentRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:1189:3: (otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']' )?
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==47) ) {
                alt43=1;
            }
            switch (alt43) {
                case 1 :
                    // InternalModel2Blockly.g:1190:4: otherlv_3= '[' ( (lv_lower_4_0= RULE_INT ) ) otherlv_5= '..' ( (lv_upper_6_0= RULE_INT ) ) otherlv_7= ']'
                    {
                    otherlv_3=(Token)match(input,47,FOLLOW_42); 

                    				newLeafNode(otherlv_3, grammarAccess.getContainmentAccess().getLeftSquareBracketKeyword_3_0());
                    			
                    // InternalModel2Blockly.g:1194:4: ( (lv_lower_4_0= RULE_INT ) )
                    // InternalModel2Blockly.g:1195:5: (lv_lower_4_0= RULE_INT )
                    {
                    // InternalModel2Blockly.g:1195:5: (lv_lower_4_0= RULE_INT )
                    // InternalModel2Blockly.g:1196:6: lv_lower_4_0= RULE_INT
                    {
                    lv_lower_4_0=(Token)match(input,RULE_INT,FOLLOW_53); 

                    						newLeafNode(lv_lower_4_0, grammarAccess.getContainmentAccess().getLowerINTTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getContainmentRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"lower",
                    							lv_lower_4_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_5=(Token)match(input,48,FOLLOW_42); 

                    				newLeafNode(otherlv_5, grammarAccess.getContainmentAccess().getFullStopFullStopKeyword_3_2());
                    			
                    // InternalModel2Blockly.g:1216:4: ( (lv_upper_6_0= RULE_INT ) )
                    // InternalModel2Blockly.g:1217:5: (lv_upper_6_0= RULE_INT )
                    {
                    // InternalModel2Blockly.g:1217:5: (lv_upper_6_0= RULE_INT )
                    // InternalModel2Blockly.g:1218:6: lv_upper_6_0= RULE_INT
                    {
                    lv_upper_6_0=(Token)match(input,RULE_INT,FOLLOW_54); 

                    						newLeafNode(lv_upper_6_0, grammarAccess.getContainmentAccess().getUpperINTTerminalRuleCall_3_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getContainmentRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"upper",
                    							lv_upper_6_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_7=(Token)match(input,49,FOLLOW_51); 

                    				newLeafNode(otherlv_7, grammarAccess.getContainmentAccess().getRightSquareBracketKeyword_3_4());
                    			

                    }
                    break;

            }

            // InternalModel2Blockly.g:1239:3: ( (lv_ui_8_0= ruleUiOptions ) )?
            int alt44=2;
            int LA44_0 = input.LA(1);

            if ( ((LA44_0>=54 && LA44_0<=63)) ) {
                alt44=1;
            }
            switch (alt44) {
                case 1 :
                    // InternalModel2Blockly.g:1240:4: (lv_ui_8_0= ruleUiOptions )
                    {
                    // InternalModel2Blockly.g:1240:4: (lv_ui_8_0= ruleUiOptions )
                    // InternalModel2Blockly.g:1241:5: lv_ui_8_0= ruleUiOptions
                    {

                    					newCompositeNode(grammarAccess.getContainmentAccess().getUiUiOptionsParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_ui_8_0=ruleUiOptions();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getContainmentRule());
                    					}
                    					set(
                    						current,
                    						"ui",
                    						lv_ui_8_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.UiOptions");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleContainment"


    // $ANTLR start "entryRuleReference"
    // InternalModel2Blockly.g:1262:1: entryRuleReference returns [EObject current=null] : iv_ruleReference= ruleReference EOF ;
    public final EObject entryRuleReference() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReference = null;


        try {
            // InternalModel2Blockly.g:1262:50: (iv_ruleReference= ruleReference EOF )
            // InternalModel2Blockly.g:1263:2: iv_ruleReference= ruleReference EOF
            {
             newCompositeNode(grammarAccess.getReferenceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleReference=ruleReference();

            state._fsp--;

             current =iv_ruleReference; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleReference"


    // $ANTLR start "ruleReference"
    // InternalModel2Blockly.g:1269:1: ruleReference returns [EObject current=null] : (otherlv_0= 'reference' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) ( (lv_cardinality_3_0= ruleCardinality ) )? (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )? ( (lv_required_6_0= 'required' ) )? ( (lv_unique_7_0= 'unique' ) )? ( (lv_nonUnique_8_0= 'nonUnique' ) )? ( (lv_ordered_9_0= 'ordered' ) )? ( (lv_unordered_10_0= 'unordered' ) )? ( (lv_ui_11_0= ruleUiOptions ) )? ) ;
    public final EObject ruleReference() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_4=null;
        Token lv_oppositeName_5_0=null;
        Token lv_required_6_0=null;
        Token lv_unique_7_0=null;
        Token lv_nonUnique_8_0=null;
        Token lv_ordered_9_0=null;
        Token lv_unordered_10_0=null;
        EObject lv_cardinality_3_0 = null;

        EObject lv_ui_11_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1275:2: ( (otherlv_0= 'reference' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) ( (lv_cardinality_3_0= ruleCardinality ) )? (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )? ( (lv_required_6_0= 'required' ) )? ( (lv_unique_7_0= 'unique' ) )? ( (lv_nonUnique_8_0= 'nonUnique' ) )? ( (lv_ordered_9_0= 'ordered' ) )? ( (lv_unordered_10_0= 'unordered' ) )? ( (lv_ui_11_0= ruleUiOptions ) )? ) )
            // InternalModel2Blockly.g:1276:2: (otherlv_0= 'reference' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) ( (lv_cardinality_3_0= ruleCardinality ) )? (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )? ( (lv_required_6_0= 'required' ) )? ( (lv_unique_7_0= 'unique' ) )? ( (lv_nonUnique_8_0= 'nonUnique' ) )? ( (lv_ordered_9_0= 'ordered' ) )? ( (lv_unordered_10_0= 'unordered' ) )? ( (lv_ui_11_0= ruleUiOptions ) )? )
            {
            // InternalModel2Blockly.g:1276:2: (otherlv_0= 'reference' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) ( (lv_cardinality_3_0= ruleCardinality ) )? (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )? ( (lv_required_6_0= 'required' ) )? ( (lv_unique_7_0= 'unique' ) )? ( (lv_nonUnique_8_0= 'nonUnique' ) )? ( (lv_ordered_9_0= 'ordered' ) )? ( (lv_unordered_10_0= 'unordered' ) )? ( (lv_ui_11_0= ruleUiOptions ) )? )
            // InternalModel2Blockly.g:1277:3: otherlv_0= 'reference' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) ( (lv_cardinality_3_0= ruleCardinality ) )? (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )? ( (lv_required_6_0= 'required' ) )? ( (lv_unique_7_0= 'unique' ) )? ( (lv_nonUnique_8_0= 'nonUnique' ) )? ( (lv_ordered_9_0= 'ordered' ) )? ( (lv_unordered_10_0= 'unordered' ) )? ( (lv_ui_11_0= ruleUiOptions ) )?
            {
            otherlv_0=(Token)match(input,50,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getReferenceAccess().getReferenceKeyword_0());
            		
            // InternalModel2Blockly.g:1281:3: ( (otherlv_1= RULE_ID ) )
            // InternalModel2Blockly.g:1282:4: (otherlv_1= RULE_ID )
            {
            // InternalModel2Blockly.g:1282:4: (otherlv_1= RULE_ID )
            // InternalModel2Blockly.g:1283:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getReferenceRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_3); 

            					newLeafNode(otherlv_1, grammarAccess.getReferenceAccess().getTypeClassDefCrossReference_1_0());
            				

            }


            }

            // InternalModel2Blockly.g:1294:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalModel2Blockly.g:1295:4: (lv_name_2_0= RULE_ID )
            {
            // InternalModel2Blockly.g:1295:4: (lv_name_2_0= RULE_ID )
            // InternalModel2Blockly.g:1296:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_55); 

            					newLeafNode(lv_name_2_0, grammarAccess.getReferenceAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getReferenceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:1312:3: ( (lv_cardinality_3_0= ruleCardinality ) )?
            int alt45=2;
            int LA45_0 = input.LA(1);

            if ( (LA45_0==47) ) {
                alt45=1;
            }
            switch (alt45) {
                case 1 :
                    // InternalModel2Blockly.g:1313:4: (lv_cardinality_3_0= ruleCardinality )
                    {
                    // InternalModel2Blockly.g:1313:4: (lv_cardinality_3_0= ruleCardinality )
                    // InternalModel2Blockly.g:1314:5: lv_cardinality_3_0= ruleCardinality
                    {

                    					newCompositeNode(grammarAccess.getReferenceAccess().getCardinalityCardinalityParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_56);
                    lv_cardinality_3_0=ruleCardinality();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getReferenceRule());
                    					}
                    					set(
                    						current,
                    						"cardinality",
                    						lv_cardinality_3_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.Cardinality");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1331:3: (otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) ) )?
            int alt46=2;
            int LA46_0 = input.LA(1);

            if ( (LA46_0==51) ) {
                alt46=1;
            }
            switch (alt46) {
                case 1 :
                    // InternalModel2Blockly.g:1332:4: otherlv_4= 'opposite' ( (lv_oppositeName_5_0= RULE_ID ) )
                    {
                    otherlv_4=(Token)match(input,51,FOLLOW_3); 

                    				newLeafNode(otherlv_4, grammarAccess.getReferenceAccess().getOppositeKeyword_4_0());
                    			
                    // InternalModel2Blockly.g:1336:4: ( (lv_oppositeName_5_0= RULE_ID ) )
                    // InternalModel2Blockly.g:1337:5: (lv_oppositeName_5_0= RULE_ID )
                    {
                    // InternalModel2Blockly.g:1337:5: (lv_oppositeName_5_0= RULE_ID )
                    // InternalModel2Blockly.g:1338:6: lv_oppositeName_5_0= RULE_ID
                    {
                    lv_oppositeName_5_0=(Token)match(input,RULE_ID,FOLLOW_57); 

                    						newLeafNode(lv_oppositeName_5_0, grammarAccess.getReferenceAccess().getOppositeNameIDTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getReferenceRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"oppositeName",
                    							lv_oppositeName_5_0,
                    							"org.eclipse.xtext.common.Terminals.ID");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1355:3: ( (lv_required_6_0= 'required' ) )?
            int alt47=2;
            int LA47_0 = input.LA(1);

            if ( (LA47_0==40) ) {
                alt47=1;
            }
            switch (alt47) {
                case 1 :
                    // InternalModel2Blockly.g:1356:4: (lv_required_6_0= 'required' )
                    {
                    // InternalModel2Blockly.g:1356:4: (lv_required_6_0= 'required' )
                    // InternalModel2Blockly.g:1357:5: lv_required_6_0= 'required'
                    {
                    lv_required_6_0=(Token)match(input,40,FOLLOW_47); 

                    					newLeafNode(lv_required_6_0, grammarAccess.getReferenceAccess().getRequiredRequiredKeyword_5_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getReferenceRule());
                    					}
                    					setWithLastConsumed(current, "required", lv_required_6_0 != null, "required");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1369:3: ( (lv_unique_7_0= 'unique' ) )?
            int alt48=2;
            int LA48_0 = input.LA(1);

            if ( (LA48_0==42) ) {
                alt48=1;
            }
            switch (alt48) {
                case 1 :
                    // InternalModel2Blockly.g:1370:4: (lv_unique_7_0= 'unique' )
                    {
                    // InternalModel2Blockly.g:1370:4: (lv_unique_7_0= 'unique' )
                    // InternalModel2Blockly.g:1371:5: lv_unique_7_0= 'unique'
                    {
                    lv_unique_7_0=(Token)match(input,42,FOLLOW_48); 

                    					newLeafNode(lv_unique_7_0, grammarAccess.getReferenceAccess().getUniqueUniqueKeyword_6_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getReferenceRule());
                    					}
                    					setWithLastConsumed(current, "unique", lv_unique_7_0 != null, "unique");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1383:3: ( (lv_nonUnique_8_0= 'nonUnique' ) )?
            int alt49=2;
            int LA49_0 = input.LA(1);

            if ( (LA49_0==43) ) {
                alt49=1;
            }
            switch (alt49) {
                case 1 :
                    // InternalModel2Blockly.g:1384:4: (lv_nonUnique_8_0= 'nonUnique' )
                    {
                    // InternalModel2Blockly.g:1384:4: (lv_nonUnique_8_0= 'nonUnique' )
                    // InternalModel2Blockly.g:1385:5: lv_nonUnique_8_0= 'nonUnique'
                    {
                    lv_nonUnique_8_0=(Token)match(input,43,FOLLOW_49); 

                    					newLeafNode(lv_nonUnique_8_0, grammarAccess.getReferenceAccess().getNonUniqueNonUniqueKeyword_7_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getReferenceRule());
                    					}
                    					setWithLastConsumed(current, "nonUnique", lv_nonUnique_8_0 != null, "nonUnique");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1397:3: ( (lv_ordered_9_0= 'ordered' ) )?
            int alt50=2;
            int LA50_0 = input.LA(1);

            if ( (LA50_0==44) ) {
                alt50=1;
            }
            switch (alt50) {
                case 1 :
                    // InternalModel2Blockly.g:1398:4: (lv_ordered_9_0= 'ordered' )
                    {
                    // InternalModel2Blockly.g:1398:4: (lv_ordered_9_0= 'ordered' )
                    // InternalModel2Blockly.g:1399:5: lv_ordered_9_0= 'ordered'
                    {
                    lv_ordered_9_0=(Token)match(input,44,FOLLOW_50); 

                    					newLeafNode(lv_ordered_9_0, grammarAccess.getReferenceAccess().getOrderedOrderedKeyword_8_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getReferenceRule());
                    					}
                    					setWithLastConsumed(current, "ordered", lv_ordered_9_0 != null, "ordered");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1411:3: ( (lv_unordered_10_0= 'unordered' ) )?
            int alt51=2;
            int LA51_0 = input.LA(1);

            if ( (LA51_0==45) ) {
                alt51=1;
            }
            switch (alt51) {
                case 1 :
                    // InternalModel2Blockly.g:1412:4: (lv_unordered_10_0= 'unordered' )
                    {
                    // InternalModel2Blockly.g:1412:4: (lv_unordered_10_0= 'unordered' )
                    // InternalModel2Blockly.g:1413:5: lv_unordered_10_0= 'unordered'
                    {
                    lv_unordered_10_0=(Token)match(input,45,FOLLOW_51); 

                    					newLeafNode(lv_unordered_10_0, grammarAccess.getReferenceAccess().getUnorderedUnorderedKeyword_9_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getReferenceRule());
                    					}
                    					setWithLastConsumed(current, "unordered", lv_unordered_10_0 != null, "unordered");
                    				

                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1425:3: ( (lv_ui_11_0= ruleUiOptions ) )?
            int alt52=2;
            int LA52_0 = input.LA(1);

            if ( ((LA52_0>=54 && LA52_0<=63)) ) {
                alt52=1;
            }
            switch (alt52) {
                case 1 :
                    // InternalModel2Blockly.g:1426:4: (lv_ui_11_0= ruleUiOptions )
                    {
                    // InternalModel2Blockly.g:1426:4: (lv_ui_11_0= ruleUiOptions )
                    // InternalModel2Blockly.g:1427:5: lv_ui_11_0= ruleUiOptions
                    {

                    					newCompositeNode(grammarAccess.getReferenceAccess().getUiUiOptionsParserRuleCall_10_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_ui_11_0=ruleUiOptions();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getReferenceRule());
                    					}
                    					set(
                    						current,
                    						"ui",
                    						lv_ui_11_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.UiOptions");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReference"


    // $ANTLR start "entryRuleValueInput"
    // InternalModel2Blockly.g:1448:1: entryRuleValueInput returns [EObject current=null] : iv_ruleValueInput= ruleValueInput EOF ;
    public final EObject entryRuleValueInput() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleValueInput = null;


        try {
            // InternalModel2Blockly.g:1448:51: (iv_ruleValueInput= ruleValueInput EOF )
            // InternalModel2Blockly.g:1449:2: iv_ruleValueInput= ruleValueInput EOF
            {
             newCompositeNode(grammarAccess.getValueInputRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleValueInput=ruleValueInput();

            state._fsp--;

             current =iv_ruleValueInput; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleValueInput"


    // $ANTLR start "ruleValueInput"
    // InternalModel2Blockly.g:1455:1: ruleValueInput returns [EObject current=null] : (otherlv_0= 'value' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )? ( (lv_ui_5_0= ruleUiOptions ) )? ) ;
    public final EObject ruleValueInput() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_ui_5_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1461:2: ( (otherlv_0= 'value' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )? ( (lv_ui_5_0= ruleUiOptions ) )? ) )
            // InternalModel2Blockly.g:1462:2: (otherlv_0= 'value' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )? ( (lv_ui_5_0= ruleUiOptions ) )? )
            {
            // InternalModel2Blockly.g:1462:2: (otherlv_0= 'value' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )? ( (lv_ui_5_0= ruleUiOptions ) )? )
            // InternalModel2Blockly.g:1463:3: otherlv_0= 'value' ( (otherlv_1= RULE_ID ) ) ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )? ( (lv_ui_5_0= ruleUiOptions ) )?
            {
            otherlv_0=(Token)match(input,52,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getValueInputAccess().getValueKeyword_0());
            		
            // InternalModel2Blockly.g:1467:3: ( (otherlv_1= RULE_ID ) )
            // InternalModel2Blockly.g:1468:4: (otherlv_1= RULE_ID )
            {
            // InternalModel2Blockly.g:1468:4: (otherlv_1= RULE_ID )
            // InternalModel2Blockly.g:1469:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValueInputRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_3); 

            					newLeafNode(otherlv_1, grammarAccess.getValueInputAccess().getTypeClassDefCrossReference_1_0());
            				

            }


            }

            // InternalModel2Blockly.g:1480:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalModel2Blockly.g:1481:4: (lv_name_2_0= RULE_ID )
            {
            // InternalModel2Blockly.g:1481:4: (lv_name_2_0= RULE_ID )
            // InternalModel2Blockly.g:1482:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_58); 

            					newLeafNode(lv_name_2_0, grammarAccess.getValueInputAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValueInputRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:1498:3: (otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) ) )?
            int alt53=2;
            int LA53_0 = input.LA(1);

            if ( (LA53_0==53) ) {
                alt53=1;
            }
            switch (alt53) {
                case 1 :
                    // InternalModel2Blockly.g:1499:4: otherlv_3= 'shadow' ( (otherlv_4= RULE_ID ) )
                    {
                    otherlv_3=(Token)match(input,53,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getValueInputAccess().getShadowKeyword_3_0());
                    			
                    // InternalModel2Blockly.g:1503:4: ( (otherlv_4= RULE_ID ) )
                    // InternalModel2Blockly.g:1504:5: (otherlv_4= RULE_ID )
                    {
                    // InternalModel2Blockly.g:1504:5: (otherlv_4= RULE_ID )
                    // InternalModel2Blockly.g:1505:6: otherlv_4= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getValueInputRule());
                    						}
                    					
                    otherlv_4=(Token)match(input,RULE_ID,FOLLOW_51); 

                    						newLeafNode(otherlv_4, grammarAccess.getValueInputAccess().getShadowTypeClassDefCrossReference_3_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalModel2Blockly.g:1517:3: ( (lv_ui_5_0= ruleUiOptions ) )?
            int alt54=2;
            int LA54_0 = input.LA(1);

            if ( ((LA54_0>=54 && LA54_0<=63)) ) {
                alt54=1;
            }
            switch (alt54) {
                case 1 :
                    // InternalModel2Blockly.g:1518:4: (lv_ui_5_0= ruleUiOptions )
                    {
                    // InternalModel2Blockly.g:1518:4: (lv_ui_5_0= ruleUiOptions )
                    // InternalModel2Blockly.g:1519:5: lv_ui_5_0= ruleUiOptions
                    {

                    					newCompositeNode(grammarAccess.getValueInputAccess().getUiUiOptionsParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_ui_5_0=ruleUiOptions();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getValueInputRule());
                    					}
                    					set(
                    						current,
                    						"ui",
                    						lv_ui_5_0,
                    						"io.github.plortinus.model2blockly.Model2Blockly.UiOptions");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValueInput"


    // $ANTLR start "entryRuleCardinality"
    // InternalModel2Blockly.g:1540:1: entryRuleCardinality returns [EObject current=null] : iv_ruleCardinality= ruleCardinality EOF ;
    public final EObject entryRuleCardinality() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCardinality = null;


        try {
            // InternalModel2Blockly.g:1540:52: (iv_ruleCardinality= ruleCardinality EOF )
            // InternalModel2Blockly.g:1541:2: iv_ruleCardinality= ruleCardinality EOF
            {
             newCompositeNode(grammarAccess.getCardinalityRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCardinality=ruleCardinality();

            state._fsp--;

             current =iv_ruleCardinality; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCardinality"


    // $ANTLR start "ruleCardinality"
    // InternalModel2Blockly.g:1547:1: ruleCardinality returns [EObject current=null] : (otherlv_0= '[' ( (lv_lower_1_0= RULE_INT ) ) otherlv_2= '..' ( (lv_upper_3_0= RULE_INT ) ) otherlv_4= ']' ) ;
    public final EObject ruleCardinality() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_lower_1_0=null;
        Token otherlv_2=null;
        Token lv_upper_3_0=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:1553:2: ( (otherlv_0= '[' ( (lv_lower_1_0= RULE_INT ) ) otherlv_2= '..' ( (lv_upper_3_0= RULE_INT ) ) otherlv_4= ']' ) )
            // InternalModel2Blockly.g:1554:2: (otherlv_0= '[' ( (lv_lower_1_0= RULE_INT ) ) otherlv_2= '..' ( (lv_upper_3_0= RULE_INT ) ) otherlv_4= ']' )
            {
            // InternalModel2Blockly.g:1554:2: (otherlv_0= '[' ( (lv_lower_1_0= RULE_INT ) ) otherlv_2= '..' ( (lv_upper_3_0= RULE_INT ) ) otherlv_4= ']' )
            // InternalModel2Blockly.g:1555:3: otherlv_0= '[' ( (lv_lower_1_0= RULE_INT ) ) otherlv_2= '..' ( (lv_upper_3_0= RULE_INT ) ) otherlv_4= ']'
            {
            otherlv_0=(Token)match(input,47,FOLLOW_42); 

            			newLeafNode(otherlv_0, grammarAccess.getCardinalityAccess().getLeftSquareBracketKeyword_0());
            		
            // InternalModel2Blockly.g:1559:3: ( (lv_lower_1_0= RULE_INT ) )
            // InternalModel2Blockly.g:1560:4: (lv_lower_1_0= RULE_INT )
            {
            // InternalModel2Blockly.g:1560:4: (lv_lower_1_0= RULE_INT )
            // InternalModel2Blockly.g:1561:5: lv_lower_1_0= RULE_INT
            {
            lv_lower_1_0=(Token)match(input,RULE_INT,FOLLOW_53); 

            					newLeafNode(lv_lower_1_0, grammarAccess.getCardinalityAccess().getLowerINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCardinalityRule());
            					}
            					setWithLastConsumed(
            						current,
            						"lower",
            						lv_lower_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_2=(Token)match(input,48,FOLLOW_42); 

            			newLeafNode(otherlv_2, grammarAccess.getCardinalityAccess().getFullStopFullStopKeyword_2());
            		
            // InternalModel2Blockly.g:1581:3: ( (lv_upper_3_0= RULE_INT ) )
            // InternalModel2Blockly.g:1582:4: (lv_upper_3_0= RULE_INT )
            {
            // InternalModel2Blockly.g:1582:4: (lv_upper_3_0= RULE_INT )
            // InternalModel2Blockly.g:1583:5: lv_upper_3_0= RULE_INT
            {
            lv_upper_3_0=(Token)match(input,RULE_INT,FOLLOW_54); 

            					newLeafNode(lv_upper_3_0, grammarAccess.getCardinalityAccess().getUpperINTTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCardinalityRule());
            					}
            					setWithLastConsumed(
            						current,
            						"upper",
            						lv_upper_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_4=(Token)match(input,49,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCardinalityAccess().getRightSquareBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCardinality"


    // $ANTLR start "entryRuleUiOptions"
    // InternalModel2Blockly.g:1607:1: entryRuleUiOptions returns [EObject current=null] : iv_ruleUiOptions= ruleUiOptions EOF ;
    public final EObject entryRuleUiOptions() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUiOptions = null;


        try {
            // InternalModel2Blockly.g:1607:50: (iv_ruleUiOptions= ruleUiOptions EOF )
            // InternalModel2Blockly.g:1608:2: iv_ruleUiOptions= ruleUiOptions EOF
            {
             newCompositeNode(grammarAccess.getUiOptionsRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUiOptions=ruleUiOptions();

            state._fsp--;

             current =iv_ruleUiOptions; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUiOptions"


    // $ANTLR start "ruleUiOptions"
    // InternalModel2Blockly.g:1614:1: ruleUiOptions returns [EObject current=null] : ( (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) ) | (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) ) | (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) ) | (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) ) | (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) ) | (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) ) | ( (lv_uiReadonly_12_0= 'readonly' ) ) | ( (lv_uiHidden_13_0= 'hidden' ) ) | (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) ) | (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) ) )+ ;
    public final EObject ruleUiOptions() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token lv_uiLabel_3_0=null;
        Token otherlv_4=null;
        Token lv_help_5_0=null;
        Token otherlv_6=null;
        Token lv_placeholder_7_0=null;
        Token otherlv_8=null;
        Token lv_group_9_0=null;
        Token otherlv_10=null;
        Token lv_order_11_0=null;
        Token lv_uiReadonly_12_0=null;
        Token lv_uiHidden_13_0=null;
        Token otherlv_14=null;
        Token otherlv_16=null;
        Token lv_referenceLabelField_17_0=null;
        Enumerator lv_widget_1_0 = null;

        Enumerator lv_variant_15_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1620:2: ( ( (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) ) | (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) ) | (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) ) | (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) ) | (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) ) | (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) ) | ( (lv_uiReadonly_12_0= 'readonly' ) ) | ( (lv_uiHidden_13_0= 'hidden' ) ) | (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) ) | (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) ) )+ )
            // InternalModel2Blockly.g:1621:2: ( (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) ) | (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) ) | (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) ) | (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) ) | (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) ) | (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) ) | ( (lv_uiReadonly_12_0= 'readonly' ) ) | ( (lv_uiHidden_13_0= 'hidden' ) ) | (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) ) | (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) ) )+
            {
            // InternalModel2Blockly.g:1621:2: ( (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) ) | (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) ) | (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) ) | (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) ) | (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) ) | (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) ) | ( (lv_uiReadonly_12_0= 'readonly' ) ) | ( (lv_uiHidden_13_0= 'hidden' ) ) | (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) ) | (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) ) )+
            int cnt55=0;
            loop55:
            do {
                int alt55=11;
                switch ( input.LA(1) ) {
                case 54:
                    {
                    alt55=1;
                    }
                    break;
                case 55:
                    {
                    alt55=2;
                    }
                    break;
                case 56:
                    {
                    alt55=3;
                    }
                    break;
                case 57:
                    {
                    alt55=4;
                    }
                    break;
                case 58:
                    {
                    alt55=5;
                    }
                    break;
                case 59:
                    {
                    alt55=6;
                    }
                    break;
                case 60:
                    {
                    alt55=7;
                    }
                    break;
                case 61:
                    {
                    alt55=8;
                    }
                    break;
                case 62:
                    {
                    alt55=9;
                    }
                    break;
                case 63:
                    {
                    alt55=10;
                    }
                    break;

                }

                switch (alt55) {
            	case 1 :
            	    // InternalModel2Blockly.g:1622:3: (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) )
            	    {
            	    // InternalModel2Blockly.g:1622:3: (otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) ) )
            	    // InternalModel2Blockly.g:1623:4: otherlv_0= 'widget' ( (lv_widget_1_0= ruleUiWidget ) )
            	    {
            	    otherlv_0=(Token)match(input,54,FOLLOW_59); 

            	    				newLeafNode(otherlv_0, grammarAccess.getUiOptionsAccess().getWidgetKeyword_0_0());
            	    			
            	    // InternalModel2Blockly.g:1627:4: ( (lv_widget_1_0= ruleUiWidget ) )
            	    // InternalModel2Blockly.g:1628:5: (lv_widget_1_0= ruleUiWidget )
            	    {
            	    // InternalModel2Blockly.g:1628:5: (lv_widget_1_0= ruleUiWidget )
            	    // InternalModel2Blockly.g:1629:6: lv_widget_1_0= ruleUiWidget
            	    {

            	    						newCompositeNode(grammarAccess.getUiOptionsAccess().getWidgetUiWidgetEnumRuleCall_0_1_0());
            	    					
            	    pushFollow(FOLLOW_51);
            	    lv_widget_1_0=ruleUiWidget();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getUiOptionsRule());
            	    						}
            	    						set(
            	    							current,
            	    							"widget",
            	    							lv_widget_1_0,
            	    							"io.github.plortinus.model2blockly.Model2Blockly.UiWidget");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalModel2Blockly.g:1648:3: (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) )
            	    {
            	    // InternalModel2Blockly.g:1648:3: (otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) ) )
            	    // InternalModel2Blockly.g:1649:4: otherlv_2= 'uiLabel' ( (lv_uiLabel_3_0= RULE_STRING ) )
            	    {
            	    otherlv_2=(Token)match(input,55,FOLLOW_5); 

            	    				newLeafNode(otherlv_2, grammarAccess.getUiOptionsAccess().getUiLabelKeyword_1_0());
            	    			
            	    // InternalModel2Blockly.g:1653:4: ( (lv_uiLabel_3_0= RULE_STRING ) )
            	    // InternalModel2Blockly.g:1654:5: (lv_uiLabel_3_0= RULE_STRING )
            	    {
            	    // InternalModel2Blockly.g:1654:5: (lv_uiLabel_3_0= RULE_STRING )
            	    // InternalModel2Blockly.g:1655:6: lv_uiLabel_3_0= RULE_STRING
            	    {
            	    lv_uiLabel_3_0=(Token)match(input,RULE_STRING,FOLLOW_51); 

            	    						newLeafNode(lv_uiLabel_3_0, grammarAccess.getUiOptionsAccess().getUiLabelSTRINGTerminalRuleCall_1_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"uiLabel",
            	    							lv_uiLabel_3_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalModel2Blockly.g:1673:3: (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) )
            	    {
            	    // InternalModel2Blockly.g:1673:3: (otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) ) )
            	    // InternalModel2Blockly.g:1674:4: otherlv_4= 'help' ( (lv_help_5_0= RULE_STRING ) )
            	    {
            	    otherlv_4=(Token)match(input,56,FOLLOW_5); 

            	    				newLeafNode(otherlv_4, grammarAccess.getUiOptionsAccess().getHelpKeyword_2_0());
            	    			
            	    // InternalModel2Blockly.g:1678:4: ( (lv_help_5_0= RULE_STRING ) )
            	    // InternalModel2Blockly.g:1679:5: (lv_help_5_0= RULE_STRING )
            	    {
            	    // InternalModel2Blockly.g:1679:5: (lv_help_5_0= RULE_STRING )
            	    // InternalModel2Blockly.g:1680:6: lv_help_5_0= RULE_STRING
            	    {
            	    lv_help_5_0=(Token)match(input,RULE_STRING,FOLLOW_51); 

            	    						newLeafNode(lv_help_5_0, grammarAccess.getUiOptionsAccess().getHelpSTRINGTerminalRuleCall_2_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"help",
            	    							lv_help_5_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalModel2Blockly.g:1698:3: (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) )
            	    {
            	    // InternalModel2Blockly.g:1698:3: (otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) ) )
            	    // InternalModel2Blockly.g:1699:4: otherlv_6= 'placeholder' ( (lv_placeholder_7_0= RULE_STRING ) )
            	    {
            	    otherlv_6=(Token)match(input,57,FOLLOW_5); 

            	    				newLeafNode(otherlv_6, grammarAccess.getUiOptionsAccess().getPlaceholderKeyword_3_0());
            	    			
            	    // InternalModel2Blockly.g:1703:4: ( (lv_placeholder_7_0= RULE_STRING ) )
            	    // InternalModel2Blockly.g:1704:5: (lv_placeholder_7_0= RULE_STRING )
            	    {
            	    // InternalModel2Blockly.g:1704:5: (lv_placeholder_7_0= RULE_STRING )
            	    // InternalModel2Blockly.g:1705:6: lv_placeholder_7_0= RULE_STRING
            	    {
            	    lv_placeholder_7_0=(Token)match(input,RULE_STRING,FOLLOW_51); 

            	    						newLeafNode(lv_placeholder_7_0, grammarAccess.getUiOptionsAccess().getPlaceholderSTRINGTerminalRuleCall_3_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"placeholder",
            	    							lv_placeholder_7_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 5 :
            	    // InternalModel2Blockly.g:1723:3: (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) )
            	    {
            	    // InternalModel2Blockly.g:1723:3: (otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) ) )
            	    // InternalModel2Blockly.g:1724:4: otherlv_8= 'group' ( (lv_group_9_0= RULE_STRING ) )
            	    {
            	    otherlv_8=(Token)match(input,58,FOLLOW_5); 

            	    				newLeafNode(otherlv_8, grammarAccess.getUiOptionsAccess().getGroupKeyword_4_0());
            	    			
            	    // InternalModel2Blockly.g:1728:4: ( (lv_group_9_0= RULE_STRING ) )
            	    // InternalModel2Blockly.g:1729:5: (lv_group_9_0= RULE_STRING )
            	    {
            	    // InternalModel2Blockly.g:1729:5: (lv_group_9_0= RULE_STRING )
            	    // InternalModel2Blockly.g:1730:6: lv_group_9_0= RULE_STRING
            	    {
            	    lv_group_9_0=(Token)match(input,RULE_STRING,FOLLOW_51); 

            	    						newLeafNode(lv_group_9_0, grammarAccess.getUiOptionsAccess().getGroupSTRINGTerminalRuleCall_4_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"group",
            	    							lv_group_9_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 6 :
            	    // InternalModel2Blockly.g:1748:3: (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) )
            	    {
            	    // InternalModel2Blockly.g:1748:3: (otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) ) )
            	    // InternalModel2Blockly.g:1749:4: otherlv_10= 'order' ( (lv_order_11_0= RULE_INT ) )
            	    {
            	    otherlv_10=(Token)match(input,59,FOLLOW_42); 

            	    				newLeafNode(otherlv_10, grammarAccess.getUiOptionsAccess().getOrderKeyword_5_0());
            	    			
            	    // InternalModel2Blockly.g:1753:4: ( (lv_order_11_0= RULE_INT ) )
            	    // InternalModel2Blockly.g:1754:5: (lv_order_11_0= RULE_INT )
            	    {
            	    // InternalModel2Blockly.g:1754:5: (lv_order_11_0= RULE_INT )
            	    // InternalModel2Blockly.g:1755:6: lv_order_11_0= RULE_INT
            	    {
            	    lv_order_11_0=(Token)match(input,RULE_INT,FOLLOW_51); 

            	    						newLeafNode(lv_order_11_0, grammarAccess.getUiOptionsAccess().getOrderINTTerminalRuleCall_5_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"order",
            	    							lv_order_11_0,
            	    							"org.eclipse.xtext.common.Terminals.INT");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 7 :
            	    // InternalModel2Blockly.g:1773:3: ( (lv_uiReadonly_12_0= 'readonly' ) )
            	    {
            	    // InternalModel2Blockly.g:1773:3: ( (lv_uiReadonly_12_0= 'readonly' ) )
            	    // InternalModel2Blockly.g:1774:4: (lv_uiReadonly_12_0= 'readonly' )
            	    {
            	    // InternalModel2Blockly.g:1774:4: (lv_uiReadonly_12_0= 'readonly' )
            	    // InternalModel2Blockly.g:1775:5: lv_uiReadonly_12_0= 'readonly'
            	    {
            	    lv_uiReadonly_12_0=(Token)match(input,60,FOLLOW_51); 

            	    					newLeafNode(lv_uiReadonly_12_0, grammarAccess.getUiOptionsAccess().getUiReadonlyReadonlyKeyword_6_0());
            	    				

            	    					if (current==null) {
            	    						current = createModelElement(grammarAccess.getUiOptionsRule());
            	    					}
            	    					setWithLastConsumed(current, "uiReadonly", lv_uiReadonly_12_0 != null, "readonly");
            	    				

            	    }


            	    }


            	    }
            	    break;
            	case 8 :
            	    // InternalModel2Blockly.g:1788:3: ( (lv_uiHidden_13_0= 'hidden' ) )
            	    {
            	    // InternalModel2Blockly.g:1788:3: ( (lv_uiHidden_13_0= 'hidden' ) )
            	    // InternalModel2Blockly.g:1789:4: (lv_uiHidden_13_0= 'hidden' )
            	    {
            	    // InternalModel2Blockly.g:1789:4: (lv_uiHidden_13_0= 'hidden' )
            	    // InternalModel2Blockly.g:1790:5: lv_uiHidden_13_0= 'hidden'
            	    {
            	    lv_uiHidden_13_0=(Token)match(input,61,FOLLOW_51); 

            	    					newLeafNode(lv_uiHidden_13_0, grammarAccess.getUiOptionsAccess().getUiHiddenHiddenKeyword_7_0());
            	    				

            	    					if (current==null) {
            	    						current = createModelElement(grammarAccess.getUiOptionsRule());
            	    					}
            	    					setWithLastConsumed(current, "uiHidden", lv_uiHidden_13_0 != null, "hidden");
            	    				

            	    }


            	    }


            	    }
            	    break;
            	case 9 :
            	    // InternalModel2Blockly.g:1803:3: (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) )
            	    {
            	    // InternalModel2Blockly.g:1803:3: (otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) ) )
            	    // InternalModel2Blockly.g:1804:4: otherlv_14= 'variant' ( (lv_variant_15_0= ruleUiVariant ) )
            	    {
            	    otherlv_14=(Token)match(input,62,FOLLOW_60); 

            	    				newLeafNode(otherlv_14, grammarAccess.getUiOptionsAccess().getVariantKeyword_8_0());
            	    			
            	    // InternalModel2Blockly.g:1808:4: ( (lv_variant_15_0= ruleUiVariant ) )
            	    // InternalModel2Blockly.g:1809:5: (lv_variant_15_0= ruleUiVariant )
            	    {
            	    // InternalModel2Blockly.g:1809:5: (lv_variant_15_0= ruleUiVariant )
            	    // InternalModel2Blockly.g:1810:6: lv_variant_15_0= ruleUiVariant
            	    {

            	    						newCompositeNode(grammarAccess.getUiOptionsAccess().getVariantUiVariantEnumRuleCall_8_1_0());
            	    					
            	    pushFollow(FOLLOW_51);
            	    lv_variant_15_0=ruleUiVariant();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getUiOptionsRule());
            	    						}
            	    						set(
            	    							current,
            	    							"variant",
            	    							lv_variant_15_0,
            	    							"io.github.plortinus.model2blockly.Model2Blockly.UiVariant");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 10 :
            	    // InternalModel2Blockly.g:1829:3: (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) )
            	    {
            	    // InternalModel2Blockly.g:1829:3: (otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) ) )
            	    // InternalModel2Blockly.g:1830:4: otherlv_16= 'referenceLabelField' ( (lv_referenceLabelField_17_0= RULE_ID ) )
            	    {
            	    otherlv_16=(Token)match(input,63,FOLLOW_3); 

            	    				newLeafNode(otherlv_16, grammarAccess.getUiOptionsAccess().getReferenceLabelFieldKeyword_9_0());
            	    			
            	    // InternalModel2Blockly.g:1834:4: ( (lv_referenceLabelField_17_0= RULE_ID ) )
            	    // InternalModel2Blockly.g:1835:5: (lv_referenceLabelField_17_0= RULE_ID )
            	    {
            	    // InternalModel2Blockly.g:1835:5: (lv_referenceLabelField_17_0= RULE_ID )
            	    // InternalModel2Blockly.g:1836:6: lv_referenceLabelField_17_0= RULE_ID
            	    {
            	    lv_referenceLabelField_17_0=(Token)match(input,RULE_ID,FOLLOW_51); 

            	    						newLeafNode(lv_referenceLabelField_17_0, grammarAccess.getUiOptionsAccess().getReferenceLabelFieldIDTerminalRuleCall_9_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getUiOptionsRule());
            	    						}
            	    						setWithLastConsumed(
            	    							current,
            	    							"referenceLabelField",
            	    							lv_referenceLabelField_17_0,
            	    							"org.eclipse.xtext.common.Terminals.ID");
            	    					

            	    }


            	    }


            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt55 >= 1 ) break loop55;
                        EarlyExitException eee =
                            new EarlyExitException(55, input);
                        throw eee;
                }
                cnt55++;
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUiOptions"


    // $ANTLR start "entryRuleAttributeType"
    // InternalModel2Blockly.g:1857:1: entryRuleAttributeType returns [EObject current=null] : iv_ruleAttributeType= ruleAttributeType EOF ;
    public final EObject entryRuleAttributeType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAttributeType = null;


        try {
            // InternalModel2Blockly.g:1857:54: (iv_ruleAttributeType= ruleAttributeType EOF )
            // InternalModel2Blockly.g:1858:2: iv_ruleAttributeType= ruleAttributeType EOF
            {
             newCompositeNode(grammarAccess.getAttributeTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAttributeType=ruleAttributeType();

            state._fsp--;

             current =iv_ruleAttributeType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAttributeType"


    // $ANTLR start "ruleAttributeType"
    // InternalModel2Blockly.g:1864:1: ruleAttributeType returns [EObject current=null] : (this_SimpleType_0= ruleSimpleType | this_EnumType_1= ruleEnumType ) ;
    public final EObject ruleAttributeType() throws RecognitionException {
        EObject current = null;

        EObject this_SimpleType_0 = null;

        EObject this_EnumType_1 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1870:2: ( (this_SimpleType_0= ruleSimpleType | this_EnumType_1= ruleEnumType ) )
            // InternalModel2Blockly.g:1871:2: (this_SimpleType_0= ruleSimpleType | this_EnumType_1= ruleEnumType )
            {
            // InternalModel2Blockly.g:1871:2: (this_SimpleType_0= ruleSimpleType | this_EnumType_1= ruleEnumType )
            int alt56=2;
            int LA56_0 = input.LA(1);

            if ( ((LA56_0>=16 && LA56_0<=17)||(LA56_0>=83 && LA56_0<=84)||(LA56_0>=90 && LA56_0<=93)) ) {
                alt56=1;
            }
            else if ( (LA56_0==64) ) {
                alt56=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 56, 0, input);

                throw nvae;
            }
            switch (alt56) {
                case 1 :
                    // InternalModel2Blockly.g:1872:3: this_SimpleType_0= ruleSimpleType
                    {

                    			newCompositeNode(grammarAccess.getAttributeTypeAccess().getSimpleTypeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_SimpleType_0=ruleSimpleType();

                    state._fsp--;


                    			current = this_SimpleType_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:1881:3: this_EnumType_1= ruleEnumType
                    {

                    			newCompositeNode(grammarAccess.getAttributeTypeAccess().getEnumTypeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_EnumType_1=ruleEnumType();

                    state._fsp--;


                    			current = this_EnumType_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAttributeType"


    // $ANTLR start "entryRuleSimpleType"
    // InternalModel2Blockly.g:1893:1: entryRuleSimpleType returns [EObject current=null] : iv_ruleSimpleType= ruleSimpleType EOF ;
    public final EObject entryRuleSimpleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimpleType = null;


        try {
            // InternalModel2Blockly.g:1893:51: (iv_ruleSimpleType= ruleSimpleType EOF )
            // InternalModel2Blockly.g:1894:2: iv_ruleSimpleType= ruleSimpleType EOF
            {
             newCompositeNode(grammarAccess.getSimpleTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimpleType=ruleSimpleType();

            state._fsp--;

             current =iv_ruleSimpleType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimpleType"


    // $ANTLR start "ruleSimpleType"
    // InternalModel2Blockly.g:1900:1: ruleSimpleType returns [EObject current=null] : ( (lv_typeName_0_0= ruleSimpleTypeName ) ) ;
    public final EObject ruleSimpleType() throws RecognitionException {
        EObject current = null;

        Enumerator lv_typeName_0_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1906:2: ( ( (lv_typeName_0_0= ruleSimpleTypeName ) ) )
            // InternalModel2Blockly.g:1907:2: ( (lv_typeName_0_0= ruleSimpleTypeName ) )
            {
            // InternalModel2Blockly.g:1907:2: ( (lv_typeName_0_0= ruleSimpleTypeName ) )
            // InternalModel2Blockly.g:1908:3: (lv_typeName_0_0= ruleSimpleTypeName )
            {
            // InternalModel2Blockly.g:1908:3: (lv_typeName_0_0= ruleSimpleTypeName )
            // InternalModel2Blockly.g:1909:4: lv_typeName_0_0= ruleSimpleTypeName
            {

            				newCompositeNode(grammarAccess.getSimpleTypeAccess().getTypeNameSimpleTypeNameEnumRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_typeName_0_0=ruleSimpleTypeName();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getSimpleTypeRule());
            				}
            				set(
            					current,
            					"typeName",
            					lv_typeName_0_0,
            					"io.github.plortinus.model2blockly.Model2Blockly.SimpleTypeName");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimpleType"


    // $ANTLR start "entryRuleEnumType"
    // InternalModel2Blockly.g:1929:1: entryRuleEnumType returns [EObject current=null] : iv_ruleEnumType= ruleEnumType EOF ;
    public final EObject entryRuleEnumType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEnumType = null;


        try {
            // InternalModel2Blockly.g:1929:49: (iv_ruleEnumType= ruleEnumType EOF )
            // InternalModel2Blockly.g:1930:2: iv_ruleEnumType= ruleEnumType EOF
            {
             newCompositeNode(grammarAccess.getEnumTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEnumType=ruleEnumType();

            state._fsp--;

             current =iv_ruleEnumType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnumType"


    // $ANTLR start "ruleEnumType"
    // InternalModel2Blockly.g:1936:1: ruleEnumType returns [EObject current=null] : (otherlv_0= 'enum' otherlv_1= '{' ( (lv_literals_2_0= ruleEnumLiteral ) ) (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )* otherlv_5= '}' ) ;
    public final EObject ruleEnumType() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_literals_2_0 = null;

        EObject lv_literals_4_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:1942:2: ( (otherlv_0= 'enum' otherlv_1= '{' ( (lv_literals_2_0= ruleEnumLiteral ) ) (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )* otherlv_5= '}' ) )
            // InternalModel2Blockly.g:1943:2: (otherlv_0= 'enum' otherlv_1= '{' ( (lv_literals_2_0= ruleEnumLiteral ) ) (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )* otherlv_5= '}' )
            {
            // InternalModel2Blockly.g:1943:2: (otherlv_0= 'enum' otherlv_1= '{' ( (lv_literals_2_0= ruleEnumLiteral ) ) (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )* otherlv_5= '}' )
            // InternalModel2Blockly.g:1944:3: otherlv_0= 'enum' otherlv_1= '{' ( (lv_literals_2_0= ruleEnumLiteral ) ) (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,64,FOLLOW_32); 

            			newLeafNode(otherlv_0, grammarAccess.getEnumTypeAccess().getEnumKeyword_0());
            		
            otherlv_1=(Token)match(input,18,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getEnumTypeAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalModel2Blockly.g:1952:3: ( (lv_literals_2_0= ruleEnumLiteral ) )
            // InternalModel2Blockly.g:1953:4: (lv_literals_2_0= ruleEnumLiteral )
            {
            // InternalModel2Blockly.g:1953:4: (lv_literals_2_0= ruleEnumLiteral )
            // InternalModel2Blockly.g:1954:5: lv_literals_2_0= ruleEnumLiteral
            {

            					newCompositeNode(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_61);
            lv_literals_2_0=ruleEnumLiteral();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEnumTypeRule());
            					}
            					add(
            						current,
            						"literals",
            						lv_literals_2_0,
            						"io.github.plortinus.model2blockly.Model2Blockly.EnumLiteral");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalModel2Blockly.g:1971:3: (otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) ) )*
            loop57:
            do {
                int alt57=2;
                int LA57_0 = input.LA(1);

                if ( (LA57_0==65) ) {
                    alt57=1;
                }


                switch (alt57) {
            	case 1 :
            	    // InternalModel2Blockly.g:1972:4: otherlv_3= ',' ( (lv_literals_4_0= ruleEnumLiteral ) )
            	    {
            	    otherlv_3=(Token)match(input,65,FOLLOW_3); 

            	    				newLeafNode(otherlv_3, grammarAccess.getEnumTypeAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalModel2Blockly.g:1976:4: ( (lv_literals_4_0= ruleEnumLiteral ) )
            	    // InternalModel2Blockly.g:1977:5: (lv_literals_4_0= ruleEnumLiteral )
            	    {
            	    // InternalModel2Blockly.g:1977:5: (lv_literals_4_0= ruleEnumLiteral )
            	    // InternalModel2Blockly.g:1978:6: lv_literals_4_0= ruleEnumLiteral
            	    {

            	    						newCompositeNode(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_61);
            	    lv_literals_4_0=ruleEnumLiteral();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getEnumTypeRule());
            	    						}
            	    						add(
            	    							current,
            	    							"literals",
            	    							lv_literals_4_0,
            	    							"io.github.plortinus.model2blockly.Model2Blockly.EnumLiteral");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop57;
                }
            } while (true);

            otherlv_5=(Token)match(input,19,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getEnumTypeAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnumType"


    // $ANTLR start "entryRuleEnumLiteral"
    // InternalModel2Blockly.g:2004:1: entryRuleEnumLiteral returns [EObject current=null] : iv_ruleEnumLiteral= ruleEnumLiteral EOF ;
    public final EObject entryRuleEnumLiteral() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEnumLiteral = null;


        try {
            // InternalModel2Blockly.g:2004:52: (iv_ruleEnumLiteral= ruleEnumLiteral EOF )
            // InternalModel2Blockly.g:2005:2: iv_ruleEnumLiteral= ruleEnumLiteral EOF
            {
             newCompositeNode(grammarAccess.getEnumLiteralRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEnumLiteral=ruleEnumLiteral();

            state._fsp--;

             current =iv_ruleEnumLiteral; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnumLiteral"


    // $ANTLR start "ruleEnumLiteral"
    // InternalModel2Blockly.g:2011:1: ruleEnumLiteral returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )? ) ;
    public final EObject ruleEnumLiteral() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token lv_label_2_0=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2017:2: ( ( ( (lv_name_0_0= RULE_ID ) ) (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )? ) )
            // InternalModel2Blockly.g:2018:2: ( ( (lv_name_0_0= RULE_ID ) ) (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )? )
            {
            // InternalModel2Blockly.g:2018:2: ( ( (lv_name_0_0= RULE_ID ) ) (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )? )
            // InternalModel2Blockly.g:2019:3: ( (lv_name_0_0= RULE_ID ) ) (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )?
            {
            // InternalModel2Blockly.g:2019:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalModel2Blockly.g:2020:4: (lv_name_0_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2020:4: (lv_name_0_0= RULE_ID )
            // InternalModel2Blockly.g:2021:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_62); 

            					newLeafNode(lv_name_0_0, grammarAccess.getEnumLiteralAccess().getNameIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEnumLiteralRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalModel2Blockly.g:2037:3: (otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) ) )?
            int alt58=2;
            int LA58_0 = input.LA(1);

            if ( (LA58_0==66) ) {
                alt58=1;
            }
            switch (alt58) {
                case 1 :
                    // InternalModel2Blockly.g:2038:4: otherlv_1= '=' ( (lv_label_2_0= RULE_STRING ) )
                    {
                    otherlv_1=(Token)match(input,66,FOLLOW_5); 

                    				newLeafNode(otherlv_1, grammarAccess.getEnumLiteralAccess().getEqualsSignKeyword_1_0());
                    			
                    // InternalModel2Blockly.g:2042:4: ( (lv_label_2_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:2043:5: (lv_label_2_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:2043:5: (lv_label_2_0= RULE_STRING )
                    // InternalModel2Blockly.g:2044:6: lv_label_2_0= RULE_STRING
                    {
                    lv_label_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_label_2_0, grammarAccess.getEnumLiteralAccess().getLabelSTRINGTerminalRuleCall_1_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEnumLiteralRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"label",
                    							lv_label_2_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnumLiteral"


    // $ANTLR start "entryRuleConstraintDef"
    // InternalModel2Blockly.g:2065:1: entryRuleConstraintDef returns [EObject current=null] : iv_ruleConstraintDef= ruleConstraintDef EOF ;
    public final EObject entryRuleConstraintDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConstraintDef = null;


        try {
            // InternalModel2Blockly.g:2065:54: (iv_ruleConstraintDef= ruleConstraintDef EOF )
            // InternalModel2Blockly.g:2066:2: iv_ruleConstraintDef= ruleConstraintDef EOF
            {
             newCompositeNode(grammarAccess.getConstraintDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConstraintDef=ruleConstraintDef();

            state._fsp--;

             current =iv_ruleConstraintDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConstraintDef"


    // $ANTLR start "ruleConstraintDef"
    // InternalModel2Blockly.g:2072:1: ruleConstraintDef returns [EObject current=null] : (otherlv_0= 'constraint' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' otherlv_5= 'must' otherlv_6= 'follow' ( (otherlv_7= RULE_ID ) ) ) ;
    public final EObject ruleConstraintDef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2078:2: ( (otherlv_0= 'constraint' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' otherlv_5= 'must' otherlv_6= 'follow' ( (otherlv_7= RULE_ID ) ) ) )
            // InternalModel2Blockly.g:2079:2: (otherlv_0= 'constraint' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' otherlv_5= 'must' otherlv_6= 'follow' ( (otherlv_7= RULE_ID ) ) )
            {
            // InternalModel2Blockly.g:2079:2: (otherlv_0= 'constraint' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' otherlv_5= 'must' otherlv_6= 'follow' ( (otherlv_7= RULE_ID ) ) )
            // InternalModel2Blockly.g:2080:3: otherlv_0= 'constraint' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' otherlv_5= 'must' otherlv_6= 'follow' ( (otherlv_7= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,67,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getConstraintDefAccess().getConstraintKeyword_0());
            		
            // InternalModel2Blockly.g:2084:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalModel2Blockly.g:2085:4: (lv_name_1_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2085:4: (lv_name_1_0= RULE_ID )
            // InternalModel2Blockly.g:2086:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_63); 

            					newLeafNode(lv_name_1_0, grammarAccess.getConstraintDefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConstraintDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,68,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getConstraintDefAccess().getOnKeyword_2());
            		
            // InternalModel2Blockly.g:2106:3: ( (otherlv_3= RULE_ID ) )
            // InternalModel2Blockly.g:2107:4: (otherlv_3= RULE_ID )
            {
            // InternalModel2Blockly.g:2107:4: (otherlv_3= RULE_ID )
            // InternalModel2Blockly.g:2108:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConstraintDefRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(otherlv_3, grammarAccess.getConstraintDefAccess().getTargetClassDefCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,32,FOLLOW_64); 

            			newLeafNode(otherlv_4, grammarAccess.getConstraintDefAccess().getColonKeyword_4());
            		
            otherlv_5=(Token)match(input,69,FOLLOW_65); 

            			newLeafNode(otherlv_5, grammarAccess.getConstraintDefAccess().getMustKeyword_5());
            		
            otherlv_6=(Token)match(input,70,FOLLOW_3); 

            			newLeafNode(otherlv_6, grammarAccess.getConstraintDefAccess().getFollowKeyword_6());
            		
            // InternalModel2Blockly.g:2131:3: ( (otherlv_7= RULE_ID ) )
            // InternalModel2Blockly.g:2132:4: (otherlv_7= RULE_ID )
            {
            // InternalModel2Blockly.g:2132:4: (otherlv_7= RULE_ID )
            // InternalModel2Blockly.g:2133:5: otherlv_7= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConstraintDefRule());
            					}
            				
            otherlv_7=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_7, grammarAccess.getConstraintDefAccess().getPredecessorClassDefCrossReference_7_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConstraintDef"


    // $ANTLR start "entryRuleValidationDef"
    // InternalModel2Blockly.g:2148:1: entryRuleValidationDef returns [EObject current=null] : iv_ruleValidationDef= ruleValidationDef EOF ;
    public final EObject entryRuleValidationDef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleValidationDef = null;


        try {
            // InternalModel2Blockly.g:2148:54: (iv_ruleValidationDef= ruleValidationDef EOF )
            // InternalModel2Blockly.g:2149:2: iv_ruleValidationDef= ruleValidationDef EOF
            {
             newCompositeNode(grammarAccess.getValidationDefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleValidationDef=ruleValidationDef();

            state._fsp--;

             current =iv_ruleValidationDef; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleValidationDef"


    // $ANTLR start "ruleValidationDef"
    // InternalModel2Blockly.g:2155:1: ruleValidationDef returns [EObject current=null] : (otherlv_0= 'validation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' ( (lv_kind_5_0= ruleValidationKind ) ) ( (lv_expression_6_0= RULE_STRING ) ) (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )? ) ;
    public final EObject ruleValidationDef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_expression_6_0=null;
        Token otherlv_7=null;
        Token lv_message_8_0=null;
        Enumerator lv_kind_5_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:2161:2: ( (otherlv_0= 'validation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' ( (lv_kind_5_0= ruleValidationKind ) ) ( (lv_expression_6_0= RULE_STRING ) ) (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )? ) )
            // InternalModel2Blockly.g:2162:2: (otherlv_0= 'validation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' ( (lv_kind_5_0= ruleValidationKind ) ) ( (lv_expression_6_0= RULE_STRING ) ) (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )? )
            {
            // InternalModel2Blockly.g:2162:2: (otherlv_0= 'validation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' ( (lv_kind_5_0= ruleValidationKind ) ) ( (lv_expression_6_0= RULE_STRING ) ) (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )? )
            // InternalModel2Blockly.g:2163:3: otherlv_0= 'validation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= ':' ( (lv_kind_5_0= ruleValidationKind ) ) ( (lv_expression_6_0= RULE_STRING ) ) (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )?
            {
            otherlv_0=(Token)match(input,71,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getValidationDefAccess().getValidationKeyword_0());
            		
            // InternalModel2Blockly.g:2167:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalModel2Blockly.g:2168:4: (lv_name_1_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2168:4: (lv_name_1_0= RULE_ID )
            // InternalModel2Blockly.g:2169:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_63); 

            					newLeafNode(lv_name_1_0, grammarAccess.getValidationDefAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValidationDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,68,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getValidationDefAccess().getOnKeyword_2());
            		
            // InternalModel2Blockly.g:2189:3: ( (otherlv_3= RULE_ID ) )
            // InternalModel2Blockly.g:2190:4: (otherlv_3= RULE_ID )
            {
            // InternalModel2Blockly.g:2190:4: (otherlv_3= RULE_ID )
            // InternalModel2Blockly.g:2191:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValidationDefRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(otherlv_3, grammarAccess.getValidationDefAccess().getTargetClassDefCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,32,FOLLOW_66); 

            			newLeafNode(otherlv_4, grammarAccess.getValidationDefAccess().getColonKeyword_4());
            		
            // InternalModel2Blockly.g:2206:3: ( (lv_kind_5_0= ruleValidationKind ) )
            // InternalModel2Blockly.g:2207:4: (lv_kind_5_0= ruleValidationKind )
            {
            // InternalModel2Blockly.g:2207:4: (lv_kind_5_0= ruleValidationKind )
            // InternalModel2Blockly.g:2208:5: lv_kind_5_0= ruleValidationKind
            {

            					newCompositeNode(grammarAccess.getValidationDefAccess().getKindValidationKindEnumRuleCall_5_0());
            				
            pushFollow(FOLLOW_5);
            lv_kind_5_0=ruleValidationKind();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getValidationDefRule());
            					}
            					set(
            						current,
            						"kind",
            						lv_kind_5_0,
            						"io.github.plortinus.model2blockly.Model2Blockly.ValidationKind");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalModel2Blockly.g:2225:3: ( (lv_expression_6_0= RULE_STRING ) )
            // InternalModel2Blockly.g:2226:4: (lv_expression_6_0= RULE_STRING )
            {
            // InternalModel2Blockly.g:2226:4: (lv_expression_6_0= RULE_STRING )
            // InternalModel2Blockly.g:2227:5: lv_expression_6_0= RULE_STRING
            {
            lv_expression_6_0=(Token)match(input,RULE_STRING,FOLLOW_67); 

            					newLeafNode(lv_expression_6_0, grammarAccess.getValidationDefAccess().getExpressionSTRINGTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValidationDefRule());
            					}
            					setWithLastConsumed(
            						current,
            						"expression",
            						lv_expression_6_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalModel2Blockly.g:2243:3: (otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) ) )?
            int alt59=2;
            int LA59_0 = input.LA(1);

            if ( (LA59_0==72) ) {
                alt59=1;
            }
            switch (alt59) {
                case 1 :
                    // InternalModel2Blockly.g:2244:4: otherlv_7= 'errorMessage' ( (lv_message_8_0= RULE_STRING ) )
                    {
                    otherlv_7=(Token)match(input,72,FOLLOW_5); 

                    				newLeafNode(otherlv_7, grammarAccess.getValidationDefAccess().getErrorMessageKeyword_7_0());
                    			
                    // InternalModel2Blockly.g:2248:4: ( (lv_message_8_0= RULE_STRING ) )
                    // InternalModel2Blockly.g:2249:5: (lv_message_8_0= RULE_STRING )
                    {
                    // InternalModel2Blockly.g:2249:5: (lv_message_8_0= RULE_STRING )
                    // InternalModel2Blockly.g:2250:6: lv_message_8_0= RULE_STRING
                    {
                    lv_message_8_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_message_8_0, grammarAccess.getValidationDefAccess().getMessageSTRINGTerminalRuleCall_7_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getValidationDefRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"message",
                    							lv_message_8_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValidationDef"


    // $ANTLR start "entryRuleWorkspaceConfig"
    // InternalModel2Blockly.g:2271:1: entryRuleWorkspaceConfig returns [EObject current=null] : iv_ruleWorkspaceConfig= ruleWorkspaceConfig EOF ;
    public final EObject entryRuleWorkspaceConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWorkspaceConfig = null;


        try {
            // InternalModel2Blockly.g:2271:56: (iv_ruleWorkspaceConfig= ruleWorkspaceConfig EOF )
            // InternalModel2Blockly.g:2272:2: iv_ruleWorkspaceConfig= ruleWorkspaceConfig EOF
            {
             newCompositeNode(grammarAccess.getWorkspaceConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWorkspaceConfig=ruleWorkspaceConfig();

            state._fsp--;

             current =iv_ruleWorkspaceConfig; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWorkspaceConfig"


    // $ANTLR start "ruleWorkspaceConfig"
    // InternalModel2Blockly.g:2278:1: ruleWorkspaceConfig returns [EObject current=null] : (otherlv_0= 'workspace' otherlv_1= '{' ( (lv_options_2_0= ruleWorkspaceOption ) )* otherlv_3= '}' ) ;
    public final EObject ruleWorkspaceConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_options_2_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:2284:2: ( (otherlv_0= 'workspace' otherlv_1= '{' ( (lv_options_2_0= ruleWorkspaceOption ) )* otherlv_3= '}' ) )
            // InternalModel2Blockly.g:2285:2: (otherlv_0= 'workspace' otherlv_1= '{' ( (lv_options_2_0= ruleWorkspaceOption ) )* otherlv_3= '}' )
            {
            // InternalModel2Blockly.g:2285:2: (otherlv_0= 'workspace' otherlv_1= '{' ( (lv_options_2_0= ruleWorkspaceOption ) )* otherlv_3= '}' )
            // InternalModel2Blockly.g:2286:3: otherlv_0= 'workspace' otherlv_1= '{' ( (lv_options_2_0= ruleWorkspaceOption ) )* otherlv_3= '}'
            {
            otherlv_0=(Token)match(input,73,FOLLOW_32); 

            			newLeafNode(otherlv_0, grammarAccess.getWorkspaceConfigAccess().getWorkspaceKeyword_0());
            		
            otherlv_1=(Token)match(input,18,FOLLOW_68); 

            			newLeafNode(otherlv_1, grammarAccess.getWorkspaceConfigAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalModel2Blockly.g:2294:3: ( (lv_options_2_0= ruleWorkspaceOption ) )*
            loop60:
            do {
                int alt60=2;
                int LA60_0 = input.LA(1);

                if ( (LA60_0==RULE_ID) ) {
                    alt60=1;
                }


                switch (alt60) {
            	case 1 :
            	    // InternalModel2Blockly.g:2295:4: (lv_options_2_0= ruleWorkspaceOption )
            	    {
            	    // InternalModel2Blockly.g:2295:4: (lv_options_2_0= ruleWorkspaceOption )
            	    // InternalModel2Blockly.g:2296:5: lv_options_2_0= ruleWorkspaceOption
            	    {

            	    					newCompositeNode(grammarAccess.getWorkspaceConfigAccess().getOptionsWorkspaceOptionParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_68);
            	    lv_options_2_0=ruleWorkspaceOption();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getWorkspaceConfigRule());
            	    					}
            	    					add(
            	    						current,
            	    						"options",
            	    						lv_options_2_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.WorkspaceOption");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop60;
                }
            } while (true);

            otherlv_3=(Token)match(input,19,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getWorkspaceConfigAccess().getRightCurlyBracketKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWorkspaceConfig"


    // $ANTLR start "entryRuleWorkspaceOption"
    // InternalModel2Blockly.g:2321:1: entryRuleWorkspaceOption returns [EObject current=null] : iv_ruleWorkspaceOption= ruleWorkspaceOption EOF ;
    public final EObject entryRuleWorkspaceOption() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWorkspaceOption = null;


        try {
            // InternalModel2Blockly.g:2321:56: (iv_ruleWorkspaceOption= ruleWorkspaceOption EOF )
            // InternalModel2Blockly.g:2322:2: iv_ruleWorkspaceOption= ruleWorkspaceOption EOF
            {
             newCompositeNode(grammarAccess.getWorkspaceOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWorkspaceOption=ruleWorkspaceOption();

            state._fsp--;

             current =iv_ruleWorkspaceOption; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWorkspaceOption"


    // $ANTLR start "ruleWorkspaceOption"
    // InternalModel2Blockly.g:2328:1: ruleWorkspaceOption returns [EObject current=null] : (this_StringOption_0= ruleStringOption | this_IntOption_1= ruleIntOption | this_BoolOption_2= ruleBoolOption | this_ObjectOption_3= ruleObjectOption ) ;
    public final EObject ruleWorkspaceOption() throws RecognitionException {
        EObject current = null;

        EObject this_StringOption_0 = null;

        EObject this_IntOption_1 = null;

        EObject this_BoolOption_2 = null;

        EObject this_ObjectOption_3 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:2334:2: ( (this_StringOption_0= ruleStringOption | this_IntOption_1= ruleIntOption | this_BoolOption_2= ruleBoolOption | this_ObjectOption_3= ruleObjectOption ) )
            // InternalModel2Blockly.g:2335:2: (this_StringOption_0= ruleStringOption | this_IntOption_1= ruleIntOption | this_BoolOption_2= ruleBoolOption | this_ObjectOption_3= ruleObjectOption )
            {
            // InternalModel2Blockly.g:2335:2: (this_StringOption_0= ruleStringOption | this_IntOption_1= ruleIntOption | this_BoolOption_2= ruleBoolOption | this_ObjectOption_3= ruleObjectOption )
            int alt61=4;
            int LA61_0 = input.LA(1);

            if ( (LA61_0==RULE_ID) ) {
                int LA61_1 = input.LA(2);

                if ( (LA61_1==32) ) {
                    switch ( input.LA(3) ) {
                    case RULE_INT:
                        {
                        alt61=2;
                        }
                        break;
                    case 98:
                    case 99:
                        {
                        alt61=3;
                        }
                        break;
                    case RULE_STRING:
                        {
                        alt61=1;
                        }
                        break;
                    case 18:
                        {
                        alt61=4;
                        }
                        break;
                    default:
                        NoViableAltException nvae =
                            new NoViableAltException("", 61, 2, input);

                        throw nvae;
                    }

                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 61, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 61, 0, input);

                throw nvae;
            }
            switch (alt61) {
                case 1 :
                    // InternalModel2Blockly.g:2336:3: this_StringOption_0= ruleStringOption
                    {

                    			newCompositeNode(grammarAccess.getWorkspaceOptionAccess().getStringOptionParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_StringOption_0=ruleStringOption();

                    state._fsp--;


                    			current = this_StringOption_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2345:3: this_IntOption_1= ruleIntOption
                    {

                    			newCompositeNode(grammarAccess.getWorkspaceOptionAccess().getIntOptionParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_IntOption_1=ruleIntOption();

                    state._fsp--;


                    			current = this_IntOption_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:2354:3: this_BoolOption_2= ruleBoolOption
                    {

                    			newCompositeNode(grammarAccess.getWorkspaceOptionAccess().getBoolOptionParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_BoolOption_2=ruleBoolOption();

                    state._fsp--;


                    			current = this_BoolOption_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:2363:3: this_ObjectOption_3= ruleObjectOption
                    {

                    			newCompositeNode(grammarAccess.getWorkspaceOptionAccess().getObjectOptionParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_ObjectOption_3=ruleObjectOption();

                    state._fsp--;


                    			current = this_ObjectOption_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWorkspaceOption"


    // $ANTLR start "entryRuleStringOption"
    // InternalModel2Blockly.g:2375:1: entryRuleStringOption returns [EObject current=null] : iv_ruleStringOption= ruleStringOption EOF ;
    public final EObject entryRuleStringOption() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStringOption = null;


        try {
            // InternalModel2Blockly.g:2375:53: (iv_ruleStringOption= ruleStringOption EOF )
            // InternalModel2Blockly.g:2376:2: iv_ruleStringOption= ruleStringOption EOF
            {
             newCompositeNode(grammarAccess.getStringOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStringOption=ruleStringOption();

            state._fsp--;

             current =iv_ruleStringOption; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStringOption"


    // $ANTLR start "ruleStringOption"
    // InternalModel2Blockly.g:2382:1: ruleStringOption returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleStringOption() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2388:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) ) )
            // InternalModel2Blockly.g:2389:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) )
            {
            // InternalModel2Blockly.g:2389:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) )
            // InternalModel2Blockly.g:2390:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) )
            {
            // InternalModel2Blockly.g:2390:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalModel2Blockly.g:2391:4: (lv_key_0_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2391:4: (lv_key_0_0= RULE_ID )
            // InternalModel2Blockly.g:2392:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_key_0_0, grammarAccess.getStringOptionAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStringOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getStringOptionAccess().getColonKeyword_1());
            		
            // InternalModel2Blockly.g:2412:3: ( (lv_value_2_0= RULE_STRING ) )
            // InternalModel2Blockly.g:2413:4: (lv_value_2_0= RULE_STRING )
            {
            // InternalModel2Blockly.g:2413:4: (lv_value_2_0= RULE_STRING )
            // InternalModel2Blockly.g:2414:5: lv_value_2_0= RULE_STRING
            {
            lv_value_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_value_2_0, grammarAccess.getStringOptionAccess().getValueSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStringOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStringOption"


    // $ANTLR start "entryRuleIntOption"
    // InternalModel2Blockly.g:2434:1: entryRuleIntOption returns [EObject current=null] : iv_ruleIntOption= ruleIntOption EOF ;
    public final EObject entryRuleIntOption() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIntOption = null;


        try {
            // InternalModel2Blockly.g:2434:50: (iv_ruleIntOption= ruleIntOption EOF )
            // InternalModel2Blockly.g:2435:2: iv_ruleIntOption= ruleIntOption EOF
            {
             newCompositeNode(grammarAccess.getIntOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIntOption=ruleIntOption();

            state._fsp--;

             current =iv_ruleIntOption; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIntOption"


    // $ANTLR start "ruleIntOption"
    // InternalModel2Blockly.g:2441:1: ruleIntOption returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_INT ) ) ) ;
    public final EObject ruleIntOption() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2447:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_INT ) ) ) )
            // InternalModel2Blockly.g:2448:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_INT ) ) )
            {
            // InternalModel2Blockly.g:2448:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_INT ) ) )
            // InternalModel2Blockly.g:2449:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_INT ) )
            {
            // InternalModel2Blockly.g:2449:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalModel2Blockly.g:2450:4: (lv_key_0_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2450:4: (lv_key_0_0= RULE_ID )
            // InternalModel2Blockly.g:2451:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_key_0_0, grammarAccess.getIntOptionAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIntOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,32,FOLLOW_42); 

            			newLeafNode(otherlv_1, grammarAccess.getIntOptionAccess().getColonKeyword_1());
            		
            // InternalModel2Blockly.g:2471:3: ( (lv_value_2_0= RULE_INT ) )
            // InternalModel2Blockly.g:2472:4: (lv_value_2_0= RULE_INT )
            {
            // InternalModel2Blockly.g:2472:4: (lv_value_2_0= RULE_INT )
            // InternalModel2Blockly.g:2473:5: lv_value_2_0= RULE_INT
            {
            lv_value_2_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_value_2_0, grammarAccess.getIntOptionAccess().getValueINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIntOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIntOption"


    // $ANTLR start "entryRuleBoolOption"
    // InternalModel2Blockly.g:2493:1: entryRuleBoolOption returns [EObject current=null] : iv_ruleBoolOption= ruleBoolOption EOF ;
    public final EObject entryRuleBoolOption() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBoolOption = null;


        try {
            // InternalModel2Blockly.g:2493:51: (iv_ruleBoolOption= ruleBoolOption EOF )
            // InternalModel2Blockly.g:2494:2: iv_ruleBoolOption= ruleBoolOption EOF
            {
             newCompositeNode(grammarAccess.getBoolOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBoolOption=ruleBoolOption();

            state._fsp--;

             current =iv_ruleBoolOption; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBoolOption"


    // $ANTLR start "ruleBoolOption"
    // InternalModel2Blockly.g:2500:1: ruleBoolOption returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= ruleBoolVal ) ) ) ;
    public final EObject ruleBoolOption() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Enumerator lv_value_2_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:2506:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= ruleBoolVal ) ) ) )
            // InternalModel2Blockly.g:2507:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= ruleBoolVal ) ) )
            {
            // InternalModel2Blockly.g:2507:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= ruleBoolVal ) ) )
            // InternalModel2Blockly.g:2508:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= ruleBoolVal ) )
            {
            // InternalModel2Blockly.g:2508:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalModel2Blockly.g:2509:4: (lv_key_0_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2509:4: (lv_key_0_0= RULE_ID )
            // InternalModel2Blockly.g:2510:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_key_0_0, grammarAccess.getBoolOptionAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getBoolOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,32,FOLLOW_29); 

            			newLeafNode(otherlv_1, grammarAccess.getBoolOptionAccess().getColonKeyword_1());
            		
            // InternalModel2Blockly.g:2530:3: ( (lv_value_2_0= ruleBoolVal ) )
            // InternalModel2Blockly.g:2531:4: (lv_value_2_0= ruleBoolVal )
            {
            // InternalModel2Blockly.g:2531:4: (lv_value_2_0= ruleBoolVal )
            // InternalModel2Blockly.g:2532:5: lv_value_2_0= ruleBoolVal
            {

            					newCompositeNode(grammarAccess.getBoolOptionAccess().getValueBoolValEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_2_0=ruleBoolVal();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBoolOptionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_2_0,
            						"io.github.plortinus.model2blockly.Model2Blockly.BoolVal");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBoolOption"


    // $ANTLR start "entryRuleObjectOption"
    // InternalModel2Blockly.g:2553:1: entryRuleObjectOption returns [EObject current=null] : iv_ruleObjectOption= ruleObjectOption EOF ;
    public final EObject entryRuleObjectOption() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObjectOption = null;


        try {
            // InternalModel2Blockly.g:2553:53: (iv_ruleObjectOption= ruleObjectOption EOF )
            // InternalModel2Blockly.g:2554:2: iv_ruleObjectOption= ruleObjectOption EOF
            {
             newCompositeNode(grammarAccess.getObjectOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleObjectOption=ruleObjectOption();

            state._fsp--;

             current =iv_ruleObjectOption; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleObjectOption"


    // $ANTLR start "ruleObjectOption"
    // InternalModel2Blockly.g:2560:1: ruleObjectOption returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' otherlv_2= '{' ( (lv_entries_3_0= ruleWorkspaceOption ) )* otherlv_4= '}' ) ;
    public final EObject ruleObjectOption() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_entries_3_0 = null;



        	enterRule();

        try {
            // InternalModel2Blockly.g:2566:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' otherlv_2= '{' ( (lv_entries_3_0= ruleWorkspaceOption ) )* otherlv_4= '}' ) )
            // InternalModel2Blockly.g:2567:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' otherlv_2= '{' ( (lv_entries_3_0= ruleWorkspaceOption ) )* otherlv_4= '}' )
            {
            // InternalModel2Blockly.g:2567:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' otherlv_2= '{' ( (lv_entries_3_0= ruleWorkspaceOption ) )* otherlv_4= '}' )
            // InternalModel2Blockly.g:2568:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' otherlv_2= '{' ( (lv_entries_3_0= ruleWorkspaceOption ) )* otherlv_4= '}'
            {
            // InternalModel2Blockly.g:2568:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalModel2Blockly.g:2569:4: (lv_key_0_0= RULE_ID )
            {
            // InternalModel2Blockly.g:2569:4: (lv_key_0_0= RULE_ID )
            // InternalModel2Blockly.g:2570:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_34); 

            					newLeafNode(lv_key_0_0, grammarAccess.getObjectOptionAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getObjectOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,32,FOLLOW_32); 

            			newLeafNode(otherlv_1, grammarAccess.getObjectOptionAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,18,FOLLOW_68); 

            			newLeafNode(otherlv_2, grammarAccess.getObjectOptionAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalModel2Blockly.g:2594:3: ( (lv_entries_3_0= ruleWorkspaceOption ) )*
            loop62:
            do {
                int alt62=2;
                int LA62_0 = input.LA(1);

                if ( (LA62_0==RULE_ID) ) {
                    alt62=1;
                }


                switch (alt62) {
            	case 1 :
            	    // InternalModel2Blockly.g:2595:4: (lv_entries_3_0= ruleWorkspaceOption )
            	    {
            	    // InternalModel2Blockly.g:2595:4: (lv_entries_3_0= ruleWorkspaceOption )
            	    // InternalModel2Blockly.g:2596:5: lv_entries_3_0= ruleWorkspaceOption
            	    {

            	    					newCompositeNode(grammarAccess.getObjectOptionAccess().getEntriesWorkspaceOptionParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_68);
            	    lv_entries_3_0=ruleWorkspaceOption();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getObjectOptionRule());
            	    					}
            	    					add(
            	    						current,
            	    						"entries",
            	    						lv_entries_3_0,
            	    						"io.github.plortinus.model2blockly.Model2Blockly.WorkspaceOption");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop62;
                }
            } while (true);

            otherlv_4=(Token)match(input,19,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getObjectOptionAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleObjectOption"


    // $ANTLR start "entryRuleColourValue"
    // InternalModel2Blockly.g:2621:1: entryRuleColourValue returns [String current=null] : iv_ruleColourValue= ruleColourValue EOF ;
    public final String entryRuleColourValue() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleColourValue = null;


        try {
            // InternalModel2Blockly.g:2621:51: (iv_ruleColourValue= ruleColourValue EOF )
            // InternalModel2Blockly.g:2622:2: iv_ruleColourValue= ruleColourValue EOF
            {
             newCompositeNode(grammarAccess.getColourValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColourValue=ruleColourValue();

            state._fsp--;

             current =iv_ruleColourValue.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleColourValue"


    // $ANTLR start "ruleColourValue"
    // InternalModel2Blockly.g:2628:1: ruleColourValue returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_INT_0= RULE_INT | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleColourValue() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_INT_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2634:2: ( (this_INT_0= RULE_INT | this_ID_1= RULE_ID ) )
            // InternalModel2Blockly.g:2635:2: (this_INT_0= RULE_INT | this_ID_1= RULE_ID )
            {
            // InternalModel2Blockly.g:2635:2: (this_INT_0= RULE_INT | this_ID_1= RULE_ID )
            int alt63=2;
            int LA63_0 = input.LA(1);

            if ( (LA63_0==RULE_INT) ) {
                alt63=1;
            }
            else if ( (LA63_0==RULE_ID) ) {
                alt63=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 63, 0, input);

                throw nvae;
            }
            switch (alt63) {
                case 1 :
                    // InternalModel2Blockly.g:2636:3: this_INT_0= RULE_INT
                    {
                    this_INT_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    			current.merge(this_INT_0);
                    		

                    			newLeafNode(this_INT_0, grammarAccess.getColourValueAccess().getINTTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2644:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getColourValueAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColourValue"


    // $ANTLR start "ruleUiWidget"
    // InternalModel2Blockly.g:2655:1: ruleUiWidget returns [Enumerator current=null] : ( (enumLiteral_0= 'text' ) | (enumLiteral_1= 'textarea' ) | (enumLiteral_2= 'number' ) | (enumLiteral_3= 'slider' ) | (enumLiteral_4= 'switch' ) | (enumLiteral_5= 'checkbox' ) | (enumLiteral_6= 'select' ) | (enumLiteral_7= 'radio' ) | (enumLiteral_8= 'color' ) | (enumLiteral_9= 'angle' ) | (enumLiteral_10= 'image' ) | (enumLiteral_11= 'reference-select' ) | (enumLiteral_12= 'slot' ) | (enumLiteral_13= 'expression-slot' ) ) ;
    public final Enumerator ruleUiWidget() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;
        Token enumLiteral_9=null;
        Token enumLiteral_10=null;
        Token enumLiteral_11=null;
        Token enumLiteral_12=null;
        Token enumLiteral_13=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2661:2: ( ( (enumLiteral_0= 'text' ) | (enumLiteral_1= 'textarea' ) | (enumLiteral_2= 'number' ) | (enumLiteral_3= 'slider' ) | (enumLiteral_4= 'switch' ) | (enumLiteral_5= 'checkbox' ) | (enumLiteral_6= 'select' ) | (enumLiteral_7= 'radio' ) | (enumLiteral_8= 'color' ) | (enumLiteral_9= 'angle' ) | (enumLiteral_10= 'image' ) | (enumLiteral_11= 'reference-select' ) | (enumLiteral_12= 'slot' ) | (enumLiteral_13= 'expression-slot' ) ) )
            // InternalModel2Blockly.g:2662:2: ( (enumLiteral_0= 'text' ) | (enumLiteral_1= 'textarea' ) | (enumLiteral_2= 'number' ) | (enumLiteral_3= 'slider' ) | (enumLiteral_4= 'switch' ) | (enumLiteral_5= 'checkbox' ) | (enumLiteral_6= 'select' ) | (enumLiteral_7= 'radio' ) | (enumLiteral_8= 'color' ) | (enumLiteral_9= 'angle' ) | (enumLiteral_10= 'image' ) | (enumLiteral_11= 'reference-select' ) | (enumLiteral_12= 'slot' ) | (enumLiteral_13= 'expression-slot' ) )
            {
            // InternalModel2Blockly.g:2662:2: ( (enumLiteral_0= 'text' ) | (enumLiteral_1= 'textarea' ) | (enumLiteral_2= 'number' ) | (enumLiteral_3= 'slider' ) | (enumLiteral_4= 'switch' ) | (enumLiteral_5= 'checkbox' ) | (enumLiteral_6= 'select' ) | (enumLiteral_7= 'radio' ) | (enumLiteral_8= 'color' ) | (enumLiteral_9= 'angle' ) | (enumLiteral_10= 'image' ) | (enumLiteral_11= 'reference-select' ) | (enumLiteral_12= 'slot' ) | (enumLiteral_13= 'expression-slot' ) )
            int alt64=14;
            switch ( input.LA(1) ) {
            case 74:
                {
                alt64=1;
                }
                break;
            case 75:
                {
                alt64=2;
                }
                break;
            case 76:
                {
                alt64=3;
                }
                break;
            case 77:
                {
                alt64=4;
                }
                break;
            case 78:
                {
                alt64=5;
                }
                break;
            case 79:
                {
                alt64=6;
                }
                break;
            case 80:
                {
                alt64=7;
                }
                break;
            case 81:
                {
                alt64=8;
                }
                break;
            case 82:
                {
                alt64=9;
                }
                break;
            case 83:
                {
                alt64=10;
                }
                break;
            case 84:
                {
                alt64=11;
                }
                break;
            case 85:
                {
                alt64=12;
                }
                break;
            case 86:
                {
                alt64=13;
                }
                break;
            case 87:
                {
                alt64=14;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 64, 0, input);

                throw nvae;
            }

            switch (alt64) {
                case 1 :
                    // InternalModel2Blockly.g:2663:3: (enumLiteral_0= 'text' )
                    {
                    // InternalModel2Blockly.g:2663:3: (enumLiteral_0= 'text' )
                    // InternalModel2Blockly.g:2664:4: enumLiteral_0= 'text'
                    {
                    enumLiteral_0=(Token)match(input,74,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getTEXTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getUiWidgetAccess().getTEXTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2671:3: (enumLiteral_1= 'textarea' )
                    {
                    // InternalModel2Blockly.g:2671:3: (enumLiteral_1= 'textarea' )
                    // InternalModel2Blockly.g:2672:4: enumLiteral_1= 'textarea'
                    {
                    enumLiteral_1=(Token)match(input,75,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getTEXTAREAEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getUiWidgetAccess().getTEXTAREAEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:2679:3: (enumLiteral_2= 'number' )
                    {
                    // InternalModel2Blockly.g:2679:3: (enumLiteral_2= 'number' )
                    // InternalModel2Blockly.g:2680:4: enumLiteral_2= 'number'
                    {
                    enumLiteral_2=(Token)match(input,76,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getNUMBEREnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getUiWidgetAccess().getNUMBEREnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:2687:3: (enumLiteral_3= 'slider' )
                    {
                    // InternalModel2Blockly.g:2687:3: (enumLiteral_3= 'slider' )
                    // InternalModel2Blockly.g:2688:4: enumLiteral_3= 'slider'
                    {
                    enumLiteral_3=(Token)match(input,77,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getSLIDEREnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getUiWidgetAccess().getSLIDEREnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalModel2Blockly.g:2695:3: (enumLiteral_4= 'switch' )
                    {
                    // InternalModel2Blockly.g:2695:3: (enumLiteral_4= 'switch' )
                    // InternalModel2Blockly.g:2696:4: enumLiteral_4= 'switch'
                    {
                    enumLiteral_4=(Token)match(input,78,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getSWITCHEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getUiWidgetAccess().getSWITCHEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalModel2Blockly.g:2703:3: (enumLiteral_5= 'checkbox' )
                    {
                    // InternalModel2Blockly.g:2703:3: (enumLiteral_5= 'checkbox' )
                    // InternalModel2Blockly.g:2704:4: enumLiteral_5= 'checkbox'
                    {
                    enumLiteral_5=(Token)match(input,79,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getCHECKBOXEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getUiWidgetAccess().getCHECKBOXEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalModel2Blockly.g:2711:3: (enumLiteral_6= 'select' )
                    {
                    // InternalModel2Blockly.g:2711:3: (enumLiteral_6= 'select' )
                    // InternalModel2Blockly.g:2712:4: enumLiteral_6= 'select'
                    {
                    enumLiteral_6=(Token)match(input,80,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getSELECTEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getUiWidgetAccess().getSELECTEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalModel2Blockly.g:2719:3: (enumLiteral_7= 'radio' )
                    {
                    // InternalModel2Blockly.g:2719:3: (enumLiteral_7= 'radio' )
                    // InternalModel2Blockly.g:2720:4: enumLiteral_7= 'radio'
                    {
                    enumLiteral_7=(Token)match(input,81,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getRADIOEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getUiWidgetAccess().getRADIOEnumLiteralDeclaration_7());
                    			

                    }


                    }
                    break;
                case 9 :
                    // InternalModel2Blockly.g:2727:3: (enumLiteral_8= 'color' )
                    {
                    // InternalModel2Blockly.g:2727:3: (enumLiteral_8= 'color' )
                    // InternalModel2Blockly.g:2728:4: enumLiteral_8= 'color'
                    {
                    enumLiteral_8=(Token)match(input,82,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getCOLOREnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_8, grammarAccess.getUiWidgetAccess().getCOLOREnumLiteralDeclaration_8());
                    			

                    }


                    }
                    break;
                case 10 :
                    // InternalModel2Blockly.g:2735:3: (enumLiteral_9= 'angle' )
                    {
                    // InternalModel2Blockly.g:2735:3: (enumLiteral_9= 'angle' )
                    // InternalModel2Blockly.g:2736:4: enumLiteral_9= 'angle'
                    {
                    enumLiteral_9=(Token)match(input,83,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getANGLEEnumLiteralDeclaration_9().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_9, grammarAccess.getUiWidgetAccess().getANGLEEnumLiteralDeclaration_9());
                    			

                    }


                    }
                    break;
                case 11 :
                    // InternalModel2Blockly.g:2743:3: (enumLiteral_10= 'image' )
                    {
                    // InternalModel2Blockly.g:2743:3: (enumLiteral_10= 'image' )
                    // InternalModel2Blockly.g:2744:4: enumLiteral_10= 'image'
                    {
                    enumLiteral_10=(Token)match(input,84,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getIMAGEEnumLiteralDeclaration_10().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_10, grammarAccess.getUiWidgetAccess().getIMAGEEnumLiteralDeclaration_10());
                    			

                    }


                    }
                    break;
                case 12 :
                    // InternalModel2Blockly.g:2751:3: (enumLiteral_11= 'reference-select' )
                    {
                    // InternalModel2Blockly.g:2751:3: (enumLiteral_11= 'reference-select' )
                    // InternalModel2Blockly.g:2752:4: enumLiteral_11= 'reference-select'
                    {
                    enumLiteral_11=(Token)match(input,85,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getREFERENCE_SELECTEnumLiteralDeclaration_11().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_11, grammarAccess.getUiWidgetAccess().getREFERENCE_SELECTEnumLiteralDeclaration_11());
                    			

                    }


                    }
                    break;
                case 13 :
                    // InternalModel2Blockly.g:2759:3: (enumLiteral_12= 'slot' )
                    {
                    // InternalModel2Blockly.g:2759:3: (enumLiteral_12= 'slot' )
                    // InternalModel2Blockly.g:2760:4: enumLiteral_12= 'slot'
                    {
                    enumLiteral_12=(Token)match(input,86,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getSLOTEnumLiteralDeclaration_12().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_12, grammarAccess.getUiWidgetAccess().getSLOTEnumLiteralDeclaration_12());
                    			

                    }


                    }
                    break;
                case 14 :
                    // InternalModel2Blockly.g:2767:3: (enumLiteral_13= 'expression-slot' )
                    {
                    // InternalModel2Blockly.g:2767:3: (enumLiteral_13= 'expression-slot' )
                    // InternalModel2Blockly.g:2768:4: enumLiteral_13= 'expression-slot'
                    {
                    enumLiteral_13=(Token)match(input,87,FOLLOW_2); 

                    				current = grammarAccess.getUiWidgetAccess().getEXPRESSION_SLOTEnumLiteralDeclaration_13().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_13, grammarAccess.getUiWidgetAccess().getEXPRESSION_SLOTEnumLiteralDeclaration_13());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUiWidget"


    // $ANTLR start "ruleUiVariant"
    // InternalModel2Blockly.g:2778:1: ruleUiVariant returns [Enumerator current=null] : ( (enumLiteral_0= 'default' ) | (enumLiteral_1= 'compact' ) | (enumLiteral_2= 'prominent' ) ) ;
    public final Enumerator ruleUiVariant() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2784:2: ( ( (enumLiteral_0= 'default' ) | (enumLiteral_1= 'compact' ) | (enumLiteral_2= 'prominent' ) ) )
            // InternalModel2Blockly.g:2785:2: ( (enumLiteral_0= 'default' ) | (enumLiteral_1= 'compact' ) | (enumLiteral_2= 'prominent' ) )
            {
            // InternalModel2Blockly.g:2785:2: ( (enumLiteral_0= 'default' ) | (enumLiteral_1= 'compact' ) | (enumLiteral_2= 'prominent' ) )
            int alt65=3;
            switch ( input.LA(1) ) {
            case 33:
                {
                alt65=1;
                }
                break;
            case 88:
                {
                alt65=2;
                }
                break;
            case 89:
                {
                alt65=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 65, 0, input);

                throw nvae;
            }

            switch (alt65) {
                case 1 :
                    // InternalModel2Blockly.g:2786:3: (enumLiteral_0= 'default' )
                    {
                    // InternalModel2Blockly.g:2786:3: (enumLiteral_0= 'default' )
                    // InternalModel2Blockly.g:2787:4: enumLiteral_0= 'default'
                    {
                    enumLiteral_0=(Token)match(input,33,FOLLOW_2); 

                    				current = grammarAccess.getUiVariantAccess().getDEFAULTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getUiVariantAccess().getDEFAULTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2794:3: (enumLiteral_1= 'compact' )
                    {
                    // InternalModel2Blockly.g:2794:3: (enumLiteral_1= 'compact' )
                    // InternalModel2Blockly.g:2795:4: enumLiteral_1= 'compact'
                    {
                    enumLiteral_1=(Token)match(input,88,FOLLOW_2); 

                    				current = grammarAccess.getUiVariantAccess().getCOMPACTEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getUiVariantAccess().getCOMPACTEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:2802:3: (enumLiteral_2= 'prominent' )
                    {
                    // InternalModel2Blockly.g:2802:3: (enumLiteral_2= 'prominent' )
                    // InternalModel2Blockly.g:2803:4: enumLiteral_2= 'prominent'
                    {
                    enumLiteral_2=(Token)match(input,89,FOLLOW_2); 

                    				current = grammarAccess.getUiVariantAccess().getPROMINENTEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getUiVariantAccess().getPROMINENTEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUiVariant"


    // $ANTLR start "ruleSimpleTypeName"
    // InternalModel2Blockly.g:2813:1: ruleSimpleTypeName returns [Enumerator current=null] : ( (enumLiteral_0= 'string' ) | (enumLiteral_1= 'int' ) | (enumLiteral_2= 'boolean' ) | (enumLiteral_3= 'float' ) | (enumLiteral_4= 'colour' ) | (enumLiteral_5= 'angle' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'label' ) ) ;
    public final Enumerator ruleSimpleTypeName() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2819:2: ( ( (enumLiteral_0= 'string' ) | (enumLiteral_1= 'int' ) | (enumLiteral_2= 'boolean' ) | (enumLiteral_3= 'float' ) | (enumLiteral_4= 'colour' ) | (enumLiteral_5= 'angle' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'label' ) ) )
            // InternalModel2Blockly.g:2820:2: ( (enumLiteral_0= 'string' ) | (enumLiteral_1= 'int' ) | (enumLiteral_2= 'boolean' ) | (enumLiteral_3= 'float' ) | (enumLiteral_4= 'colour' ) | (enumLiteral_5= 'angle' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'label' ) )
            {
            // InternalModel2Blockly.g:2820:2: ( (enumLiteral_0= 'string' ) | (enumLiteral_1= 'int' ) | (enumLiteral_2= 'boolean' ) | (enumLiteral_3= 'float' ) | (enumLiteral_4= 'colour' ) | (enumLiteral_5= 'angle' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'label' ) )
            int alt66=8;
            switch ( input.LA(1) ) {
            case 90:
                {
                alt66=1;
                }
                break;
            case 91:
                {
                alt66=2;
                }
                break;
            case 92:
                {
                alt66=3;
                }
                break;
            case 93:
                {
                alt66=4;
                }
                break;
            case 17:
                {
                alt66=5;
                }
                break;
            case 83:
                {
                alt66=6;
                }
                break;
            case 84:
                {
                alt66=7;
                }
                break;
            case 16:
                {
                alt66=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 66, 0, input);

                throw nvae;
            }

            switch (alt66) {
                case 1 :
                    // InternalModel2Blockly.g:2821:3: (enumLiteral_0= 'string' )
                    {
                    // InternalModel2Blockly.g:2821:3: (enumLiteral_0= 'string' )
                    // InternalModel2Blockly.g:2822:4: enumLiteral_0= 'string'
                    {
                    enumLiteral_0=(Token)match(input,90,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getStringEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSimpleTypeNameAccess().getStringEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2829:3: (enumLiteral_1= 'int' )
                    {
                    // InternalModel2Blockly.g:2829:3: (enumLiteral_1= 'int' )
                    // InternalModel2Blockly.g:2830:4: enumLiteral_1= 'int'
                    {
                    enumLiteral_1=(Token)match(input,91,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getIntEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSimpleTypeNameAccess().getIntEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:2837:3: (enumLiteral_2= 'boolean' )
                    {
                    // InternalModel2Blockly.g:2837:3: (enumLiteral_2= 'boolean' )
                    // InternalModel2Blockly.g:2838:4: enumLiteral_2= 'boolean'
                    {
                    enumLiteral_2=(Token)match(input,92,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getBooleanEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSimpleTypeNameAccess().getBooleanEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:2845:3: (enumLiteral_3= 'float' )
                    {
                    // InternalModel2Blockly.g:2845:3: (enumLiteral_3= 'float' )
                    // InternalModel2Blockly.g:2846:4: enumLiteral_3= 'float'
                    {
                    enumLiteral_3=(Token)match(input,93,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getFloatEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getSimpleTypeNameAccess().getFloatEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalModel2Blockly.g:2853:3: (enumLiteral_4= 'colour' )
                    {
                    // InternalModel2Blockly.g:2853:3: (enumLiteral_4= 'colour' )
                    // InternalModel2Blockly.g:2854:4: enumLiteral_4= 'colour'
                    {
                    enumLiteral_4=(Token)match(input,17,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getColourEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getSimpleTypeNameAccess().getColourEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalModel2Blockly.g:2861:3: (enumLiteral_5= 'angle' )
                    {
                    // InternalModel2Blockly.g:2861:3: (enumLiteral_5= 'angle' )
                    // InternalModel2Blockly.g:2862:4: enumLiteral_5= 'angle'
                    {
                    enumLiteral_5=(Token)match(input,83,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getAngleEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getSimpleTypeNameAccess().getAngleEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalModel2Blockly.g:2869:3: (enumLiteral_6= 'image' )
                    {
                    // InternalModel2Blockly.g:2869:3: (enumLiteral_6= 'image' )
                    // InternalModel2Blockly.g:2870:4: enumLiteral_6= 'image'
                    {
                    enumLiteral_6=(Token)match(input,84,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getImageEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getSimpleTypeNameAccess().getImageEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalModel2Blockly.g:2877:3: (enumLiteral_7= 'label' )
                    {
                    // InternalModel2Blockly.g:2877:3: (enumLiteral_7= 'label' )
                    // InternalModel2Blockly.g:2878:4: enumLiteral_7= 'label'
                    {
                    enumLiteral_7=(Token)match(input,16,FOLLOW_2); 

                    				current = grammarAccess.getSimpleTypeNameAccess().getLabelEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getSimpleTypeNameAccess().getLabelEnumLiteralDeclaration_7());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimpleTypeName"


    // $ANTLR start "ruleValidationKind"
    // InternalModel2Blockly.g:2888:1: ruleValidationKind returns [Enumerator current=null] : ( (enumLiteral_0= 'expression' ) | (enumLiteral_1= 'condition' ) | (enumLiteral_2= 'js' ) | (enumLiteral_3= 'ocl' ) ) ;
    public final Enumerator ruleValidationKind() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2894:2: ( ( (enumLiteral_0= 'expression' ) | (enumLiteral_1= 'condition' ) | (enumLiteral_2= 'js' ) | (enumLiteral_3= 'ocl' ) ) )
            // InternalModel2Blockly.g:2895:2: ( (enumLiteral_0= 'expression' ) | (enumLiteral_1= 'condition' ) | (enumLiteral_2= 'js' ) | (enumLiteral_3= 'ocl' ) )
            {
            // InternalModel2Blockly.g:2895:2: ( (enumLiteral_0= 'expression' ) | (enumLiteral_1= 'condition' ) | (enumLiteral_2= 'js' ) | (enumLiteral_3= 'ocl' ) )
            int alt67=4;
            switch ( input.LA(1) ) {
            case 94:
                {
                alt67=1;
                }
                break;
            case 95:
                {
                alt67=2;
                }
                break;
            case 96:
                {
                alt67=3;
                }
                break;
            case 97:
                {
                alt67=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 67, 0, input);

                throw nvae;
            }

            switch (alt67) {
                case 1 :
                    // InternalModel2Blockly.g:2896:3: (enumLiteral_0= 'expression' )
                    {
                    // InternalModel2Blockly.g:2896:3: (enumLiteral_0= 'expression' )
                    // InternalModel2Blockly.g:2897:4: enumLiteral_0= 'expression'
                    {
                    enumLiteral_0=(Token)match(input,94,FOLLOW_2); 

                    				current = grammarAccess.getValidationKindAccess().getEXPRESSIONEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getValidationKindAccess().getEXPRESSIONEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2904:3: (enumLiteral_1= 'condition' )
                    {
                    // InternalModel2Blockly.g:2904:3: (enumLiteral_1= 'condition' )
                    // InternalModel2Blockly.g:2905:4: enumLiteral_1= 'condition'
                    {
                    enumLiteral_1=(Token)match(input,95,FOLLOW_2); 

                    				current = grammarAccess.getValidationKindAccess().getCONDITIONEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getValidationKindAccess().getCONDITIONEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:2912:3: (enumLiteral_2= 'js' )
                    {
                    // InternalModel2Blockly.g:2912:3: (enumLiteral_2= 'js' )
                    // InternalModel2Blockly.g:2913:4: enumLiteral_2= 'js'
                    {
                    enumLiteral_2=(Token)match(input,96,FOLLOW_2); 

                    				current = grammarAccess.getValidationKindAccess().getJSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getValidationKindAccess().getJSEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:2920:3: (enumLiteral_3= 'ocl' )
                    {
                    // InternalModel2Blockly.g:2920:3: (enumLiteral_3= 'ocl' )
                    // InternalModel2Blockly.g:2921:4: enumLiteral_3= 'ocl'
                    {
                    enumLiteral_3=(Token)match(input,97,FOLLOW_2); 

                    				current = grammarAccess.getValidationKindAccess().getOCLEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getValidationKindAccess().getOCLEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValidationKind"


    // $ANTLR start "ruleBoolVal"
    // InternalModel2Blockly.g:2931:1: ruleBoolVal returns [Enumerator current=null] : ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) ) ;
    public final Enumerator ruleBoolVal() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalModel2Blockly.g:2937:2: ( ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) ) )
            // InternalModel2Blockly.g:2938:2: ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) )
            {
            // InternalModel2Blockly.g:2938:2: ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) )
            int alt68=2;
            int LA68_0 = input.LA(1);

            if ( (LA68_0==98) ) {
                alt68=1;
            }
            else if ( (LA68_0==99) ) {
                alt68=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 68, 0, input);

                throw nvae;
            }
            switch (alt68) {
                case 1 :
                    // InternalModel2Blockly.g:2939:3: (enumLiteral_0= 'true' )
                    {
                    // InternalModel2Blockly.g:2939:3: (enumLiteral_0= 'true' )
                    // InternalModel2Blockly.g:2940:4: enumLiteral_0= 'true'
                    {
                    enumLiteral_0=(Token)match(input,98,FOLLOW_2); 

                    				current = grammarAccess.getBoolValAccess().getTRUEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getBoolValAccess().getTRUEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:2947:3: (enumLiteral_1= 'false' )
                    {
                    // InternalModel2Blockly.g:2947:3: (enumLiteral_1= 'false' )
                    // InternalModel2Blockly.g:2948:4: enumLiteral_1= 'false'
                    {
                    enumLiteral_1=(Token)match(input,99,FOLLOW_2); 

                    				current = grammarAccess.getBoolValAccess().getFALSEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getBoolValAccess().getFALSEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBoolVal"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000B0F002L,0x0000000000000288L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000B0E002L,0x0000000000000288L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000B0C002L,0x0000000000000288L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000B08002L,0x0000000000000288L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000B08002L,0x0000000000000088L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000B00002L,0x0000000000000088L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000088L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000080L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000070002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000060002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000050L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000040002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000088000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000A00000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000C00000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x000000007F078000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x000000007E078000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x000000007E070000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x000000007E050000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x000000007E040000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x000000007C040000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000078040000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000070040000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000000L,0x0000000C00000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000060040000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000040040000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0014400080080000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000030000L,0x000000003C180001L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0xFFC0BFFE00000002L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0xFFC03FFE00000002L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0xFFC03FFC00000002L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0xFFC03FF800000002L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0xFFC03FF000000002L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0xFFC03FE000000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0xFFC03FC000000002L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0xFFC03F8000000002L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0xFFC03F0000000002L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0xFFC03E0000000002L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0xFFC03C0000000002L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0xFFC0380000000002L});
    public static final BitSet FOLLOW_49 = new BitSet(new long[]{0xFFC0300000000002L});
    public static final BitSet FOLLOW_50 = new BitSet(new long[]{0xFFC0200000000002L});
    public static final BitSet FOLLOW_51 = new BitSet(new long[]{0xFFC0000000000002L});
    public static final BitSet FOLLOW_52 = new BitSet(new long[]{0xFFC0800000000002L});
    public static final BitSet FOLLOW_53 = new BitSet(new long[]{0x0001000000000000L});
    public static final BitSet FOLLOW_54 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_55 = new BitSet(new long[]{0xFFC8BD0000000002L});
    public static final BitSet FOLLOW_56 = new BitSet(new long[]{0xFFC83D0000000002L});
    public static final BitSet FOLLOW_57 = new BitSet(new long[]{0xFFC03D0000000002L});
    public static final BitSet FOLLOW_58 = new BitSet(new long[]{0xFFE0000000000002L});
    public static final BitSet FOLLOW_59 = new BitSet(new long[]{0x0000000000000000L,0x0000000000FFFC00L});
    public static final BitSet FOLLOW_60 = new BitSet(new long[]{0x0000000200000000L,0x0000000003000000L});
    public static final BitSet FOLLOW_61 = new BitSet(new long[]{0x0000000000080000L,0x0000000000000002L});
    public static final BitSet FOLLOW_62 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000004L});
    public static final BitSet FOLLOW_63 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_64 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000020L});
    public static final BitSet FOLLOW_65 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000040L});
    public static final BitSet FOLLOW_66 = new BitSet(new long[]{0x0000000000000000L,0x00000003C0000000L});
    public static final BitSet FOLLOW_67 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000100L});
    public static final BitSet FOLLOW_68 = new BitSet(new long[]{0x0000000000080010L});

}
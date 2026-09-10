package io.github.plortinus.model2blockly.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import io.github.plortinus.model2blockly.services.Model2BlocklyGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalModel2BlocklyParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'text'", "'textarea'", "'number'", "'slider'", "'switch'", "'checkbox'", "'select'", "'radio'", "'color'", "'angle'", "'image'", "'reference-select'", "'slot'", "'expression-slot'", "'default'", "'compact'", "'prominent'", "'string'", "'int'", "'boolean'", "'float'", "'colour'", "'label'", "'expression'", "'condition'", "'js'", "'ocl'", "'true'", "'false'", "'domain'", "'codeLanguage'", "'codeFileExtension'", "'runtimeKind'", "'category'", "'{'", "'}'", "'class'", "'as'", "'extends'", "'message0'", "'tooltip'", "'helpUrl'", "'inputsInline'", "'code'", "'attribute'", "':'", "'min'", "'max'", "'src'", "'width'", "'height'", "'alt'", "'contains'", "'['", "'..'", "']'", "'reference'", "'opposite'", "'value'", "'shadow'", "'widget'", "'uiLabel'", "'help'", "'placeholder'", "'group'", "'order'", "'variant'", "'referenceLabelField'", "'enum'", "','", "'='", "'constraint'", "'on'", "'must'", "'follow'", "'validation'", "'errorMessage'", "'workspace'", "'abstract'", "'output'", "'inline'", "'required'", "'modelId'", "'unique'", "'nonUnique'", "'ordered'", "'unordered'", "'readonly'", "'hidden'"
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
    public static final int RULE_ID=5;
    public static final int RULE_INT=4;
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
    public static final int RULE_STRING=6;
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

    	public void setGrammarAccess(Model2BlocklyGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleDomainModel"
    // InternalModel2Blockly.g:53:1: entryRuleDomainModel : ruleDomainModel EOF ;
    public final void entryRuleDomainModel() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:54:1: ( ruleDomainModel EOF )
            // InternalModel2Blockly.g:55:1: ruleDomainModel EOF
            {
             before(grammarAccess.getDomainModelRule()); 
            pushFollow(FOLLOW_1);
            ruleDomainModel();

            state._fsp--;

             after(grammarAccess.getDomainModelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDomainModel"


    // $ANTLR start "ruleDomainModel"
    // InternalModel2Blockly.g:62:1: ruleDomainModel : ( ( rule__DomainModel__Group__0 ) ) ;
    public final void ruleDomainModel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:66:2: ( ( ( rule__DomainModel__Group__0 ) ) )
            // InternalModel2Blockly.g:67:2: ( ( rule__DomainModel__Group__0 ) )
            {
            // InternalModel2Blockly.g:67:2: ( ( rule__DomainModel__Group__0 ) )
            // InternalModel2Blockly.g:68:3: ( rule__DomainModel__Group__0 )
            {
             before(grammarAccess.getDomainModelAccess().getGroup()); 
            // InternalModel2Blockly.g:69:3: ( rule__DomainModel__Group__0 )
            // InternalModel2Blockly.g:69:4: rule__DomainModel__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDomainModelAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDomainModel"


    // $ANTLR start "entryRuleCategoryDef"
    // InternalModel2Blockly.g:78:1: entryRuleCategoryDef : ruleCategoryDef EOF ;
    public final void entryRuleCategoryDef() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:79:1: ( ruleCategoryDef EOF )
            // InternalModel2Blockly.g:80:1: ruleCategoryDef EOF
            {
             before(grammarAccess.getCategoryDefRule()); 
            pushFollow(FOLLOW_1);
            ruleCategoryDef();

            state._fsp--;

             after(grammarAccess.getCategoryDefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCategoryDef"


    // $ANTLR start "ruleCategoryDef"
    // InternalModel2Blockly.g:87:1: ruleCategoryDef : ( ( rule__CategoryDef__Group__0 ) ) ;
    public final void ruleCategoryDef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:91:2: ( ( ( rule__CategoryDef__Group__0 ) ) )
            // InternalModel2Blockly.g:92:2: ( ( rule__CategoryDef__Group__0 ) )
            {
            // InternalModel2Blockly.g:92:2: ( ( rule__CategoryDef__Group__0 ) )
            // InternalModel2Blockly.g:93:3: ( rule__CategoryDef__Group__0 )
            {
             before(grammarAccess.getCategoryDefAccess().getGroup()); 
            // InternalModel2Blockly.g:94:3: ( rule__CategoryDef__Group__0 )
            // InternalModel2Blockly.g:94:4: rule__CategoryDef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCategoryDefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCategoryDef"


    // $ANTLR start "entryRuleClassDef"
    // InternalModel2Blockly.g:103:1: entryRuleClassDef : ruleClassDef EOF ;
    public final void entryRuleClassDef() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:104:1: ( ruleClassDef EOF )
            // InternalModel2Blockly.g:105:1: ruleClassDef EOF
            {
             before(grammarAccess.getClassDefRule()); 
            pushFollow(FOLLOW_1);
            ruleClassDef();

            state._fsp--;

             after(grammarAccess.getClassDefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleClassDef"


    // $ANTLR start "ruleClassDef"
    // InternalModel2Blockly.g:112:1: ruleClassDef : ( ( rule__ClassDef__Group__0 ) ) ;
    public final void ruleClassDef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:116:2: ( ( ( rule__ClassDef__Group__0 ) ) )
            // InternalModel2Blockly.g:117:2: ( ( rule__ClassDef__Group__0 ) )
            {
            // InternalModel2Blockly.g:117:2: ( ( rule__ClassDef__Group__0 ) )
            // InternalModel2Blockly.g:118:3: ( rule__ClassDef__Group__0 )
            {
             before(grammarAccess.getClassDefAccess().getGroup()); 
            // InternalModel2Blockly.g:119:3: ( rule__ClassDef__Group__0 )
            // InternalModel2Blockly.g:119:4: rule__ClassDef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleClassDef"


    // $ANTLR start "entryRuleFeature"
    // InternalModel2Blockly.g:128:1: entryRuleFeature : ruleFeature EOF ;
    public final void entryRuleFeature() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:129:1: ( ruleFeature EOF )
            // InternalModel2Blockly.g:130:1: ruleFeature EOF
            {
             before(grammarAccess.getFeatureRule()); 
            pushFollow(FOLLOW_1);
            ruleFeature();

            state._fsp--;

             after(grammarAccess.getFeatureRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleFeature"


    // $ANTLR start "ruleFeature"
    // InternalModel2Blockly.g:137:1: ruleFeature : ( ( rule__Feature__Alternatives ) ) ;
    public final void ruleFeature() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:141:2: ( ( ( rule__Feature__Alternatives ) ) )
            // InternalModel2Blockly.g:142:2: ( ( rule__Feature__Alternatives ) )
            {
            // InternalModel2Blockly.g:142:2: ( ( rule__Feature__Alternatives ) )
            // InternalModel2Blockly.g:143:3: ( rule__Feature__Alternatives )
            {
             before(grammarAccess.getFeatureAccess().getAlternatives()); 
            // InternalModel2Blockly.g:144:3: ( rule__Feature__Alternatives )
            // InternalModel2Blockly.g:144:4: rule__Feature__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Feature__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getFeatureAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleFeature"


    // $ANTLR start "entryRuleAttribute"
    // InternalModel2Blockly.g:153:1: entryRuleAttribute : ruleAttribute EOF ;
    public final void entryRuleAttribute() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:154:1: ( ruleAttribute EOF )
            // InternalModel2Blockly.g:155:1: ruleAttribute EOF
            {
             before(grammarAccess.getAttributeRule()); 
            pushFollow(FOLLOW_1);
            ruleAttribute();

            state._fsp--;

             after(grammarAccess.getAttributeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAttribute"


    // $ANTLR start "ruleAttribute"
    // InternalModel2Blockly.g:162:1: ruleAttribute : ( ( rule__Attribute__Group__0 ) ) ;
    public final void ruleAttribute() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:166:2: ( ( ( rule__Attribute__Group__0 ) ) )
            // InternalModel2Blockly.g:167:2: ( ( rule__Attribute__Group__0 ) )
            {
            // InternalModel2Blockly.g:167:2: ( ( rule__Attribute__Group__0 ) )
            // InternalModel2Blockly.g:168:3: ( rule__Attribute__Group__0 )
            {
             before(grammarAccess.getAttributeAccess().getGroup()); 
            // InternalModel2Blockly.g:169:3: ( rule__Attribute__Group__0 )
            // InternalModel2Blockly.g:169:4: rule__Attribute__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAttribute"


    // $ANTLR start "entryRuleContainment"
    // InternalModel2Blockly.g:178:1: entryRuleContainment : ruleContainment EOF ;
    public final void entryRuleContainment() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:179:1: ( ruleContainment EOF )
            // InternalModel2Blockly.g:180:1: ruleContainment EOF
            {
             before(grammarAccess.getContainmentRule()); 
            pushFollow(FOLLOW_1);
            ruleContainment();

            state._fsp--;

             after(grammarAccess.getContainmentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleContainment"


    // $ANTLR start "ruleContainment"
    // InternalModel2Blockly.g:187:1: ruleContainment : ( ( rule__Containment__Group__0 ) ) ;
    public final void ruleContainment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:191:2: ( ( ( rule__Containment__Group__0 ) ) )
            // InternalModel2Blockly.g:192:2: ( ( rule__Containment__Group__0 ) )
            {
            // InternalModel2Blockly.g:192:2: ( ( rule__Containment__Group__0 ) )
            // InternalModel2Blockly.g:193:3: ( rule__Containment__Group__0 )
            {
             before(grammarAccess.getContainmentAccess().getGroup()); 
            // InternalModel2Blockly.g:194:3: ( rule__Containment__Group__0 )
            // InternalModel2Blockly.g:194:4: rule__Containment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Containment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getContainmentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleContainment"


    // $ANTLR start "entryRuleReference"
    // InternalModel2Blockly.g:203:1: entryRuleReference : ruleReference EOF ;
    public final void entryRuleReference() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:204:1: ( ruleReference EOF )
            // InternalModel2Blockly.g:205:1: ruleReference EOF
            {
             before(grammarAccess.getReferenceRule()); 
            pushFollow(FOLLOW_1);
            ruleReference();

            state._fsp--;

             after(grammarAccess.getReferenceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleReference"


    // $ANTLR start "ruleReference"
    // InternalModel2Blockly.g:212:1: ruleReference : ( ( rule__Reference__Group__0 ) ) ;
    public final void ruleReference() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:216:2: ( ( ( rule__Reference__Group__0 ) ) )
            // InternalModel2Blockly.g:217:2: ( ( rule__Reference__Group__0 ) )
            {
            // InternalModel2Blockly.g:217:2: ( ( rule__Reference__Group__0 ) )
            // InternalModel2Blockly.g:218:3: ( rule__Reference__Group__0 )
            {
             before(grammarAccess.getReferenceAccess().getGroup()); 
            // InternalModel2Blockly.g:219:3: ( rule__Reference__Group__0 )
            // InternalModel2Blockly.g:219:4: rule__Reference__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Reference__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getReferenceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleReference"


    // $ANTLR start "entryRuleValueInput"
    // InternalModel2Blockly.g:228:1: entryRuleValueInput : ruleValueInput EOF ;
    public final void entryRuleValueInput() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:229:1: ( ruleValueInput EOF )
            // InternalModel2Blockly.g:230:1: ruleValueInput EOF
            {
             before(grammarAccess.getValueInputRule()); 
            pushFollow(FOLLOW_1);
            ruleValueInput();

            state._fsp--;

             after(grammarAccess.getValueInputRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleValueInput"


    // $ANTLR start "ruleValueInput"
    // InternalModel2Blockly.g:237:1: ruleValueInput : ( ( rule__ValueInput__Group__0 ) ) ;
    public final void ruleValueInput() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:241:2: ( ( ( rule__ValueInput__Group__0 ) ) )
            // InternalModel2Blockly.g:242:2: ( ( rule__ValueInput__Group__0 ) )
            {
            // InternalModel2Blockly.g:242:2: ( ( rule__ValueInput__Group__0 ) )
            // InternalModel2Blockly.g:243:3: ( rule__ValueInput__Group__0 )
            {
             before(grammarAccess.getValueInputAccess().getGroup()); 
            // InternalModel2Blockly.g:244:3: ( rule__ValueInput__Group__0 )
            // InternalModel2Blockly.g:244:4: rule__ValueInput__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getValueInputAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleValueInput"


    // $ANTLR start "entryRuleCardinality"
    // InternalModel2Blockly.g:253:1: entryRuleCardinality : ruleCardinality EOF ;
    public final void entryRuleCardinality() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:254:1: ( ruleCardinality EOF )
            // InternalModel2Blockly.g:255:1: ruleCardinality EOF
            {
             before(grammarAccess.getCardinalityRule()); 
            pushFollow(FOLLOW_1);
            ruleCardinality();

            state._fsp--;

             after(grammarAccess.getCardinalityRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCardinality"


    // $ANTLR start "ruleCardinality"
    // InternalModel2Blockly.g:262:1: ruleCardinality : ( ( rule__Cardinality__Group__0 ) ) ;
    public final void ruleCardinality() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:266:2: ( ( ( rule__Cardinality__Group__0 ) ) )
            // InternalModel2Blockly.g:267:2: ( ( rule__Cardinality__Group__0 ) )
            {
            // InternalModel2Blockly.g:267:2: ( ( rule__Cardinality__Group__0 ) )
            // InternalModel2Blockly.g:268:3: ( rule__Cardinality__Group__0 )
            {
             before(grammarAccess.getCardinalityAccess().getGroup()); 
            // InternalModel2Blockly.g:269:3: ( rule__Cardinality__Group__0 )
            // InternalModel2Blockly.g:269:4: rule__Cardinality__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCardinalityAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCardinality"


    // $ANTLR start "entryRuleUiOptions"
    // InternalModel2Blockly.g:278:1: entryRuleUiOptions : ruleUiOptions EOF ;
    public final void entryRuleUiOptions() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:279:1: ( ruleUiOptions EOF )
            // InternalModel2Blockly.g:280:1: ruleUiOptions EOF
            {
             before(grammarAccess.getUiOptionsRule()); 
            pushFollow(FOLLOW_1);
            ruleUiOptions();

            state._fsp--;

             after(grammarAccess.getUiOptionsRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleUiOptions"


    // $ANTLR start "ruleUiOptions"
    // InternalModel2Blockly.g:287:1: ruleUiOptions : ( ( ( rule__UiOptions__Alternatives ) ) ( ( rule__UiOptions__Alternatives )* ) ) ;
    public final void ruleUiOptions() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:291:2: ( ( ( ( rule__UiOptions__Alternatives ) ) ( ( rule__UiOptions__Alternatives )* ) ) )
            // InternalModel2Blockly.g:292:2: ( ( ( rule__UiOptions__Alternatives ) ) ( ( rule__UiOptions__Alternatives )* ) )
            {
            // InternalModel2Blockly.g:292:2: ( ( ( rule__UiOptions__Alternatives ) ) ( ( rule__UiOptions__Alternatives )* ) )
            // InternalModel2Blockly.g:293:3: ( ( rule__UiOptions__Alternatives ) ) ( ( rule__UiOptions__Alternatives )* )
            {
            // InternalModel2Blockly.g:293:3: ( ( rule__UiOptions__Alternatives ) )
            // InternalModel2Blockly.g:294:4: ( rule__UiOptions__Alternatives )
            {
             before(grammarAccess.getUiOptionsAccess().getAlternatives()); 
            // InternalModel2Blockly.g:295:4: ( rule__UiOptions__Alternatives )
            // InternalModel2Blockly.g:295:5: rule__UiOptions__Alternatives
            {
            pushFollow(FOLLOW_3);
            rule__UiOptions__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getAlternatives()); 

            }

            // InternalModel2Blockly.g:298:3: ( ( rule__UiOptions__Alternatives )* )
            // InternalModel2Blockly.g:299:4: ( rule__UiOptions__Alternatives )*
            {
             before(grammarAccess.getUiOptionsAccess().getAlternatives()); 
            // InternalModel2Blockly.g:300:4: ( rule__UiOptions__Alternatives )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( ((LA1_0>=71 && LA1_0<=78)||(LA1_0>=98 && LA1_0<=99)) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalModel2Blockly.g:300:5: rule__UiOptions__Alternatives
            	    {
            	    pushFollow(FOLLOW_3);
            	    rule__UiOptions__Alternatives();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

             after(grammarAccess.getUiOptionsAccess().getAlternatives()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleUiOptions"


    // $ANTLR start "entryRuleAttributeType"
    // InternalModel2Blockly.g:310:1: entryRuleAttributeType : ruleAttributeType EOF ;
    public final void entryRuleAttributeType() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:311:1: ( ruleAttributeType EOF )
            // InternalModel2Blockly.g:312:1: ruleAttributeType EOF
            {
             before(grammarAccess.getAttributeTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleAttributeType();

            state._fsp--;

             after(grammarAccess.getAttributeTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAttributeType"


    // $ANTLR start "ruleAttributeType"
    // InternalModel2Blockly.g:319:1: ruleAttributeType : ( ( rule__AttributeType__Alternatives ) ) ;
    public final void ruleAttributeType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:323:2: ( ( ( rule__AttributeType__Alternatives ) ) )
            // InternalModel2Blockly.g:324:2: ( ( rule__AttributeType__Alternatives ) )
            {
            // InternalModel2Blockly.g:324:2: ( ( rule__AttributeType__Alternatives ) )
            // InternalModel2Blockly.g:325:3: ( rule__AttributeType__Alternatives )
            {
             before(grammarAccess.getAttributeTypeAccess().getAlternatives()); 
            // InternalModel2Blockly.g:326:3: ( rule__AttributeType__Alternatives )
            // InternalModel2Blockly.g:326:4: rule__AttributeType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__AttributeType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getAttributeTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAttributeType"


    // $ANTLR start "entryRuleSimpleType"
    // InternalModel2Blockly.g:335:1: entryRuleSimpleType : ruleSimpleType EOF ;
    public final void entryRuleSimpleType() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:336:1: ( ruleSimpleType EOF )
            // InternalModel2Blockly.g:337:1: ruleSimpleType EOF
            {
             before(grammarAccess.getSimpleTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleSimpleType();

            state._fsp--;

             after(grammarAccess.getSimpleTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSimpleType"


    // $ANTLR start "ruleSimpleType"
    // InternalModel2Blockly.g:344:1: ruleSimpleType : ( ( rule__SimpleType__TypeNameAssignment ) ) ;
    public final void ruleSimpleType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:348:2: ( ( ( rule__SimpleType__TypeNameAssignment ) ) )
            // InternalModel2Blockly.g:349:2: ( ( rule__SimpleType__TypeNameAssignment ) )
            {
            // InternalModel2Blockly.g:349:2: ( ( rule__SimpleType__TypeNameAssignment ) )
            // InternalModel2Blockly.g:350:3: ( rule__SimpleType__TypeNameAssignment )
            {
             before(grammarAccess.getSimpleTypeAccess().getTypeNameAssignment()); 
            // InternalModel2Blockly.g:351:3: ( rule__SimpleType__TypeNameAssignment )
            // InternalModel2Blockly.g:351:4: rule__SimpleType__TypeNameAssignment
            {
            pushFollow(FOLLOW_2);
            rule__SimpleType__TypeNameAssignment();

            state._fsp--;


            }

             after(grammarAccess.getSimpleTypeAccess().getTypeNameAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSimpleType"


    // $ANTLR start "entryRuleEnumType"
    // InternalModel2Blockly.g:360:1: entryRuleEnumType : ruleEnumType EOF ;
    public final void entryRuleEnumType() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:361:1: ( ruleEnumType EOF )
            // InternalModel2Blockly.g:362:1: ruleEnumType EOF
            {
             before(grammarAccess.getEnumTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleEnumType();

            state._fsp--;

             after(grammarAccess.getEnumTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEnumType"


    // $ANTLR start "ruleEnumType"
    // InternalModel2Blockly.g:369:1: ruleEnumType : ( ( rule__EnumType__Group__0 ) ) ;
    public final void ruleEnumType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:373:2: ( ( ( rule__EnumType__Group__0 ) ) )
            // InternalModel2Blockly.g:374:2: ( ( rule__EnumType__Group__0 ) )
            {
            // InternalModel2Blockly.g:374:2: ( ( rule__EnumType__Group__0 ) )
            // InternalModel2Blockly.g:375:3: ( rule__EnumType__Group__0 )
            {
             before(grammarAccess.getEnumTypeAccess().getGroup()); 
            // InternalModel2Blockly.g:376:3: ( rule__EnumType__Group__0 )
            // InternalModel2Blockly.g:376:4: rule__EnumType__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EnumType__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEnumTypeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEnumType"


    // $ANTLR start "entryRuleEnumLiteral"
    // InternalModel2Blockly.g:385:1: entryRuleEnumLiteral : ruleEnumLiteral EOF ;
    public final void entryRuleEnumLiteral() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:386:1: ( ruleEnumLiteral EOF )
            // InternalModel2Blockly.g:387:1: ruleEnumLiteral EOF
            {
             before(grammarAccess.getEnumLiteralRule()); 
            pushFollow(FOLLOW_1);
            ruleEnumLiteral();

            state._fsp--;

             after(grammarAccess.getEnumLiteralRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEnumLiteral"


    // $ANTLR start "ruleEnumLiteral"
    // InternalModel2Blockly.g:394:1: ruleEnumLiteral : ( ( rule__EnumLiteral__Group__0 ) ) ;
    public final void ruleEnumLiteral() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:398:2: ( ( ( rule__EnumLiteral__Group__0 ) ) )
            // InternalModel2Blockly.g:399:2: ( ( rule__EnumLiteral__Group__0 ) )
            {
            // InternalModel2Blockly.g:399:2: ( ( rule__EnumLiteral__Group__0 ) )
            // InternalModel2Blockly.g:400:3: ( rule__EnumLiteral__Group__0 )
            {
             before(grammarAccess.getEnumLiteralAccess().getGroup()); 
            // InternalModel2Blockly.g:401:3: ( rule__EnumLiteral__Group__0 )
            // InternalModel2Blockly.g:401:4: rule__EnumLiteral__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EnumLiteral__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEnumLiteralAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEnumLiteral"


    // $ANTLR start "entryRuleConstraintDef"
    // InternalModel2Blockly.g:410:1: entryRuleConstraintDef : ruleConstraintDef EOF ;
    public final void entryRuleConstraintDef() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:411:1: ( ruleConstraintDef EOF )
            // InternalModel2Blockly.g:412:1: ruleConstraintDef EOF
            {
             before(grammarAccess.getConstraintDefRule()); 
            pushFollow(FOLLOW_1);
            ruleConstraintDef();

            state._fsp--;

             after(grammarAccess.getConstraintDefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleConstraintDef"


    // $ANTLR start "ruleConstraintDef"
    // InternalModel2Blockly.g:419:1: ruleConstraintDef : ( ( rule__ConstraintDef__Group__0 ) ) ;
    public final void ruleConstraintDef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:423:2: ( ( ( rule__ConstraintDef__Group__0 ) ) )
            // InternalModel2Blockly.g:424:2: ( ( rule__ConstraintDef__Group__0 ) )
            {
            // InternalModel2Blockly.g:424:2: ( ( rule__ConstraintDef__Group__0 ) )
            // InternalModel2Blockly.g:425:3: ( rule__ConstraintDef__Group__0 )
            {
             before(grammarAccess.getConstraintDefAccess().getGroup()); 
            // InternalModel2Blockly.g:426:3: ( rule__ConstraintDef__Group__0 )
            // InternalModel2Blockly.g:426:4: rule__ConstraintDef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConstraintDefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConstraintDef"


    // $ANTLR start "entryRuleValidationDef"
    // InternalModel2Blockly.g:435:1: entryRuleValidationDef : ruleValidationDef EOF ;
    public final void entryRuleValidationDef() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:436:1: ( ruleValidationDef EOF )
            // InternalModel2Blockly.g:437:1: ruleValidationDef EOF
            {
             before(grammarAccess.getValidationDefRule()); 
            pushFollow(FOLLOW_1);
            ruleValidationDef();

            state._fsp--;

             after(grammarAccess.getValidationDefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleValidationDef"


    // $ANTLR start "ruleValidationDef"
    // InternalModel2Blockly.g:444:1: ruleValidationDef : ( ( rule__ValidationDef__Group__0 ) ) ;
    public final void ruleValidationDef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:448:2: ( ( ( rule__ValidationDef__Group__0 ) ) )
            // InternalModel2Blockly.g:449:2: ( ( rule__ValidationDef__Group__0 ) )
            {
            // InternalModel2Blockly.g:449:2: ( ( rule__ValidationDef__Group__0 ) )
            // InternalModel2Blockly.g:450:3: ( rule__ValidationDef__Group__0 )
            {
             before(grammarAccess.getValidationDefAccess().getGroup()); 
            // InternalModel2Blockly.g:451:3: ( rule__ValidationDef__Group__0 )
            // InternalModel2Blockly.g:451:4: rule__ValidationDef__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleValidationDef"


    // $ANTLR start "entryRuleWorkspaceConfig"
    // InternalModel2Blockly.g:460:1: entryRuleWorkspaceConfig : ruleWorkspaceConfig EOF ;
    public final void entryRuleWorkspaceConfig() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:461:1: ( ruleWorkspaceConfig EOF )
            // InternalModel2Blockly.g:462:1: ruleWorkspaceConfig EOF
            {
             before(grammarAccess.getWorkspaceConfigRule()); 
            pushFollow(FOLLOW_1);
            ruleWorkspaceConfig();

            state._fsp--;

             after(grammarAccess.getWorkspaceConfigRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWorkspaceConfig"


    // $ANTLR start "ruleWorkspaceConfig"
    // InternalModel2Blockly.g:469:1: ruleWorkspaceConfig : ( ( rule__WorkspaceConfig__Group__0 ) ) ;
    public final void ruleWorkspaceConfig() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:473:2: ( ( ( rule__WorkspaceConfig__Group__0 ) ) )
            // InternalModel2Blockly.g:474:2: ( ( rule__WorkspaceConfig__Group__0 ) )
            {
            // InternalModel2Blockly.g:474:2: ( ( rule__WorkspaceConfig__Group__0 ) )
            // InternalModel2Blockly.g:475:3: ( rule__WorkspaceConfig__Group__0 )
            {
             before(grammarAccess.getWorkspaceConfigAccess().getGroup()); 
            // InternalModel2Blockly.g:476:3: ( rule__WorkspaceConfig__Group__0 )
            // InternalModel2Blockly.g:476:4: rule__WorkspaceConfig__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__WorkspaceConfig__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getWorkspaceConfigAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWorkspaceConfig"


    // $ANTLR start "entryRuleWorkspaceOption"
    // InternalModel2Blockly.g:485:1: entryRuleWorkspaceOption : ruleWorkspaceOption EOF ;
    public final void entryRuleWorkspaceOption() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:486:1: ( ruleWorkspaceOption EOF )
            // InternalModel2Blockly.g:487:1: ruleWorkspaceOption EOF
            {
             before(grammarAccess.getWorkspaceOptionRule()); 
            pushFollow(FOLLOW_1);
            ruleWorkspaceOption();

            state._fsp--;

             after(grammarAccess.getWorkspaceOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWorkspaceOption"


    // $ANTLR start "ruleWorkspaceOption"
    // InternalModel2Blockly.g:494:1: ruleWorkspaceOption : ( ( rule__WorkspaceOption__Alternatives ) ) ;
    public final void ruleWorkspaceOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:498:2: ( ( ( rule__WorkspaceOption__Alternatives ) ) )
            // InternalModel2Blockly.g:499:2: ( ( rule__WorkspaceOption__Alternatives ) )
            {
            // InternalModel2Blockly.g:499:2: ( ( rule__WorkspaceOption__Alternatives ) )
            // InternalModel2Blockly.g:500:3: ( rule__WorkspaceOption__Alternatives )
            {
             before(grammarAccess.getWorkspaceOptionAccess().getAlternatives()); 
            // InternalModel2Blockly.g:501:3: ( rule__WorkspaceOption__Alternatives )
            // InternalModel2Blockly.g:501:4: rule__WorkspaceOption__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__WorkspaceOption__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getWorkspaceOptionAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWorkspaceOption"


    // $ANTLR start "entryRuleStringOption"
    // InternalModel2Blockly.g:510:1: entryRuleStringOption : ruleStringOption EOF ;
    public final void entryRuleStringOption() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:511:1: ( ruleStringOption EOF )
            // InternalModel2Blockly.g:512:1: ruleStringOption EOF
            {
             before(grammarAccess.getStringOptionRule()); 
            pushFollow(FOLLOW_1);
            ruleStringOption();

            state._fsp--;

             after(grammarAccess.getStringOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleStringOption"


    // $ANTLR start "ruleStringOption"
    // InternalModel2Blockly.g:519:1: ruleStringOption : ( ( rule__StringOption__Group__0 ) ) ;
    public final void ruleStringOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:523:2: ( ( ( rule__StringOption__Group__0 ) ) )
            // InternalModel2Blockly.g:524:2: ( ( rule__StringOption__Group__0 ) )
            {
            // InternalModel2Blockly.g:524:2: ( ( rule__StringOption__Group__0 ) )
            // InternalModel2Blockly.g:525:3: ( rule__StringOption__Group__0 )
            {
             before(grammarAccess.getStringOptionAccess().getGroup()); 
            // InternalModel2Blockly.g:526:3: ( rule__StringOption__Group__0 )
            // InternalModel2Blockly.g:526:4: rule__StringOption__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__StringOption__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getStringOptionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleStringOption"


    // $ANTLR start "entryRuleIntOption"
    // InternalModel2Blockly.g:535:1: entryRuleIntOption : ruleIntOption EOF ;
    public final void entryRuleIntOption() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:536:1: ( ruleIntOption EOF )
            // InternalModel2Blockly.g:537:1: ruleIntOption EOF
            {
             before(grammarAccess.getIntOptionRule()); 
            pushFollow(FOLLOW_1);
            ruleIntOption();

            state._fsp--;

             after(grammarAccess.getIntOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleIntOption"


    // $ANTLR start "ruleIntOption"
    // InternalModel2Blockly.g:544:1: ruleIntOption : ( ( rule__IntOption__Group__0 ) ) ;
    public final void ruleIntOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:548:2: ( ( ( rule__IntOption__Group__0 ) ) )
            // InternalModel2Blockly.g:549:2: ( ( rule__IntOption__Group__0 ) )
            {
            // InternalModel2Blockly.g:549:2: ( ( rule__IntOption__Group__0 ) )
            // InternalModel2Blockly.g:550:3: ( rule__IntOption__Group__0 )
            {
             before(grammarAccess.getIntOptionAccess().getGroup()); 
            // InternalModel2Blockly.g:551:3: ( rule__IntOption__Group__0 )
            // InternalModel2Blockly.g:551:4: rule__IntOption__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__IntOption__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getIntOptionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleIntOption"


    // $ANTLR start "entryRuleBoolOption"
    // InternalModel2Blockly.g:560:1: entryRuleBoolOption : ruleBoolOption EOF ;
    public final void entryRuleBoolOption() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:561:1: ( ruleBoolOption EOF )
            // InternalModel2Blockly.g:562:1: ruleBoolOption EOF
            {
             before(grammarAccess.getBoolOptionRule()); 
            pushFollow(FOLLOW_1);
            ruleBoolOption();

            state._fsp--;

             after(grammarAccess.getBoolOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleBoolOption"


    // $ANTLR start "ruleBoolOption"
    // InternalModel2Blockly.g:569:1: ruleBoolOption : ( ( rule__BoolOption__Group__0 ) ) ;
    public final void ruleBoolOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:573:2: ( ( ( rule__BoolOption__Group__0 ) ) )
            // InternalModel2Blockly.g:574:2: ( ( rule__BoolOption__Group__0 ) )
            {
            // InternalModel2Blockly.g:574:2: ( ( rule__BoolOption__Group__0 ) )
            // InternalModel2Blockly.g:575:3: ( rule__BoolOption__Group__0 )
            {
             before(grammarAccess.getBoolOptionAccess().getGroup()); 
            // InternalModel2Blockly.g:576:3: ( rule__BoolOption__Group__0 )
            // InternalModel2Blockly.g:576:4: rule__BoolOption__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__BoolOption__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getBoolOptionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleBoolOption"


    // $ANTLR start "entryRuleObjectOption"
    // InternalModel2Blockly.g:585:1: entryRuleObjectOption : ruleObjectOption EOF ;
    public final void entryRuleObjectOption() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:586:1: ( ruleObjectOption EOF )
            // InternalModel2Blockly.g:587:1: ruleObjectOption EOF
            {
             before(grammarAccess.getObjectOptionRule()); 
            pushFollow(FOLLOW_1);
            ruleObjectOption();

            state._fsp--;

             after(grammarAccess.getObjectOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleObjectOption"


    // $ANTLR start "ruleObjectOption"
    // InternalModel2Blockly.g:594:1: ruleObjectOption : ( ( rule__ObjectOption__Group__0 ) ) ;
    public final void ruleObjectOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:598:2: ( ( ( rule__ObjectOption__Group__0 ) ) )
            // InternalModel2Blockly.g:599:2: ( ( rule__ObjectOption__Group__0 ) )
            {
            // InternalModel2Blockly.g:599:2: ( ( rule__ObjectOption__Group__0 ) )
            // InternalModel2Blockly.g:600:3: ( rule__ObjectOption__Group__0 )
            {
             before(grammarAccess.getObjectOptionAccess().getGroup()); 
            // InternalModel2Blockly.g:601:3: ( rule__ObjectOption__Group__0 )
            // InternalModel2Blockly.g:601:4: rule__ObjectOption__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getObjectOptionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleObjectOption"


    // $ANTLR start "entryRuleColourValue"
    // InternalModel2Blockly.g:610:1: entryRuleColourValue : ruleColourValue EOF ;
    public final void entryRuleColourValue() throws RecognitionException {
        try {
            // InternalModel2Blockly.g:611:1: ( ruleColourValue EOF )
            // InternalModel2Blockly.g:612:1: ruleColourValue EOF
            {
             before(grammarAccess.getColourValueRule()); 
            pushFollow(FOLLOW_1);
            ruleColourValue();

            state._fsp--;

             after(grammarAccess.getColourValueRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColourValue"


    // $ANTLR start "ruleColourValue"
    // InternalModel2Blockly.g:619:1: ruleColourValue : ( ( rule__ColourValue__Alternatives ) ) ;
    public final void ruleColourValue() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:623:2: ( ( ( rule__ColourValue__Alternatives ) ) )
            // InternalModel2Blockly.g:624:2: ( ( rule__ColourValue__Alternatives ) )
            {
            // InternalModel2Blockly.g:624:2: ( ( rule__ColourValue__Alternatives ) )
            // InternalModel2Blockly.g:625:3: ( rule__ColourValue__Alternatives )
            {
             before(grammarAccess.getColourValueAccess().getAlternatives()); 
            // InternalModel2Blockly.g:626:3: ( rule__ColourValue__Alternatives )
            // InternalModel2Blockly.g:626:4: rule__ColourValue__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ColourValue__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getColourValueAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColourValue"


    // $ANTLR start "ruleUiWidget"
    // InternalModel2Blockly.g:635:1: ruleUiWidget : ( ( rule__UiWidget__Alternatives ) ) ;
    public final void ruleUiWidget() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:639:1: ( ( ( rule__UiWidget__Alternatives ) ) )
            // InternalModel2Blockly.g:640:2: ( ( rule__UiWidget__Alternatives ) )
            {
            // InternalModel2Blockly.g:640:2: ( ( rule__UiWidget__Alternatives ) )
            // InternalModel2Blockly.g:641:3: ( rule__UiWidget__Alternatives )
            {
             before(grammarAccess.getUiWidgetAccess().getAlternatives()); 
            // InternalModel2Blockly.g:642:3: ( rule__UiWidget__Alternatives )
            // InternalModel2Blockly.g:642:4: rule__UiWidget__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__UiWidget__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getUiWidgetAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleUiWidget"


    // $ANTLR start "ruleUiVariant"
    // InternalModel2Blockly.g:651:1: ruleUiVariant : ( ( rule__UiVariant__Alternatives ) ) ;
    public final void ruleUiVariant() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:655:1: ( ( ( rule__UiVariant__Alternatives ) ) )
            // InternalModel2Blockly.g:656:2: ( ( rule__UiVariant__Alternatives ) )
            {
            // InternalModel2Blockly.g:656:2: ( ( rule__UiVariant__Alternatives ) )
            // InternalModel2Blockly.g:657:3: ( rule__UiVariant__Alternatives )
            {
             before(grammarAccess.getUiVariantAccess().getAlternatives()); 
            // InternalModel2Blockly.g:658:3: ( rule__UiVariant__Alternatives )
            // InternalModel2Blockly.g:658:4: rule__UiVariant__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__UiVariant__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getUiVariantAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleUiVariant"


    // $ANTLR start "ruleSimpleTypeName"
    // InternalModel2Blockly.g:667:1: ruleSimpleTypeName : ( ( rule__SimpleTypeName__Alternatives ) ) ;
    public final void ruleSimpleTypeName() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:671:1: ( ( ( rule__SimpleTypeName__Alternatives ) ) )
            // InternalModel2Blockly.g:672:2: ( ( rule__SimpleTypeName__Alternatives ) )
            {
            // InternalModel2Blockly.g:672:2: ( ( rule__SimpleTypeName__Alternatives ) )
            // InternalModel2Blockly.g:673:3: ( rule__SimpleTypeName__Alternatives )
            {
             before(grammarAccess.getSimpleTypeNameAccess().getAlternatives()); 
            // InternalModel2Blockly.g:674:3: ( rule__SimpleTypeName__Alternatives )
            // InternalModel2Blockly.g:674:4: rule__SimpleTypeName__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SimpleTypeName__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSimpleTypeNameAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSimpleTypeName"


    // $ANTLR start "ruleValidationKind"
    // InternalModel2Blockly.g:683:1: ruleValidationKind : ( ( rule__ValidationKind__Alternatives ) ) ;
    public final void ruleValidationKind() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:687:1: ( ( ( rule__ValidationKind__Alternatives ) ) )
            // InternalModel2Blockly.g:688:2: ( ( rule__ValidationKind__Alternatives ) )
            {
            // InternalModel2Blockly.g:688:2: ( ( rule__ValidationKind__Alternatives ) )
            // InternalModel2Blockly.g:689:3: ( rule__ValidationKind__Alternatives )
            {
             before(grammarAccess.getValidationKindAccess().getAlternatives()); 
            // InternalModel2Blockly.g:690:3: ( rule__ValidationKind__Alternatives )
            // InternalModel2Blockly.g:690:4: rule__ValidationKind__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ValidationKind__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getValidationKindAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleValidationKind"


    // $ANTLR start "ruleBoolVal"
    // InternalModel2Blockly.g:699:1: ruleBoolVal : ( ( rule__BoolVal__Alternatives ) ) ;
    public final void ruleBoolVal() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:703:1: ( ( ( rule__BoolVal__Alternatives ) ) )
            // InternalModel2Blockly.g:704:2: ( ( rule__BoolVal__Alternatives ) )
            {
            // InternalModel2Blockly.g:704:2: ( ( rule__BoolVal__Alternatives ) )
            // InternalModel2Blockly.g:705:3: ( rule__BoolVal__Alternatives )
            {
             before(grammarAccess.getBoolValAccess().getAlternatives()); 
            // InternalModel2Blockly.g:706:3: ( rule__BoolVal__Alternatives )
            // InternalModel2Blockly.g:706:4: rule__BoolVal__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__BoolVal__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getBoolValAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleBoolVal"


    // $ANTLR start "rule__Feature__Alternatives"
    // InternalModel2Blockly.g:714:1: rule__Feature__Alternatives : ( ( ruleAttribute ) | ( ruleContainment ) | ( ruleReference ) | ( ruleValueInput ) );
    public final void rule__Feature__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:718:1: ( ( ruleAttribute ) | ( ruleContainment ) | ( ruleReference ) | ( ruleValueInput ) )
            int alt2=4;
            switch ( input.LA(1) ) {
            case 55:
                {
                alt2=1;
                }
                break;
            case 63:
                {
                alt2=2;
                }
                break;
            case 67:
                {
                alt2=3;
                }
                break;
            case 69:
                {
                alt2=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalModel2Blockly.g:719:2: ( ruleAttribute )
                    {
                    // InternalModel2Blockly.g:719:2: ( ruleAttribute )
                    // InternalModel2Blockly.g:720:3: ruleAttribute
                    {
                     before(grammarAccess.getFeatureAccess().getAttributeParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleAttribute();

                    state._fsp--;

                     after(grammarAccess.getFeatureAccess().getAttributeParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:725:2: ( ruleContainment )
                    {
                    // InternalModel2Blockly.g:725:2: ( ruleContainment )
                    // InternalModel2Blockly.g:726:3: ruleContainment
                    {
                     before(grammarAccess.getFeatureAccess().getContainmentParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleContainment();

                    state._fsp--;

                     after(grammarAccess.getFeatureAccess().getContainmentParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:731:2: ( ruleReference )
                    {
                    // InternalModel2Blockly.g:731:2: ( ruleReference )
                    // InternalModel2Blockly.g:732:3: ruleReference
                    {
                     before(grammarAccess.getFeatureAccess().getReferenceParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleReference();

                    state._fsp--;

                     after(grammarAccess.getFeatureAccess().getReferenceParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:737:2: ( ruleValueInput )
                    {
                    // InternalModel2Blockly.g:737:2: ( ruleValueInput )
                    // InternalModel2Blockly.g:738:3: ruleValueInput
                    {
                     before(grammarAccess.getFeatureAccess().getValueInputParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleValueInput();

                    state._fsp--;

                     after(grammarAccess.getFeatureAccess().getValueInputParserRuleCall_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Feature__Alternatives"


    // $ANTLR start "rule__UiOptions__Alternatives"
    // InternalModel2Blockly.g:747:1: rule__UiOptions__Alternatives : ( ( ( rule__UiOptions__Group_0__0 ) ) | ( ( rule__UiOptions__Group_1__0 ) ) | ( ( rule__UiOptions__Group_2__0 ) ) | ( ( rule__UiOptions__Group_3__0 ) ) | ( ( rule__UiOptions__Group_4__0 ) ) | ( ( rule__UiOptions__Group_5__0 ) ) | ( ( rule__UiOptions__UiReadonlyAssignment_6 ) ) | ( ( rule__UiOptions__UiHiddenAssignment_7 ) ) | ( ( rule__UiOptions__Group_8__0 ) ) | ( ( rule__UiOptions__Group_9__0 ) ) );
    public final void rule__UiOptions__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:751:1: ( ( ( rule__UiOptions__Group_0__0 ) ) | ( ( rule__UiOptions__Group_1__0 ) ) | ( ( rule__UiOptions__Group_2__0 ) ) | ( ( rule__UiOptions__Group_3__0 ) ) | ( ( rule__UiOptions__Group_4__0 ) ) | ( ( rule__UiOptions__Group_5__0 ) ) | ( ( rule__UiOptions__UiReadonlyAssignment_6 ) ) | ( ( rule__UiOptions__UiHiddenAssignment_7 ) ) | ( ( rule__UiOptions__Group_8__0 ) ) | ( ( rule__UiOptions__Group_9__0 ) ) )
            int alt3=10;
            switch ( input.LA(1) ) {
            case 71:
                {
                alt3=1;
                }
                break;
            case 72:
                {
                alt3=2;
                }
                break;
            case 73:
                {
                alt3=3;
                }
                break;
            case 74:
                {
                alt3=4;
                }
                break;
            case 75:
                {
                alt3=5;
                }
                break;
            case 76:
                {
                alt3=6;
                }
                break;
            case 98:
                {
                alt3=7;
                }
                break;
            case 99:
                {
                alt3=8;
                }
                break;
            case 77:
                {
                alt3=9;
                }
                break;
            case 78:
                {
                alt3=10;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalModel2Blockly.g:752:2: ( ( rule__UiOptions__Group_0__0 ) )
                    {
                    // InternalModel2Blockly.g:752:2: ( ( rule__UiOptions__Group_0__0 ) )
                    // InternalModel2Blockly.g:753:3: ( rule__UiOptions__Group_0__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_0()); 
                    // InternalModel2Blockly.g:754:3: ( rule__UiOptions__Group_0__0 )
                    // InternalModel2Blockly.g:754:4: rule__UiOptions__Group_0__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_0__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:758:2: ( ( rule__UiOptions__Group_1__0 ) )
                    {
                    // InternalModel2Blockly.g:758:2: ( ( rule__UiOptions__Group_1__0 ) )
                    // InternalModel2Blockly.g:759:3: ( rule__UiOptions__Group_1__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_1()); 
                    // InternalModel2Blockly.g:760:3: ( rule__UiOptions__Group_1__0 )
                    // InternalModel2Blockly.g:760:4: rule__UiOptions__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:764:2: ( ( rule__UiOptions__Group_2__0 ) )
                    {
                    // InternalModel2Blockly.g:764:2: ( ( rule__UiOptions__Group_2__0 ) )
                    // InternalModel2Blockly.g:765:3: ( rule__UiOptions__Group_2__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_2()); 
                    // InternalModel2Blockly.g:766:3: ( rule__UiOptions__Group_2__0 )
                    // InternalModel2Blockly.g:766:4: rule__UiOptions__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_2__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:770:2: ( ( rule__UiOptions__Group_3__0 ) )
                    {
                    // InternalModel2Blockly.g:770:2: ( ( rule__UiOptions__Group_3__0 ) )
                    // InternalModel2Blockly.g:771:3: ( rule__UiOptions__Group_3__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_3()); 
                    // InternalModel2Blockly.g:772:3: ( rule__UiOptions__Group_3__0 )
                    // InternalModel2Blockly.g:772:4: rule__UiOptions__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_3__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalModel2Blockly.g:776:2: ( ( rule__UiOptions__Group_4__0 ) )
                    {
                    // InternalModel2Blockly.g:776:2: ( ( rule__UiOptions__Group_4__0 ) )
                    // InternalModel2Blockly.g:777:3: ( rule__UiOptions__Group_4__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_4()); 
                    // InternalModel2Blockly.g:778:3: ( rule__UiOptions__Group_4__0 )
                    // InternalModel2Blockly.g:778:4: rule__UiOptions__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_4__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalModel2Blockly.g:782:2: ( ( rule__UiOptions__Group_5__0 ) )
                    {
                    // InternalModel2Blockly.g:782:2: ( ( rule__UiOptions__Group_5__0 ) )
                    // InternalModel2Blockly.g:783:3: ( rule__UiOptions__Group_5__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_5()); 
                    // InternalModel2Blockly.g:784:3: ( rule__UiOptions__Group_5__0 )
                    // InternalModel2Blockly.g:784:4: rule__UiOptions__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_5__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalModel2Blockly.g:788:2: ( ( rule__UiOptions__UiReadonlyAssignment_6 ) )
                    {
                    // InternalModel2Blockly.g:788:2: ( ( rule__UiOptions__UiReadonlyAssignment_6 ) )
                    // InternalModel2Blockly.g:789:3: ( rule__UiOptions__UiReadonlyAssignment_6 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getUiReadonlyAssignment_6()); 
                    // InternalModel2Blockly.g:790:3: ( rule__UiOptions__UiReadonlyAssignment_6 )
                    // InternalModel2Blockly.g:790:4: rule__UiOptions__UiReadonlyAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__UiReadonlyAssignment_6();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getUiReadonlyAssignment_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalModel2Blockly.g:794:2: ( ( rule__UiOptions__UiHiddenAssignment_7 ) )
                    {
                    // InternalModel2Blockly.g:794:2: ( ( rule__UiOptions__UiHiddenAssignment_7 ) )
                    // InternalModel2Blockly.g:795:3: ( rule__UiOptions__UiHiddenAssignment_7 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getUiHiddenAssignment_7()); 
                    // InternalModel2Blockly.g:796:3: ( rule__UiOptions__UiHiddenAssignment_7 )
                    // InternalModel2Blockly.g:796:4: rule__UiOptions__UiHiddenAssignment_7
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__UiHiddenAssignment_7();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getUiHiddenAssignment_7()); 

                    }


                    }
                    break;
                case 9 :
                    // InternalModel2Blockly.g:800:2: ( ( rule__UiOptions__Group_8__0 ) )
                    {
                    // InternalModel2Blockly.g:800:2: ( ( rule__UiOptions__Group_8__0 ) )
                    // InternalModel2Blockly.g:801:3: ( rule__UiOptions__Group_8__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_8()); 
                    // InternalModel2Blockly.g:802:3: ( rule__UiOptions__Group_8__0 )
                    // InternalModel2Blockly.g:802:4: rule__UiOptions__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_8__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_8()); 

                    }


                    }
                    break;
                case 10 :
                    // InternalModel2Blockly.g:806:2: ( ( rule__UiOptions__Group_9__0 ) )
                    {
                    // InternalModel2Blockly.g:806:2: ( ( rule__UiOptions__Group_9__0 ) )
                    // InternalModel2Blockly.g:807:3: ( rule__UiOptions__Group_9__0 )
                    {
                     before(grammarAccess.getUiOptionsAccess().getGroup_9()); 
                    // InternalModel2Blockly.g:808:3: ( rule__UiOptions__Group_9__0 )
                    // InternalModel2Blockly.g:808:4: rule__UiOptions__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__UiOptions__Group_9__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getUiOptionsAccess().getGroup_9()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Alternatives"


    // $ANTLR start "rule__AttributeType__Alternatives"
    // InternalModel2Blockly.g:816:1: rule__AttributeType__Alternatives : ( ( ruleSimpleType ) | ( ruleEnumType ) );
    public final void rule__AttributeType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:820:1: ( ( ruleSimpleType ) | ( ruleEnumType ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( ((LA4_0>=20 && LA4_0<=21)||(LA4_0>=28 && LA4_0<=33)) ) {
                alt4=1;
            }
            else if ( (LA4_0==79) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalModel2Blockly.g:821:2: ( ruleSimpleType )
                    {
                    // InternalModel2Blockly.g:821:2: ( ruleSimpleType )
                    // InternalModel2Blockly.g:822:3: ruleSimpleType
                    {
                     before(grammarAccess.getAttributeTypeAccess().getSimpleTypeParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleSimpleType();

                    state._fsp--;

                     after(grammarAccess.getAttributeTypeAccess().getSimpleTypeParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:827:2: ( ruleEnumType )
                    {
                    // InternalModel2Blockly.g:827:2: ( ruleEnumType )
                    // InternalModel2Blockly.g:828:3: ruleEnumType
                    {
                     before(grammarAccess.getAttributeTypeAccess().getEnumTypeParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleEnumType();

                    state._fsp--;

                     after(grammarAccess.getAttributeTypeAccess().getEnumTypeParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AttributeType__Alternatives"


    // $ANTLR start "rule__WorkspaceOption__Alternatives"
    // InternalModel2Blockly.g:837:1: rule__WorkspaceOption__Alternatives : ( ( ruleStringOption ) | ( ruleIntOption ) | ( ruleBoolOption ) | ( ruleObjectOption ) );
    public final void rule__WorkspaceOption__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:841:1: ( ( ruleStringOption ) | ( ruleIntOption ) | ( ruleBoolOption ) | ( ruleObjectOption ) )
            int alt5=4;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==RULE_ID) ) {
                int LA5_1 = input.LA(2);

                if ( (LA5_1==56) ) {
                    switch ( input.LA(3) ) {
                    case RULE_INT:
                        {
                        alt5=2;
                        }
                        break;
                    case 45:
                        {
                        alt5=4;
                        }
                        break;
                    case RULE_STRING:
                        {
                        alt5=1;
                        }
                        break;
                    case 38:
                    case 39:
                        {
                        alt5=3;
                        }
                        break;
                    default:
                        NoViableAltException nvae =
                            new NoViableAltException("", 5, 2, input);

                        throw nvae;
                    }

                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalModel2Blockly.g:842:2: ( ruleStringOption )
                    {
                    // InternalModel2Blockly.g:842:2: ( ruleStringOption )
                    // InternalModel2Blockly.g:843:3: ruleStringOption
                    {
                     before(grammarAccess.getWorkspaceOptionAccess().getStringOptionParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleStringOption();

                    state._fsp--;

                     after(grammarAccess.getWorkspaceOptionAccess().getStringOptionParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:848:2: ( ruleIntOption )
                    {
                    // InternalModel2Blockly.g:848:2: ( ruleIntOption )
                    // InternalModel2Blockly.g:849:3: ruleIntOption
                    {
                     before(grammarAccess.getWorkspaceOptionAccess().getIntOptionParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleIntOption();

                    state._fsp--;

                     after(grammarAccess.getWorkspaceOptionAccess().getIntOptionParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:854:2: ( ruleBoolOption )
                    {
                    // InternalModel2Blockly.g:854:2: ( ruleBoolOption )
                    // InternalModel2Blockly.g:855:3: ruleBoolOption
                    {
                     before(grammarAccess.getWorkspaceOptionAccess().getBoolOptionParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleBoolOption();

                    state._fsp--;

                     after(grammarAccess.getWorkspaceOptionAccess().getBoolOptionParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:860:2: ( ruleObjectOption )
                    {
                    // InternalModel2Blockly.g:860:2: ( ruleObjectOption )
                    // InternalModel2Blockly.g:861:3: ruleObjectOption
                    {
                     before(grammarAccess.getWorkspaceOptionAccess().getObjectOptionParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleObjectOption();

                    state._fsp--;

                     after(grammarAccess.getWorkspaceOptionAccess().getObjectOptionParserRuleCall_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceOption__Alternatives"


    // $ANTLR start "rule__ColourValue__Alternatives"
    // InternalModel2Blockly.g:870:1: rule__ColourValue__Alternatives : ( ( RULE_INT ) | ( RULE_ID ) );
    public final void rule__ColourValue__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:874:1: ( ( RULE_INT ) | ( RULE_ID ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==RULE_INT) ) {
                alt6=1;
            }
            else if ( (LA6_0==RULE_ID) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalModel2Blockly.g:875:2: ( RULE_INT )
                    {
                    // InternalModel2Blockly.g:875:2: ( RULE_INT )
                    // InternalModel2Blockly.g:876:3: RULE_INT
                    {
                     before(grammarAccess.getColourValueAccess().getINTTerminalRuleCall_0()); 
                    match(input,RULE_INT,FOLLOW_2); 
                     after(grammarAccess.getColourValueAccess().getINTTerminalRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:881:2: ( RULE_ID )
                    {
                    // InternalModel2Blockly.g:881:2: ( RULE_ID )
                    // InternalModel2Blockly.g:882:3: RULE_ID
                    {
                     before(grammarAccess.getColourValueAccess().getIDTerminalRuleCall_1()); 
                    match(input,RULE_ID,FOLLOW_2); 
                     after(grammarAccess.getColourValueAccess().getIDTerminalRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColourValue__Alternatives"


    // $ANTLR start "rule__UiWidget__Alternatives"
    // InternalModel2Blockly.g:891:1: rule__UiWidget__Alternatives : ( ( ( 'text' ) ) | ( ( 'textarea' ) ) | ( ( 'number' ) ) | ( ( 'slider' ) ) | ( ( 'switch' ) ) | ( ( 'checkbox' ) ) | ( ( 'select' ) ) | ( ( 'radio' ) ) | ( ( 'color' ) ) | ( ( 'angle' ) ) | ( ( 'image' ) ) | ( ( 'reference-select' ) ) | ( ( 'slot' ) ) | ( ( 'expression-slot' ) ) );
    public final void rule__UiWidget__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:895:1: ( ( ( 'text' ) ) | ( ( 'textarea' ) ) | ( ( 'number' ) ) | ( ( 'slider' ) ) | ( ( 'switch' ) ) | ( ( 'checkbox' ) ) | ( ( 'select' ) ) | ( ( 'radio' ) ) | ( ( 'color' ) ) | ( ( 'angle' ) ) | ( ( 'image' ) ) | ( ( 'reference-select' ) ) | ( ( 'slot' ) ) | ( ( 'expression-slot' ) ) )
            int alt7=14;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt7=1;
                }
                break;
            case 12:
                {
                alt7=2;
                }
                break;
            case 13:
                {
                alt7=3;
                }
                break;
            case 14:
                {
                alt7=4;
                }
                break;
            case 15:
                {
                alt7=5;
                }
                break;
            case 16:
                {
                alt7=6;
                }
                break;
            case 17:
                {
                alt7=7;
                }
                break;
            case 18:
                {
                alt7=8;
                }
                break;
            case 19:
                {
                alt7=9;
                }
                break;
            case 20:
                {
                alt7=10;
                }
                break;
            case 21:
                {
                alt7=11;
                }
                break;
            case 22:
                {
                alt7=12;
                }
                break;
            case 23:
                {
                alt7=13;
                }
                break;
            case 24:
                {
                alt7=14;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }

            switch (alt7) {
                case 1 :
                    // InternalModel2Blockly.g:896:2: ( ( 'text' ) )
                    {
                    // InternalModel2Blockly.g:896:2: ( ( 'text' ) )
                    // InternalModel2Blockly.g:897:3: ( 'text' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getTEXTEnumLiteralDeclaration_0()); 
                    // InternalModel2Blockly.g:898:3: ( 'text' )
                    // InternalModel2Blockly.g:898:4: 'text'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getTEXTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:902:2: ( ( 'textarea' ) )
                    {
                    // InternalModel2Blockly.g:902:2: ( ( 'textarea' ) )
                    // InternalModel2Blockly.g:903:3: ( 'textarea' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getTEXTAREAEnumLiteralDeclaration_1()); 
                    // InternalModel2Blockly.g:904:3: ( 'textarea' )
                    // InternalModel2Blockly.g:904:4: 'textarea'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getTEXTAREAEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:908:2: ( ( 'number' ) )
                    {
                    // InternalModel2Blockly.g:908:2: ( ( 'number' ) )
                    // InternalModel2Blockly.g:909:3: ( 'number' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getNUMBEREnumLiteralDeclaration_2()); 
                    // InternalModel2Blockly.g:910:3: ( 'number' )
                    // InternalModel2Blockly.g:910:4: 'number'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getNUMBEREnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:914:2: ( ( 'slider' ) )
                    {
                    // InternalModel2Blockly.g:914:2: ( ( 'slider' ) )
                    // InternalModel2Blockly.g:915:3: ( 'slider' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getSLIDEREnumLiteralDeclaration_3()); 
                    // InternalModel2Blockly.g:916:3: ( 'slider' )
                    // InternalModel2Blockly.g:916:4: 'slider'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getSLIDEREnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalModel2Blockly.g:920:2: ( ( 'switch' ) )
                    {
                    // InternalModel2Blockly.g:920:2: ( ( 'switch' ) )
                    // InternalModel2Blockly.g:921:3: ( 'switch' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getSWITCHEnumLiteralDeclaration_4()); 
                    // InternalModel2Blockly.g:922:3: ( 'switch' )
                    // InternalModel2Blockly.g:922:4: 'switch'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getSWITCHEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalModel2Blockly.g:926:2: ( ( 'checkbox' ) )
                    {
                    // InternalModel2Blockly.g:926:2: ( ( 'checkbox' ) )
                    // InternalModel2Blockly.g:927:3: ( 'checkbox' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getCHECKBOXEnumLiteralDeclaration_5()); 
                    // InternalModel2Blockly.g:928:3: ( 'checkbox' )
                    // InternalModel2Blockly.g:928:4: 'checkbox'
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getCHECKBOXEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalModel2Blockly.g:932:2: ( ( 'select' ) )
                    {
                    // InternalModel2Blockly.g:932:2: ( ( 'select' ) )
                    // InternalModel2Blockly.g:933:3: ( 'select' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getSELECTEnumLiteralDeclaration_6()); 
                    // InternalModel2Blockly.g:934:3: ( 'select' )
                    // InternalModel2Blockly.g:934:4: 'select'
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getSELECTEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalModel2Blockly.g:938:2: ( ( 'radio' ) )
                    {
                    // InternalModel2Blockly.g:938:2: ( ( 'radio' ) )
                    // InternalModel2Blockly.g:939:3: ( 'radio' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getRADIOEnumLiteralDeclaration_7()); 
                    // InternalModel2Blockly.g:940:3: ( 'radio' )
                    // InternalModel2Blockly.g:940:4: 'radio'
                    {
                    match(input,18,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getRADIOEnumLiteralDeclaration_7()); 

                    }


                    }
                    break;
                case 9 :
                    // InternalModel2Blockly.g:944:2: ( ( 'color' ) )
                    {
                    // InternalModel2Blockly.g:944:2: ( ( 'color' ) )
                    // InternalModel2Blockly.g:945:3: ( 'color' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getCOLOREnumLiteralDeclaration_8()); 
                    // InternalModel2Blockly.g:946:3: ( 'color' )
                    // InternalModel2Blockly.g:946:4: 'color'
                    {
                    match(input,19,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getCOLOREnumLiteralDeclaration_8()); 

                    }


                    }
                    break;
                case 10 :
                    // InternalModel2Blockly.g:950:2: ( ( 'angle' ) )
                    {
                    // InternalModel2Blockly.g:950:2: ( ( 'angle' ) )
                    // InternalModel2Blockly.g:951:3: ( 'angle' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getANGLEEnumLiteralDeclaration_9()); 
                    // InternalModel2Blockly.g:952:3: ( 'angle' )
                    // InternalModel2Blockly.g:952:4: 'angle'
                    {
                    match(input,20,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getANGLEEnumLiteralDeclaration_9()); 

                    }


                    }
                    break;
                case 11 :
                    // InternalModel2Blockly.g:956:2: ( ( 'image' ) )
                    {
                    // InternalModel2Blockly.g:956:2: ( ( 'image' ) )
                    // InternalModel2Blockly.g:957:3: ( 'image' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getIMAGEEnumLiteralDeclaration_10()); 
                    // InternalModel2Blockly.g:958:3: ( 'image' )
                    // InternalModel2Blockly.g:958:4: 'image'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getIMAGEEnumLiteralDeclaration_10()); 

                    }


                    }
                    break;
                case 12 :
                    // InternalModel2Blockly.g:962:2: ( ( 'reference-select' ) )
                    {
                    // InternalModel2Blockly.g:962:2: ( ( 'reference-select' ) )
                    // InternalModel2Blockly.g:963:3: ( 'reference-select' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getREFERENCE_SELECTEnumLiteralDeclaration_11()); 
                    // InternalModel2Blockly.g:964:3: ( 'reference-select' )
                    // InternalModel2Blockly.g:964:4: 'reference-select'
                    {
                    match(input,22,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getREFERENCE_SELECTEnumLiteralDeclaration_11()); 

                    }


                    }
                    break;
                case 13 :
                    // InternalModel2Blockly.g:968:2: ( ( 'slot' ) )
                    {
                    // InternalModel2Blockly.g:968:2: ( ( 'slot' ) )
                    // InternalModel2Blockly.g:969:3: ( 'slot' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getSLOTEnumLiteralDeclaration_12()); 
                    // InternalModel2Blockly.g:970:3: ( 'slot' )
                    // InternalModel2Blockly.g:970:4: 'slot'
                    {
                    match(input,23,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getSLOTEnumLiteralDeclaration_12()); 

                    }


                    }
                    break;
                case 14 :
                    // InternalModel2Blockly.g:974:2: ( ( 'expression-slot' ) )
                    {
                    // InternalModel2Blockly.g:974:2: ( ( 'expression-slot' ) )
                    // InternalModel2Blockly.g:975:3: ( 'expression-slot' )
                    {
                     before(grammarAccess.getUiWidgetAccess().getEXPRESSION_SLOTEnumLiteralDeclaration_13()); 
                    // InternalModel2Blockly.g:976:3: ( 'expression-slot' )
                    // InternalModel2Blockly.g:976:4: 'expression-slot'
                    {
                    match(input,24,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiWidgetAccess().getEXPRESSION_SLOTEnumLiteralDeclaration_13()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiWidget__Alternatives"


    // $ANTLR start "rule__UiVariant__Alternatives"
    // InternalModel2Blockly.g:984:1: rule__UiVariant__Alternatives : ( ( ( 'default' ) ) | ( ( 'compact' ) ) | ( ( 'prominent' ) ) );
    public final void rule__UiVariant__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:988:1: ( ( ( 'default' ) ) | ( ( 'compact' ) ) | ( ( 'prominent' ) ) )
            int alt8=3;
            switch ( input.LA(1) ) {
            case 25:
                {
                alt8=1;
                }
                break;
            case 26:
                {
                alt8=2;
                }
                break;
            case 27:
                {
                alt8=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalModel2Blockly.g:989:2: ( ( 'default' ) )
                    {
                    // InternalModel2Blockly.g:989:2: ( ( 'default' ) )
                    // InternalModel2Blockly.g:990:3: ( 'default' )
                    {
                     before(grammarAccess.getUiVariantAccess().getDEFAULTEnumLiteralDeclaration_0()); 
                    // InternalModel2Blockly.g:991:3: ( 'default' )
                    // InternalModel2Blockly.g:991:4: 'default'
                    {
                    match(input,25,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiVariantAccess().getDEFAULTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:995:2: ( ( 'compact' ) )
                    {
                    // InternalModel2Blockly.g:995:2: ( ( 'compact' ) )
                    // InternalModel2Blockly.g:996:3: ( 'compact' )
                    {
                     before(grammarAccess.getUiVariantAccess().getCOMPACTEnumLiteralDeclaration_1()); 
                    // InternalModel2Blockly.g:997:3: ( 'compact' )
                    // InternalModel2Blockly.g:997:4: 'compact'
                    {
                    match(input,26,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiVariantAccess().getCOMPACTEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:1001:2: ( ( 'prominent' ) )
                    {
                    // InternalModel2Blockly.g:1001:2: ( ( 'prominent' ) )
                    // InternalModel2Blockly.g:1002:3: ( 'prominent' )
                    {
                     before(grammarAccess.getUiVariantAccess().getPROMINENTEnumLiteralDeclaration_2()); 
                    // InternalModel2Blockly.g:1003:3: ( 'prominent' )
                    // InternalModel2Blockly.g:1003:4: 'prominent'
                    {
                    match(input,27,FOLLOW_2); 

                    }

                     after(grammarAccess.getUiVariantAccess().getPROMINENTEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiVariant__Alternatives"


    // $ANTLR start "rule__SimpleTypeName__Alternatives"
    // InternalModel2Blockly.g:1011:1: rule__SimpleTypeName__Alternatives : ( ( ( 'string' ) ) | ( ( 'int' ) ) | ( ( 'boolean' ) ) | ( ( 'float' ) ) | ( ( 'colour' ) ) | ( ( 'angle' ) ) | ( ( 'image' ) ) | ( ( 'label' ) ) );
    public final void rule__SimpleTypeName__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1015:1: ( ( ( 'string' ) ) | ( ( 'int' ) ) | ( ( 'boolean' ) ) | ( ( 'float' ) ) | ( ( 'colour' ) ) | ( ( 'angle' ) ) | ( ( 'image' ) ) | ( ( 'label' ) ) )
            int alt9=8;
            switch ( input.LA(1) ) {
            case 28:
                {
                alt9=1;
                }
                break;
            case 29:
                {
                alt9=2;
                }
                break;
            case 30:
                {
                alt9=3;
                }
                break;
            case 31:
                {
                alt9=4;
                }
                break;
            case 32:
                {
                alt9=5;
                }
                break;
            case 20:
                {
                alt9=6;
                }
                break;
            case 21:
                {
                alt9=7;
                }
                break;
            case 33:
                {
                alt9=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalModel2Blockly.g:1016:2: ( ( 'string' ) )
                    {
                    // InternalModel2Blockly.g:1016:2: ( ( 'string' ) )
                    // InternalModel2Blockly.g:1017:3: ( 'string' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getStringEnumLiteralDeclaration_0()); 
                    // InternalModel2Blockly.g:1018:3: ( 'string' )
                    // InternalModel2Blockly.g:1018:4: 'string'
                    {
                    match(input,28,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getStringEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:1022:2: ( ( 'int' ) )
                    {
                    // InternalModel2Blockly.g:1022:2: ( ( 'int' ) )
                    // InternalModel2Blockly.g:1023:3: ( 'int' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getIntEnumLiteralDeclaration_1()); 
                    // InternalModel2Blockly.g:1024:3: ( 'int' )
                    // InternalModel2Blockly.g:1024:4: 'int'
                    {
                    match(input,29,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getIntEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:1028:2: ( ( 'boolean' ) )
                    {
                    // InternalModel2Blockly.g:1028:2: ( ( 'boolean' ) )
                    // InternalModel2Blockly.g:1029:3: ( 'boolean' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getBooleanEnumLiteralDeclaration_2()); 
                    // InternalModel2Blockly.g:1030:3: ( 'boolean' )
                    // InternalModel2Blockly.g:1030:4: 'boolean'
                    {
                    match(input,30,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getBooleanEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:1034:2: ( ( 'float' ) )
                    {
                    // InternalModel2Blockly.g:1034:2: ( ( 'float' ) )
                    // InternalModel2Blockly.g:1035:3: ( 'float' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getFloatEnumLiteralDeclaration_3()); 
                    // InternalModel2Blockly.g:1036:3: ( 'float' )
                    // InternalModel2Blockly.g:1036:4: 'float'
                    {
                    match(input,31,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getFloatEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalModel2Blockly.g:1040:2: ( ( 'colour' ) )
                    {
                    // InternalModel2Blockly.g:1040:2: ( ( 'colour' ) )
                    // InternalModel2Blockly.g:1041:3: ( 'colour' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getColourEnumLiteralDeclaration_4()); 
                    // InternalModel2Blockly.g:1042:3: ( 'colour' )
                    // InternalModel2Blockly.g:1042:4: 'colour'
                    {
                    match(input,32,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getColourEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalModel2Blockly.g:1046:2: ( ( 'angle' ) )
                    {
                    // InternalModel2Blockly.g:1046:2: ( ( 'angle' ) )
                    // InternalModel2Blockly.g:1047:3: ( 'angle' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getAngleEnumLiteralDeclaration_5()); 
                    // InternalModel2Blockly.g:1048:3: ( 'angle' )
                    // InternalModel2Blockly.g:1048:4: 'angle'
                    {
                    match(input,20,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getAngleEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalModel2Blockly.g:1052:2: ( ( 'image' ) )
                    {
                    // InternalModel2Blockly.g:1052:2: ( ( 'image' ) )
                    // InternalModel2Blockly.g:1053:3: ( 'image' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getImageEnumLiteralDeclaration_6()); 
                    // InternalModel2Blockly.g:1054:3: ( 'image' )
                    // InternalModel2Blockly.g:1054:4: 'image'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getImageEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalModel2Blockly.g:1058:2: ( ( 'label' ) )
                    {
                    // InternalModel2Blockly.g:1058:2: ( ( 'label' ) )
                    // InternalModel2Blockly.g:1059:3: ( 'label' )
                    {
                     before(grammarAccess.getSimpleTypeNameAccess().getLabelEnumLiteralDeclaration_7()); 
                    // InternalModel2Blockly.g:1060:3: ( 'label' )
                    // InternalModel2Blockly.g:1060:4: 'label'
                    {
                    match(input,33,FOLLOW_2); 

                    }

                     after(grammarAccess.getSimpleTypeNameAccess().getLabelEnumLiteralDeclaration_7()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SimpleTypeName__Alternatives"


    // $ANTLR start "rule__ValidationKind__Alternatives"
    // InternalModel2Blockly.g:1068:1: rule__ValidationKind__Alternatives : ( ( ( 'expression' ) ) | ( ( 'condition' ) ) | ( ( 'js' ) ) | ( ( 'ocl' ) ) );
    public final void rule__ValidationKind__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1072:1: ( ( ( 'expression' ) ) | ( ( 'condition' ) ) | ( ( 'js' ) ) | ( ( 'ocl' ) ) )
            int alt10=4;
            switch ( input.LA(1) ) {
            case 34:
                {
                alt10=1;
                }
                break;
            case 35:
                {
                alt10=2;
                }
                break;
            case 36:
                {
                alt10=3;
                }
                break;
            case 37:
                {
                alt10=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // InternalModel2Blockly.g:1073:2: ( ( 'expression' ) )
                    {
                    // InternalModel2Blockly.g:1073:2: ( ( 'expression' ) )
                    // InternalModel2Blockly.g:1074:3: ( 'expression' )
                    {
                     before(grammarAccess.getValidationKindAccess().getEXPRESSIONEnumLiteralDeclaration_0()); 
                    // InternalModel2Blockly.g:1075:3: ( 'expression' )
                    // InternalModel2Blockly.g:1075:4: 'expression'
                    {
                    match(input,34,FOLLOW_2); 

                    }

                     after(grammarAccess.getValidationKindAccess().getEXPRESSIONEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:1079:2: ( ( 'condition' ) )
                    {
                    // InternalModel2Blockly.g:1079:2: ( ( 'condition' ) )
                    // InternalModel2Blockly.g:1080:3: ( 'condition' )
                    {
                     before(grammarAccess.getValidationKindAccess().getCONDITIONEnumLiteralDeclaration_1()); 
                    // InternalModel2Blockly.g:1081:3: ( 'condition' )
                    // InternalModel2Blockly.g:1081:4: 'condition'
                    {
                    match(input,35,FOLLOW_2); 

                    }

                     after(grammarAccess.getValidationKindAccess().getCONDITIONEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalModel2Blockly.g:1085:2: ( ( 'js' ) )
                    {
                    // InternalModel2Blockly.g:1085:2: ( ( 'js' ) )
                    // InternalModel2Blockly.g:1086:3: ( 'js' )
                    {
                     before(grammarAccess.getValidationKindAccess().getJSEnumLiteralDeclaration_2()); 
                    // InternalModel2Blockly.g:1087:3: ( 'js' )
                    // InternalModel2Blockly.g:1087:4: 'js'
                    {
                    match(input,36,FOLLOW_2); 

                    }

                     after(grammarAccess.getValidationKindAccess().getJSEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalModel2Blockly.g:1091:2: ( ( 'ocl' ) )
                    {
                    // InternalModel2Blockly.g:1091:2: ( ( 'ocl' ) )
                    // InternalModel2Blockly.g:1092:3: ( 'ocl' )
                    {
                     before(grammarAccess.getValidationKindAccess().getOCLEnumLiteralDeclaration_3()); 
                    // InternalModel2Blockly.g:1093:3: ( 'ocl' )
                    // InternalModel2Blockly.g:1093:4: 'ocl'
                    {
                    match(input,37,FOLLOW_2); 

                    }

                     after(grammarAccess.getValidationKindAccess().getOCLEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationKind__Alternatives"


    // $ANTLR start "rule__BoolVal__Alternatives"
    // InternalModel2Blockly.g:1101:1: rule__BoolVal__Alternatives : ( ( ( 'true' ) ) | ( ( 'false' ) ) );
    public final void rule__BoolVal__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1105:1: ( ( ( 'true' ) ) | ( ( 'false' ) ) )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==38) ) {
                alt11=1;
            }
            else if ( (LA11_0==39) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalModel2Blockly.g:1106:2: ( ( 'true' ) )
                    {
                    // InternalModel2Blockly.g:1106:2: ( ( 'true' ) )
                    // InternalModel2Blockly.g:1107:3: ( 'true' )
                    {
                     before(grammarAccess.getBoolValAccess().getTRUEEnumLiteralDeclaration_0()); 
                    // InternalModel2Blockly.g:1108:3: ( 'true' )
                    // InternalModel2Blockly.g:1108:4: 'true'
                    {
                    match(input,38,FOLLOW_2); 

                    }

                     after(grammarAccess.getBoolValAccess().getTRUEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalModel2Blockly.g:1112:2: ( ( 'false' ) )
                    {
                    // InternalModel2Blockly.g:1112:2: ( ( 'false' ) )
                    // InternalModel2Blockly.g:1113:3: ( 'false' )
                    {
                     before(grammarAccess.getBoolValAccess().getFALSEEnumLiteralDeclaration_1()); 
                    // InternalModel2Blockly.g:1114:3: ( 'false' )
                    // InternalModel2Blockly.g:1114:4: 'false'
                    {
                    match(input,39,FOLLOW_2); 

                    }

                     after(grammarAccess.getBoolValAccess().getFALSEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolVal__Alternatives"


    // $ANTLR start "rule__DomainModel__Group__0"
    // InternalModel2Blockly.g:1122:1: rule__DomainModel__Group__0 : rule__DomainModel__Group__0__Impl rule__DomainModel__Group__1 ;
    public final void rule__DomainModel__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1126:1: ( rule__DomainModel__Group__0__Impl rule__DomainModel__Group__1 )
            // InternalModel2Blockly.g:1127:2: rule__DomainModel__Group__0__Impl rule__DomainModel__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__DomainModel__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__0"


    // $ANTLR start "rule__DomainModel__Group__0__Impl"
    // InternalModel2Blockly.g:1134:1: rule__DomainModel__Group__0__Impl : ( 'domain' ) ;
    public final void rule__DomainModel__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1138:1: ( ( 'domain' ) )
            // InternalModel2Blockly.g:1139:1: ( 'domain' )
            {
            // InternalModel2Blockly.g:1139:1: ( 'domain' )
            // InternalModel2Blockly.g:1140:2: 'domain'
            {
             before(grammarAccess.getDomainModelAccess().getDomainKeyword_0()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getDomainKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__0__Impl"


    // $ANTLR start "rule__DomainModel__Group__1"
    // InternalModel2Blockly.g:1149:1: rule__DomainModel__Group__1 : rule__DomainModel__Group__1__Impl rule__DomainModel__Group__2 ;
    public final void rule__DomainModel__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1153:1: ( rule__DomainModel__Group__1__Impl rule__DomainModel__Group__2 )
            // InternalModel2Blockly.g:1154:2: rule__DomainModel__Group__1__Impl rule__DomainModel__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__1"


    // $ANTLR start "rule__DomainModel__Group__1__Impl"
    // InternalModel2Blockly.g:1161:1: rule__DomainModel__Group__1__Impl : ( ( rule__DomainModel__NameAssignment_1 ) ) ;
    public final void rule__DomainModel__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1165:1: ( ( ( rule__DomainModel__NameAssignment_1 ) ) )
            // InternalModel2Blockly.g:1166:1: ( ( rule__DomainModel__NameAssignment_1 ) )
            {
            // InternalModel2Blockly.g:1166:1: ( ( rule__DomainModel__NameAssignment_1 ) )
            // InternalModel2Blockly.g:1167:2: ( rule__DomainModel__NameAssignment_1 )
            {
             before(grammarAccess.getDomainModelAccess().getNameAssignment_1()); 
            // InternalModel2Blockly.g:1168:2: ( rule__DomainModel__NameAssignment_1 )
            // InternalModel2Blockly.g:1168:3: rule__DomainModel__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getDomainModelAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__1__Impl"


    // $ANTLR start "rule__DomainModel__Group__2"
    // InternalModel2Blockly.g:1176:1: rule__DomainModel__Group__2 : rule__DomainModel__Group__2__Impl rule__DomainModel__Group__3 ;
    public final void rule__DomainModel__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1180:1: ( rule__DomainModel__Group__2__Impl rule__DomainModel__Group__3 )
            // InternalModel2Blockly.g:1181:2: rule__DomainModel__Group__2__Impl rule__DomainModel__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__2"


    // $ANTLR start "rule__DomainModel__Group__2__Impl"
    // InternalModel2Blockly.g:1188:1: rule__DomainModel__Group__2__Impl : ( ( rule__DomainModel__Group_2__0 )? ) ;
    public final void rule__DomainModel__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1192:1: ( ( ( rule__DomainModel__Group_2__0 )? ) )
            // InternalModel2Blockly.g:1193:1: ( ( rule__DomainModel__Group_2__0 )? )
            {
            // InternalModel2Blockly.g:1193:1: ( ( rule__DomainModel__Group_2__0 )? )
            // InternalModel2Blockly.g:1194:2: ( rule__DomainModel__Group_2__0 )?
            {
             before(grammarAccess.getDomainModelAccess().getGroup_2()); 
            // InternalModel2Blockly.g:1195:2: ( rule__DomainModel__Group_2__0 )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==41) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalModel2Blockly.g:1195:3: rule__DomainModel__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__DomainModel__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDomainModelAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__2__Impl"


    // $ANTLR start "rule__DomainModel__Group__3"
    // InternalModel2Blockly.g:1203:1: rule__DomainModel__Group__3 : rule__DomainModel__Group__3__Impl rule__DomainModel__Group__4 ;
    public final void rule__DomainModel__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1207:1: ( rule__DomainModel__Group__3__Impl rule__DomainModel__Group__4 )
            // InternalModel2Blockly.g:1208:2: rule__DomainModel__Group__3__Impl rule__DomainModel__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__3"


    // $ANTLR start "rule__DomainModel__Group__3__Impl"
    // InternalModel2Blockly.g:1215:1: rule__DomainModel__Group__3__Impl : ( ( rule__DomainModel__Group_3__0 )? ) ;
    public final void rule__DomainModel__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1219:1: ( ( ( rule__DomainModel__Group_3__0 )? ) )
            // InternalModel2Blockly.g:1220:1: ( ( rule__DomainModel__Group_3__0 )? )
            {
            // InternalModel2Blockly.g:1220:1: ( ( rule__DomainModel__Group_3__0 )? )
            // InternalModel2Blockly.g:1221:2: ( rule__DomainModel__Group_3__0 )?
            {
             before(grammarAccess.getDomainModelAccess().getGroup_3()); 
            // InternalModel2Blockly.g:1222:2: ( rule__DomainModel__Group_3__0 )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==42) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalModel2Blockly.g:1222:3: rule__DomainModel__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__DomainModel__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDomainModelAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__3__Impl"


    // $ANTLR start "rule__DomainModel__Group__4"
    // InternalModel2Blockly.g:1230:1: rule__DomainModel__Group__4 : rule__DomainModel__Group__4__Impl rule__DomainModel__Group__5 ;
    public final void rule__DomainModel__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1234:1: ( rule__DomainModel__Group__4__Impl rule__DomainModel__Group__5 )
            // InternalModel2Blockly.g:1235:2: rule__DomainModel__Group__4__Impl rule__DomainModel__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__4"


    // $ANTLR start "rule__DomainModel__Group__4__Impl"
    // InternalModel2Blockly.g:1242:1: rule__DomainModel__Group__4__Impl : ( ( rule__DomainModel__Group_4__0 )? ) ;
    public final void rule__DomainModel__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1246:1: ( ( ( rule__DomainModel__Group_4__0 )? ) )
            // InternalModel2Blockly.g:1247:1: ( ( rule__DomainModel__Group_4__0 )? )
            {
            // InternalModel2Blockly.g:1247:1: ( ( rule__DomainModel__Group_4__0 )? )
            // InternalModel2Blockly.g:1248:2: ( rule__DomainModel__Group_4__0 )?
            {
             before(grammarAccess.getDomainModelAccess().getGroup_4()); 
            // InternalModel2Blockly.g:1249:2: ( rule__DomainModel__Group_4__0 )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==43) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalModel2Blockly.g:1249:3: rule__DomainModel__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__DomainModel__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDomainModelAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__4__Impl"


    // $ANTLR start "rule__DomainModel__Group__5"
    // InternalModel2Blockly.g:1257:1: rule__DomainModel__Group__5 : rule__DomainModel__Group__5__Impl rule__DomainModel__Group__6 ;
    public final void rule__DomainModel__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1261:1: ( rule__DomainModel__Group__5__Impl rule__DomainModel__Group__6 )
            // InternalModel2Blockly.g:1262:2: rule__DomainModel__Group__5__Impl rule__DomainModel__Group__6
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__5"


    // $ANTLR start "rule__DomainModel__Group__5__Impl"
    // InternalModel2Blockly.g:1269:1: rule__DomainModel__Group__5__Impl : ( ( rule__DomainModel__WorkspaceAssignment_5 )? ) ;
    public final void rule__DomainModel__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1273:1: ( ( ( rule__DomainModel__WorkspaceAssignment_5 )? ) )
            // InternalModel2Blockly.g:1274:1: ( ( rule__DomainModel__WorkspaceAssignment_5 )? )
            {
            // InternalModel2Blockly.g:1274:1: ( ( rule__DomainModel__WorkspaceAssignment_5 )? )
            // InternalModel2Blockly.g:1275:2: ( rule__DomainModel__WorkspaceAssignment_5 )?
            {
             before(grammarAccess.getDomainModelAccess().getWorkspaceAssignment_5()); 
            // InternalModel2Blockly.g:1276:2: ( rule__DomainModel__WorkspaceAssignment_5 )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==88) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalModel2Blockly.g:1276:3: rule__DomainModel__WorkspaceAssignment_5
                    {
                    pushFollow(FOLLOW_2);
                    rule__DomainModel__WorkspaceAssignment_5();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDomainModelAccess().getWorkspaceAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__5__Impl"


    // $ANTLR start "rule__DomainModel__Group__6"
    // InternalModel2Blockly.g:1284:1: rule__DomainModel__Group__6 : rule__DomainModel__Group__6__Impl rule__DomainModel__Group__7 ;
    public final void rule__DomainModel__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1288:1: ( rule__DomainModel__Group__6__Impl rule__DomainModel__Group__7 )
            // InternalModel2Blockly.g:1289:2: rule__DomainModel__Group__6__Impl rule__DomainModel__Group__7
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__6"


    // $ANTLR start "rule__DomainModel__Group__6__Impl"
    // InternalModel2Blockly.g:1296:1: rule__DomainModel__Group__6__Impl : ( ( rule__DomainModel__CategoriesAssignment_6 )* ) ;
    public final void rule__DomainModel__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1300:1: ( ( ( rule__DomainModel__CategoriesAssignment_6 )* ) )
            // InternalModel2Blockly.g:1301:1: ( ( rule__DomainModel__CategoriesAssignment_6 )* )
            {
            // InternalModel2Blockly.g:1301:1: ( ( rule__DomainModel__CategoriesAssignment_6 )* )
            // InternalModel2Blockly.g:1302:2: ( rule__DomainModel__CategoriesAssignment_6 )*
            {
             before(grammarAccess.getDomainModelAccess().getCategoriesAssignment_6()); 
            // InternalModel2Blockly.g:1303:2: ( rule__DomainModel__CategoriesAssignment_6 )*
            loop16:
            do {
                int alt16=2;
                int LA16_0 = input.LA(1);

                if ( (LA16_0==44) ) {
                    alt16=1;
                }


                switch (alt16) {
            	case 1 :
            	    // InternalModel2Blockly.g:1303:3: rule__DomainModel__CategoriesAssignment_6
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__DomainModel__CategoriesAssignment_6();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop16;
                }
            } while (true);

             after(grammarAccess.getDomainModelAccess().getCategoriesAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__6__Impl"


    // $ANTLR start "rule__DomainModel__Group__7"
    // InternalModel2Blockly.g:1311:1: rule__DomainModel__Group__7 : rule__DomainModel__Group__7__Impl rule__DomainModel__Group__8 ;
    public final void rule__DomainModel__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1315:1: ( rule__DomainModel__Group__7__Impl rule__DomainModel__Group__8 )
            // InternalModel2Blockly.g:1316:2: rule__DomainModel__Group__7__Impl rule__DomainModel__Group__8
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__7"


    // $ANTLR start "rule__DomainModel__Group__7__Impl"
    // InternalModel2Blockly.g:1323:1: rule__DomainModel__Group__7__Impl : ( ( rule__DomainModel__ClassesAssignment_7 )* ) ;
    public final void rule__DomainModel__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1327:1: ( ( ( rule__DomainModel__ClassesAssignment_7 )* ) )
            // InternalModel2Blockly.g:1328:1: ( ( rule__DomainModel__ClassesAssignment_7 )* )
            {
            // InternalModel2Blockly.g:1328:1: ( ( rule__DomainModel__ClassesAssignment_7 )* )
            // InternalModel2Blockly.g:1329:2: ( rule__DomainModel__ClassesAssignment_7 )*
            {
             before(grammarAccess.getDomainModelAccess().getClassesAssignment_7()); 
            // InternalModel2Blockly.g:1330:2: ( rule__DomainModel__ClassesAssignment_7 )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==47||(LA17_0>=89 && LA17_0<=90)) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalModel2Blockly.g:1330:3: rule__DomainModel__ClassesAssignment_7
            	    {
            	    pushFollow(FOLLOW_7);
            	    rule__DomainModel__ClassesAssignment_7();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

             after(grammarAccess.getDomainModelAccess().getClassesAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__7__Impl"


    // $ANTLR start "rule__DomainModel__Group__8"
    // InternalModel2Blockly.g:1338:1: rule__DomainModel__Group__8 : rule__DomainModel__Group__8__Impl rule__DomainModel__Group__9 ;
    public final void rule__DomainModel__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1342:1: ( rule__DomainModel__Group__8__Impl rule__DomainModel__Group__9 )
            // InternalModel2Blockly.g:1343:2: rule__DomainModel__Group__8__Impl rule__DomainModel__Group__9
            {
            pushFollow(FOLLOW_5);
            rule__DomainModel__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__8"


    // $ANTLR start "rule__DomainModel__Group__8__Impl"
    // InternalModel2Blockly.g:1350:1: rule__DomainModel__Group__8__Impl : ( ( rule__DomainModel__ConstraintsAssignment_8 )* ) ;
    public final void rule__DomainModel__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1354:1: ( ( ( rule__DomainModel__ConstraintsAssignment_8 )* ) )
            // InternalModel2Blockly.g:1355:1: ( ( rule__DomainModel__ConstraintsAssignment_8 )* )
            {
            // InternalModel2Blockly.g:1355:1: ( ( rule__DomainModel__ConstraintsAssignment_8 )* )
            // InternalModel2Blockly.g:1356:2: ( rule__DomainModel__ConstraintsAssignment_8 )*
            {
             before(grammarAccess.getDomainModelAccess().getConstraintsAssignment_8()); 
            // InternalModel2Blockly.g:1357:2: ( rule__DomainModel__ConstraintsAssignment_8 )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==82) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalModel2Blockly.g:1357:3: rule__DomainModel__ConstraintsAssignment_8
            	    {
            	    pushFollow(FOLLOW_8);
            	    rule__DomainModel__ConstraintsAssignment_8();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

             after(grammarAccess.getDomainModelAccess().getConstraintsAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__8__Impl"


    // $ANTLR start "rule__DomainModel__Group__9"
    // InternalModel2Blockly.g:1365:1: rule__DomainModel__Group__9 : rule__DomainModel__Group__9__Impl ;
    public final void rule__DomainModel__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1369:1: ( rule__DomainModel__Group__9__Impl )
            // InternalModel2Blockly.g:1370:2: rule__DomainModel__Group__9__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__Group__9__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__9"


    // $ANTLR start "rule__DomainModel__Group__9__Impl"
    // InternalModel2Blockly.g:1376:1: rule__DomainModel__Group__9__Impl : ( ( rule__DomainModel__ValidationsAssignment_9 )* ) ;
    public final void rule__DomainModel__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1380:1: ( ( ( rule__DomainModel__ValidationsAssignment_9 )* ) )
            // InternalModel2Blockly.g:1381:1: ( ( rule__DomainModel__ValidationsAssignment_9 )* )
            {
            // InternalModel2Blockly.g:1381:1: ( ( rule__DomainModel__ValidationsAssignment_9 )* )
            // InternalModel2Blockly.g:1382:2: ( rule__DomainModel__ValidationsAssignment_9 )*
            {
             before(grammarAccess.getDomainModelAccess().getValidationsAssignment_9()); 
            // InternalModel2Blockly.g:1383:2: ( rule__DomainModel__ValidationsAssignment_9 )*
            loop19:
            do {
                int alt19=2;
                int LA19_0 = input.LA(1);

                if ( (LA19_0==86) ) {
                    alt19=1;
                }


                switch (alt19) {
            	case 1 :
            	    // InternalModel2Blockly.g:1383:3: rule__DomainModel__ValidationsAssignment_9
            	    {
            	    pushFollow(FOLLOW_9);
            	    rule__DomainModel__ValidationsAssignment_9();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop19;
                }
            } while (true);

             after(grammarAccess.getDomainModelAccess().getValidationsAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group__9__Impl"


    // $ANTLR start "rule__DomainModel__Group_2__0"
    // InternalModel2Blockly.g:1392:1: rule__DomainModel__Group_2__0 : rule__DomainModel__Group_2__0__Impl rule__DomainModel__Group_2__1 ;
    public final void rule__DomainModel__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1396:1: ( rule__DomainModel__Group_2__0__Impl rule__DomainModel__Group_2__1 )
            // InternalModel2Blockly.g:1397:2: rule__DomainModel__Group_2__0__Impl rule__DomainModel__Group_2__1
            {
            pushFollow(FOLLOW_10);
            rule__DomainModel__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_2__0"


    // $ANTLR start "rule__DomainModel__Group_2__0__Impl"
    // InternalModel2Blockly.g:1404:1: rule__DomainModel__Group_2__0__Impl : ( 'codeLanguage' ) ;
    public final void rule__DomainModel__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1408:1: ( ( 'codeLanguage' ) )
            // InternalModel2Blockly.g:1409:1: ( 'codeLanguage' )
            {
            // InternalModel2Blockly.g:1409:1: ( 'codeLanguage' )
            // InternalModel2Blockly.g:1410:2: 'codeLanguage'
            {
             before(grammarAccess.getDomainModelAccess().getCodeLanguageKeyword_2_0()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getCodeLanguageKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_2__0__Impl"


    // $ANTLR start "rule__DomainModel__Group_2__1"
    // InternalModel2Blockly.g:1419:1: rule__DomainModel__Group_2__1 : rule__DomainModel__Group_2__1__Impl ;
    public final void rule__DomainModel__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1423:1: ( rule__DomainModel__Group_2__1__Impl )
            // InternalModel2Blockly.g:1424:2: rule__DomainModel__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_2__1"


    // $ANTLR start "rule__DomainModel__Group_2__1__Impl"
    // InternalModel2Blockly.g:1430:1: rule__DomainModel__Group_2__1__Impl : ( ( rule__DomainModel__CodeLanguageAssignment_2_1 ) ) ;
    public final void rule__DomainModel__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1434:1: ( ( ( rule__DomainModel__CodeLanguageAssignment_2_1 ) ) )
            // InternalModel2Blockly.g:1435:1: ( ( rule__DomainModel__CodeLanguageAssignment_2_1 ) )
            {
            // InternalModel2Blockly.g:1435:1: ( ( rule__DomainModel__CodeLanguageAssignment_2_1 ) )
            // InternalModel2Blockly.g:1436:2: ( rule__DomainModel__CodeLanguageAssignment_2_1 )
            {
             before(grammarAccess.getDomainModelAccess().getCodeLanguageAssignment_2_1()); 
            // InternalModel2Blockly.g:1437:2: ( rule__DomainModel__CodeLanguageAssignment_2_1 )
            // InternalModel2Blockly.g:1437:3: rule__DomainModel__CodeLanguageAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__CodeLanguageAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getDomainModelAccess().getCodeLanguageAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_2__1__Impl"


    // $ANTLR start "rule__DomainModel__Group_3__0"
    // InternalModel2Blockly.g:1446:1: rule__DomainModel__Group_3__0 : rule__DomainModel__Group_3__0__Impl rule__DomainModel__Group_3__1 ;
    public final void rule__DomainModel__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1450:1: ( rule__DomainModel__Group_3__0__Impl rule__DomainModel__Group_3__1 )
            // InternalModel2Blockly.g:1451:2: rule__DomainModel__Group_3__0__Impl rule__DomainModel__Group_3__1
            {
            pushFollow(FOLLOW_10);
            rule__DomainModel__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_3__0"


    // $ANTLR start "rule__DomainModel__Group_3__0__Impl"
    // InternalModel2Blockly.g:1458:1: rule__DomainModel__Group_3__0__Impl : ( 'codeFileExtension' ) ;
    public final void rule__DomainModel__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1462:1: ( ( 'codeFileExtension' ) )
            // InternalModel2Blockly.g:1463:1: ( 'codeFileExtension' )
            {
            // InternalModel2Blockly.g:1463:1: ( 'codeFileExtension' )
            // InternalModel2Blockly.g:1464:2: 'codeFileExtension'
            {
             before(grammarAccess.getDomainModelAccess().getCodeFileExtensionKeyword_3_0()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getCodeFileExtensionKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_3__0__Impl"


    // $ANTLR start "rule__DomainModel__Group_3__1"
    // InternalModel2Blockly.g:1473:1: rule__DomainModel__Group_3__1 : rule__DomainModel__Group_3__1__Impl ;
    public final void rule__DomainModel__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1477:1: ( rule__DomainModel__Group_3__1__Impl )
            // InternalModel2Blockly.g:1478:2: rule__DomainModel__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_3__1"


    // $ANTLR start "rule__DomainModel__Group_3__1__Impl"
    // InternalModel2Blockly.g:1484:1: rule__DomainModel__Group_3__1__Impl : ( ( rule__DomainModel__CodeFileExtensionAssignment_3_1 ) ) ;
    public final void rule__DomainModel__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1488:1: ( ( ( rule__DomainModel__CodeFileExtensionAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:1489:1: ( ( rule__DomainModel__CodeFileExtensionAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:1489:1: ( ( rule__DomainModel__CodeFileExtensionAssignment_3_1 ) )
            // InternalModel2Blockly.g:1490:2: ( rule__DomainModel__CodeFileExtensionAssignment_3_1 )
            {
             before(grammarAccess.getDomainModelAccess().getCodeFileExtensionAssignment_3_1()); 
            // InternalModel2Blockly.g:1491:2: ( rule__DomainModel__CodeFileExtensionAssignment_3_1 )
            // InternalModel2Blockly.g:1491:3: rule__DomainModel__CodeFileExtensionAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__CodeFileExtensionAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getDomainModelAccess().getCodeFileExtensionAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_3__1__Impl"


    // $ANTLR start "rule__DomainModel__Group_4__0"
    // InternalModel2Blockly.g:1500:1: rule__DomainModel__Group_4__0 : rule__DomainModel__Group_4__0__Impl rule__DomainModel__Group_4__1 ;
    public final void rule__DomainModel__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1504:1: ( rule__DomainModel__Group_4__0__Impl rule__DomainModel__Group_4__1 )
            // InternalModel2Blockly.g:1505:2: rule__DomainModel__Group_4__0__Impl rule__DomainModel__Group_4__1
            {
            pushFollow(FOLLOW_10);
            rule__DomainModel__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_4__0"


    // $ANTLR start "rule__DomainModel__Group_4__0__Impl"
    // InternalModel2Blockly.g:1512:1: rule__DomainModel__Group_4__0__Impl : ( 'runtimeKind' ) ;
    public final void rule__DomainModel__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1516:1: ( ( 'runtimeKind' ) )
            // InternalModel2Blockly.g:1517:1: ( 'runtimeKind' )
            {
            // InternalModel2Blockly.g:1517:1: ( 'runtimeKind' )
            // InternalModel2Blockly.g:1518:2: 'runtimeKind'
            {
             before(grammarAccess.getDomainModelAccess().getRuntimeKindKeyword_4_0()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getRuntimeKindKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_4__0__Impl"


    // $ANTLR start "rule__DomainModel__Group_4__1"
    // InternalModel2Blockly.g:1527:1: rule__DomainModel__Group_4__1 : rule__DomainModel__Group_4__1__Impl ;
    public final void rule__DomainModel__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1531:1: ( rule__DomainModel__Group_4__1__Impl )
            // InternalModel2Blockly.g:1532:2: rule__DomainModel__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_4__1"


    // $ANTLR start "rule__DomainModel__Group_4__1__Impl"
    // InternalModel2Blockly.g:1538:1: rule__DomainModel__Group_4__1__Impl : ( ( rule__DomainModel__RuntimeKindAssignment_4_1 ) ) ;
    public final void rule__DomainModel__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1542:1: ( ( ( rule__DomainModel__RuntimeKindAssignment_4_1 ) ) )
            // InternalModel2Blockly.g:1543:1: ( ( rule__DomainModel__RuntimeKindAssignment_4_1 ) )
            {
            // InternalModel2Blockly.g:1543:1: ( ( rule__DomainModel__RuntimeKindAssignment_4_1 ) )
            // InternalModel2Blockly.g:1544:2: ( rule__DomainModel__RuntimeKindAssignment_4_1 )
            {
             before(grammarAccess.getDomainModelAccess().getRuntimeKindAssignment_4_1()); 
            // InternalModel2Blockly.g:1545:2: ( rule__DomainModel__RuntimeKindAssignment_4_1 )
            // InternalModel2Blockly.g:1545:3: rule__DomainModel__RuntimeKindAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__DomainModel__RuntimeKindAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getDomainModelAccess().getRuntimeKindAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__Group_4__1__Impl"


    // $ANTLR start "rule__CategoryDef__Group__0"
    // InternalModel2Blockly.g:1554:1: rule__CategoryDef__Group__0 : rule__CategoryDef__Group__0__Impl rule__CategoryDef__Group__1 ;
    public final void rule__CategoryDef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1558:1: ( rule__CategoryDef__Group__0__Impl rule__CategoryDef__Group__1 )
            // InternalModel2Blockly.g:1559:2: rule__CategoryDef__Group__0__Impl rule__CategoryDef__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__CategoryDef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__0"


    // $ANTLR start "rule__CategoryDef__Group__0__Impl"
    // InternalModel2Blockly.g:1566:1: rule__CategoryDef__Group__0__Impl : ( 'category' ) ;
    public final void rule__CategoryDef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1570:1: ( ( 'category' ) )
            // InternalModel2Blockly.g:1571:1: ( 'category' )
            {
            // InternalModel2Blockly.g:1571:1: ( 'category' )
            // InternalModel2Blockly.g:1572:2: 'category'
            {
             before(grammarAccess.getCategoryDefAccess().getCategoryKeyword_0()); 
            match(input,44,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getCategoryKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__0__Impl"


    // $ANTLR start "rule__CategoryDef__Group__1"
    // InternalModel2Blockly.g:1581:1: rule__CategoryDef__Group__1 : rule__CategoryDef__Group__1__Impl rule__CategoryDef__Group__2 ;
    public final void rule__CategoryDef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1585:1: ( rule__CategoryDef__Group__1__Impl rule__CategoryDef__Group__2 )
            // InternalModel2Blockly.g:1586:2: rule__CategoryDef__Group__1__Impl rule__CategoryDef__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__CategoryDef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__1"


    // $ANTLR start "rule__CategoryDef__Group__1__Impl"
    // InternalModel2Blockly.g:1593:1: rule__CategoryDef__Group__1__Impl : ( ( rule__CategoryDef__NameAssignment_1 ) ) ;
    public final void rule__CategoryDef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1597:1: ( ( ( rule__CategoryDef__NameAssignment_1 ) ) )
            // InternalModel2Blockly.g:1598:1: ( ( rule__CategoryDef__NameAssignment_1 ) )
            {
            // InternalModel2Blockly.g:1598:1: ( ( rule__CategoryDef__NameAssignment_1 ) )
            // InternalModel2Blockly.g:1599:2: ( rule__CategoryDef__NameAssignment_1 )
            {
             before(grammarAccess.getCategoryDefAccess().getNameAssignment_1()); 
            // InternalModel2Blockly.g:1600:2: ( rule__CategoryDef__NameAssignment_1 )
            // InternalModel2Blockly.g:1600:3: rule__CategoryDef__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCategoryDefAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__1__Impl"


    // $ANTLR start "rule__CategoryDef__Group__2"
    // InternalModel2Blockly.g:1608:1: rule__CategoryDef__Group__2 : rule__CategoryDef__Group__2__Impl rule__CategoryDef__Group__3 ;
    public final void rule__CategoryDef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1612:1: ( rule__CategoryDef__Group__2__Impl rule__CategoryDef__Group__3 )
            // InternalModel2Blockly.g:1613:2: rule__CategoryDef__Group__2__Impl rule__CategoryDef__Group__3
            {
            pushFollow(FOLLOW_11);
            rule__CategoryDef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__2"


    // $ANTLR start "rule__CategoryDef__Group__2__Impl"
    // InternalModel2Blockly.g:1620:1: rule__CategoryDef__Group__2__Impl : ( ( rule__CategoryDef__Group_2__0 )? ) ;
    public final void rule__CategoryDef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1624:1: ( ( ( rule__CategoryDef__Group_2__0 )? ) )
            // InternalModel2Blockly.g:1625:1: ( ( rule__CategoryDef__Group_2__0 )? )
            {
            // InternalModel2Blockly.g:1625:1: ( ( rule__CategoryDef__Group_2__0 )? )
            // InternalModel2Blockly.g:1626:2: ( rule__CategoryDef__Group_2__0 )?
            {
             before(grammarAccess.getCategoryDefAccess().getGroup_2()); 
            // InternalModel2Blockly.g:1627:2: ( rule__CategoryDef__Group_2__0 )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==33) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalModel2Blockly.g:1627:3: rule__CategoryDef__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CategoryDef__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCategoryDefAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__2__Impl"


    // $ANTLR start "rule__CategoryDef__Group__3"
    // InternalModel2Blockly.g:1635:1: rule__CategoryDef__Group__3 : rule__CategoryDef__Group__3__Impl rule__CategoryDef__Group__4 ;
    public final void rule__CategoryDef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1639:1: ( rule__CategoryDef__Group__3__Impl rule__CategoryDef__Group__4 )
            // InternalModel2Blockly.g:1640:2: rule__CategoryDef__Group__3__Impl rule__CategoryDef__Group__4
            {
            pushFollow(FOLLOW_11);
            rule__CategoryDef__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__3"


    // $ANTLR start "rule__CategoryDef__Group__3__Impl"
    // InternalModel2Blockly.g:1647:1: rule__CategoryDef__Group__3__Impl : ( ( rule__CategoryDef__Group_3__0 )? ) ;
    public final void rule__CategoryDef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1651:1: ( ( ( rule__CategoryDef__Group_3__0 )? ) )
            // InternalModel2Blockly.g:1652:1: ( ( rule__CategoryDef__Group_3__0 )? )
            {
            // InternalModel2Blockly.g:1652:1: ( ( rule__CategoryDef__Group_3__0 )? )
            // InternalModel2Blockly.g:1653:2: ( rule__CategoryDef__Group_3__0 )?
            {
             before(grammarAccess.getCategoryDefAccess().getGroup_3()); 
            // InternalModel2Blockly.g:1654:2: ( rule__CategoryDef__Group_3__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==32) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalModel2Blockly.g:1654:3: rule__CategoryDef__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CategoryDef__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCategoryDefAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__3__Impl"


    // $ANTLR start "rule__CategoryDef__Group__4"
    // InternalModel2Blockly.g:1662:1: rule__CategoryDef__Group__4 : rule__CategoryDef__Group__4__Impl ;
    public final void rule__CategoryDef__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1666:1: ( rule__CategoryDef__Group__4__Impl )
            // InternalModel2Blockly.g:1667:2: rule__CategoryDef__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__4"


    // $ANTLR start "rule__CategoryDef__Group__4__Impl"
    // InternalModel2Blockly.g:1673:1: rule__CategoryDef__Group__4__Impl : ( ( rule__CategoryDef__Group_4__0 )? ) ;
    public final void rule__CategoryDef__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1677:1: ( ( ( rule__CategoryDef__Group_4__0 )? ) )
            // InternalModel2Blockly.g:1678:1: ( ( rule__CategoryDef__Group_4__0 )? )
            {
            // InternalModel2Blockly.g:1678:1: ( ( rule__CategoryDef__Group_4__0 )? )
            // InternalModel2Blockly.g:1679:2: ( rule__CategoryDef__Group_4__0 )?
            {
             before(grammarAccess.getCategoryDefAccess().getGroup_4()); 
            // InternalModel2Blockly.g:1680:2: ( rule__CategoryDef__Group_4__0 )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==45) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalModel2Blockly.g:1680:3: rule__CategoryDef__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CategoryDef__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCategoryDefAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group__4__Impl"


    // $ANTLR start "rule__CategoryDef__Group_2__0"
    // InternalModel2Blockly.g:1689:1: rule__CategoryDef__Group_2__0 : rule__CategoryDef__Group_2__0__Impl rule__CategoryDef__Group_2__1 ;
    public final void rule__CategoryDef__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1693:1: ( rule__CategoryDef__Group_2__0__Impl rule__CategoryDef__Group_2__1 )
            // InternalModel2Blockly.g:1694:2: rule__CategoryDef__Group_2__0__Impl rule__CategoryDef__Group_2__1
            {
            pushFollow(FOLLOW_10);
            rule__CategoryDef__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_2__0"


    // $ANTLR start "rule__CategoryDef__Group_2__0__Impl"
    // InternalModel2Blockly.g:1701:1: rule__CategoryDef__Group_2__0__Impl : ( 'label' ) ;
    public final void rule__CategoryDef__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1705:1: ( ( 'label' ) )
            // InternalModel2Blockly.g:1706:1: ( 'label' )
            {
            // InternalModel2Blockly.g:1706:1: ( 'label' )
            // InternalModel2Blockly.g:1707:2: 'label'
            {
             before(grammarAccess.getCategoryDefAccess().getLabelKeyword_2_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getLabelKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_2__0__Impl"


    // $ANTLR start "rule__CategoryDef__Group_2__1"
    // InternalModel2Blockly.g:1716:1: rule__CategoryDef__Group_2__1 : rule__CategoryDef__Group_2__1__Impl ;
    public final void rule__CategoryDef__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1720:1: ( rule__CategoryDef__Group_2__1__Impl )
            // InternalModel2Blockly.g:1721:2: rule__CategoryDef__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_2__1"


    // $ANTLR start "rule__CategoryDef__Group_2__1__Impl"
    // InternalModel2Blockly.g:1727:1: rule__CategoryDef__Group_2__1__Impl : ( ( rule__CategoryDef__LabelAssignment_2_1 ) ) ;
    public final void rule__CategoryDef__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1731:1: ( ( ( rule__CategoryDef__LabelAssignment_2_1 ) ) )
            // InternalModel2Blockly.g:1732:1: ( ( rule__CategoryDef__LabelAssignment_2_1 ) )
            {
            // InternalModel2Blockly.g:1732:1: ( ( rule__CategoryDef__LabelAssignment_2_1 ) )
            // InternalModel2Blockly.g:1733:2: ( rule__CategoryDef__LabelAssignment_2_1 )
            {
             before(grammarAccess.getCategoryDefAccess().getLabelAssignment_2_1()); 
            // InternalModel2Blockly.g:1734:2: ( rule__CategoryDef__LabelAssignment_2_1 )
            // InternalModel2Blockly.g:1734:3: rule__CategoryDef__LabelAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__LabelAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getCategoryDefAccess().getLabelAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_2__1__Impl"


    // $ANTLR start "rule__CategoryDef__Group_3__0"
    // InternalModel2Blockly.g:1743:1: rule__CategoryDef__Group_3__0 : rule__CategoryDef__Group_3__0__Impl rule__CategoryDef__Group_3__1 ;
    public final void rule__CategoryDef__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1747:1: ( rule__CategoryDef__Group_3__0__Impl rule__CategoryDef__Group_3__1 )
            // InternalModel2Blockly.g:1748:2: rule__CategoryDef__Group_3__0__Impl rule__CategoryDef__Group_3__1
            {
            pushFollow(FOLLOW_12);
            rule__CategoryDef__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_3__0"


    // $ANTLR start "rule__CategoryDef__Group_3__0__Impl"
    // InternalModel2Blockly.g:1755:1: rule__CategoryDef__Group_3__0__Impl : ( 'colour' ) ;
    public final void rule__CategoryDef__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1759:1: ( ( 'colour' ) )
            // InternalModel2Blockly.g:1760:1: ( 'colour' )
            {
            // InternalModel2Blockly.g:1760:1: ( 'colour' )
            // InternalModel2Blockly.g:1761:2: 'colour'
            {
             before(grammarAccess.getCategoryDefAccess().getColourKeyword_3_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getColourKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_3__0__Impl"


    // $ANTLR start "rule__CategoryDef__Group_3__1"
    // InternalModel2Blockly.g:1770:1: rule__CategoryDef__Group_3__1 : rule__CategoryDef__Group_3__1__Impl ;
    public final void rule__CategoryDef__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1774:1: ( rule__CategoryDef__Group_3__1__Impl )
            // InternalModel2Blockly.g:1775:2: rule__CategoryDef__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_3__1"


    // $ANTLR start "rule__CategoryDef__Group_3__1__Impl"
    // InternalModel2Blockly.g:1781:1: rule__CategoryDef__Group_3__1__Impl : ( ( rule__CategoryDef__ColourAssignment_3_1 ) ) ;
    public final void rule__CategoryDef__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1785:1: ( ( ( rule__CategoryDef__ColourAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:1786:1: ( ( rule__CategoryDef__ColourAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:1786:1: ( ( rule__CategoryDef__ColourAssignment_3_1 ) )
            // InternalModel2Blockly.g:1787:2: ( rule__CategoryDef__ColourAssignment_3_1 )
            {
             before(grammarAccess.getCategoryDefAccess().getColourAssignment_3_1()); 
            // InternalModel2Blockly.g:1788:2: ( rule__CategoryDef__ColourAssignment_3_1 )
            // InternalModel2Blockly.g:1788:3: rule__CategoryDef__ColourAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__ColourAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getCategoryDefAccess().getColourAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_3__1__Impl"


    // $ANTLR start "rule__CategoryDef__Group_4__0"
    // InternalModel2Blockly.g:1797:1: rule__CategoryDef__Group_4__0 : rule__CategoryDef__Group_4__0__Impl rule__CategoryDef__Group_4__1 ;
    public final void rule__CategoryDef__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1801:1: ( rule__CategoryDef__Group_4__0__Impl rule__CategoryDef__Group_4__1 )
            // InternalModel2Blockly.g:1802:2: rule__CategoryDef__Group_4__0__Impl rule__CategoryDef__Group_4__1
            {
            pushFollow(FOLLOW_13);
            rule__CategoryDef__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__0"


    // $ANTLR start "rule__CategoryDef__Group_4__0__Impl"
    // InternalModel2Blockly.g:1809:1: rule__CategoryDef__Group_4__0__Impl : ( '{' ) ;
    public final void rule__CategoryDef__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1813:1: ( ( '{' ) )
            // InternalModel2Blockly.g:1814:1: ( '{' )
            {
            // InternalModel2Blockly.g:1814:1: ( '{' )
            // InternalModel2Blockly.g:1815:2: '{'
            {
             before(grammarAccess.getCategoryDefAccess().getLeftCurlyBracketKeyword_4_0()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getLeftCurlyBracketKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__0__Impl"


    // $ANTLR start "rule__CategoryDef__Group_4__1"
    // InternalModel2Blockly.g:1824:1: rule__CategoryDef__Group_4__1 : rule__CategoryDef__Group_4__1__Impl rule__CategoryDef__Group_4__2 ;
    public final void rule__CategoryDef__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1828:1: ( rule__CategoryDef__Group_4__1__Impl rule__CategoryDef__Group_4__2 )
            // InternalModel2Blockly.g:1829:2: rule__CategoryDef__Group_4__1__Impl rule__CategoryDef__Group_4__2
            {
            pushFollow(FOLLOW_13);
            rule__CategoryDef__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__1"


    // $ANTLR start "rule__CategoryDef__Group_4__1__Impl"
    // InternalModel2Blockly.g:1836:1: rule__CategoryDef__Group_4__1__Impl : ( ( rule__CategoryDef__SubcategoriesAssignment_4_1 )* ) ;
    public final void rule__CategoryDef__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1840:1: ( ( ( rule__CategoryDef__SubcategoriesAssignment_4_1 )* ) )
            // InternalModel2Blockly.g:1841:1: ( ( rule__CategoryDef__SubcategoriesAssignment_4_1 )* )
            {
            // InternalModel2Blockly.g:1841:1: ( ( rule__CategoryDef__SubcategoriesAssignment_4_1 )* )
            // InternalModel2Blockly.g:1842:2: ( rule__CategoryDef__SubcategoriesAssignment_4_1 )*
            {
             before(grammarAccess.getCategoryDefAccess().getSubcategoriesAssignment_4_1()); 
            // InternalModel2Blockly.g:1843:2: ( rule__CategoryDef__SubcategoriesAssignment_4_1 )*
            loop23:
            do {
                int alt23=2;
                int LA23_0 = input.LA(1);

                if ( (LA23_0==44) ) {
                    alt23=1;
                }


                switch (alt23) {
            	case 1 :
            	    // InternalModel2Blockly.g:1843:3: rule__CategoryDef__SubcategoriesAssignment_4_1
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__CategoryDef__SubcategoriesAssignment_4_1();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);

             after(grammarAccess.getCategoryDefAccess().getSubcategoriesAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__1__Impl"


    // $ANTLR start "rule__CategoryDef__Group_4__2"
    // InternalModel2Blockly.g:1851:1: rule__CategoryDef__Group_4__2 : rule__CategoryDef__Group_4__2__Impl ;
    public final void rule__CategoryDef__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1855:1: ( rule__CategoryDef__Group_4__2__Impl )
            // InternalModel2Blockly.g:1856:2: rule__CategoryDef__Group_4__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CategoryDef__Group_4__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__2"


    // $ANTLR start "rule__CategoryDef__Group_4__2__Impl"
    // InternalModel2Blockly.g:1862:1: rule__CategoryDef__Group_4__2__Impl : ( '}' ) ;
    public final void rule__CategoryDef__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1866:1: ( ( '}' ) )
            // InternalModel2Blockly.g:1867:1: ( '}' )
            {
            // InternalModel2Blockly.g:1867:1: ( '}' )
            // InternalModel2Blockly.g:1868:2: '}'
            {
             before(grammarAccess.getCategoryDefAccess().getRightCurlyBracketKeyword_4_2()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getRightCurlyBracketKeyword_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__Group_4__2__Impl"


    // $ANTLR start "rule__ClassDef__Group__0"
    // InternalModel2Blockly.g:1878:1: rule__ClassDef__Group__0 : rule__ClassDef__Group__0__Impl rule__ClassDef__Group__1 ;
    public final void rule__ClassDef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1882:1: ( rule__ClassDef__Group__0__Impl rule__ClassDef__Group__1 )
            // InternalModel2Blockly.g:1883:2: rule__ClassDef__Group__0__Impl rule__ClassDef__Group__1
            {
            pushFollow(FOLLOW_14);
            rule__ClassDef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__0"


    // $ANTLR start "rule__ClassDef__Group__0__Impl"
    // InternalModel2Blockly.g:1890:1: rule__ClassDef__Group__0__Impl : ( ( rule__ClassDef__AbstractAssignment_0 )? ) ;
    public final void rule__ClassDef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1894:1: ( ( ( rule__ClassDef__AbstractAssignment_0 )? ) )
            // InternalModel2Blockly.g:1895:1: ( ( rule__ClassDef__AbstractAssignment_0 )? )
            {
            // InternalModel2Blockly.g:1895:1: ( ( rule__ClassDef__AbstractAssignment_0 )? )
            // InternalModel2Blockly.g:1896:2: ( rule__ClassDef__AbstractAssignment_0 )?
            {
             before(grammarAccess.getClassDefAccess().getAbstractAssignment_0()); 
            // InternalModel2Blockly.g:1897:2: ( rule__ClassDef__AbstractAssignment_0 )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==89) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalModel2Blockly.g:1897:3: rule__ClassDef__AbstractAssignment_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__AbstractAssignment_0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getAbstractAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__0__Impl"


    // $ANTLR start "rule__ClassDef__Group__1"
    // InternalModel2Blockly.g:1905:1: rule__ClassDef__Group__1 : rule__ClassDef__Group__1__Impl rule__ClassDef__Group__2 ;
    public final void rule__ClassDef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1909:1: ( rule__ClassDef__Group__1__Impl rule__ClassDef__Group__2 )
            // InternalModel2Blockly.g:1910:2: rule__ClassDef__Group__1__Impl rule__ClassDef__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__ClassDef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__1"


    // $ANTLR start "rule__ClassDef__Group__1__Impl"
    // InternalModel2Blockly.g:1917:1: rule__ClassDef__Group__1__Impl : ( ( rule__ClassDef__Group_1__0 )? ) ;
    public final void rule__ClassDef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1921:1: ( ( ( rule__ClassDef__Group_1__0 )? ) )
            // InternalModel2Blockly.g:1922:1: ( ( rule__ClassDef__Group_1__0 )? )
            {
            // InternalModel2Blockly.g:1922:1: ( ( rule__ClassDef__Group_1__0 )? )
            // InternalModel2Blockly.g:1923:2: ( rule__ClassDef__Group_1__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_1()); 
            // InternalModel2Blockly.g:1924:2: ( rule__ClassDef__Group_1__0 )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==90) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalModel2Blockly.g:1924:3: rule__ClassDef__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_1__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__1__Impl"


    // $ANTLR start "rule__ClassDef__Group__2"
    // InternalModel2Blockly.g:1932:1: rule__ClassDef__Group__2 : rule__ClassDef__Group__2__Impl rule__ClassDef__Group__3 ;
    public final void rule__ClassDef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1936:1: ( rule__ClassDef__Group__2__Impl rule__ClassDef__Group__3 )
            // InternalModel2Blockly.g:1937:2: rule__ClassDef__Group__2__Impl rule__ClassDef__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__ClassDef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__2"


    // $ANTLR start "rule__ClassDef__Group__2__Impl"
    // InternalModel2Blockly.g:1944:1: rule__ClassDef__Group__2__Impl : ( 'class' ) ;
    public final void rule__ClassDef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1948:1: ( ( 'class' ) )
            // InternalModel2Blockly.g:1949:1: ( 'class' )
            {
            // InternalModel2Blockly.g:1949:1: ( 'class' )
            // InternalModel2Blockly.g:1950:2: 'class'
            {
             before(grammarAccess.getClassDefAccess().getClassKeyword_2()); 
            match(input,47,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getClassKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__2__Impl"


    // $ANTLR start "rule__ClassDef__Group__3"
    // InternalModel2Blockly.g:1959:1: rule__ClassDef__Group__3 : rule__ClassDef__Group__3__Impl rule__ClassDef__Group__4 ;
    public final void rule__ClassDef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1963:1: ( rule__ClassDef__Group__3__Impl rule__ClassDef__Group__4 )
            // InternalModel2Blockly.g:1964:2: rule__ClassDef__Group__3__Impl rule__ClassDef__Group__4
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__3"


    // $ANTLR start "rule__ClassDef__Group__3__Impl"
    // InternalModel2Blockly.g:1971:1: rule__ClassDef__Group__3__Impl : ( ( rule__ClassDef__NameAssignment_3 ) ) ;
    public final void rule__ClassDef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1975:1: ( ( ( rule__ClassDef__NameAssignment_3 ) ) )
            // InternalModel2Blockly.g:1976:1: ( ( rule__ClassDef__NameAssignment_3 ) )
            {
            // InternalModel2Blockly.g:1976:1: ( ( rule__ClassDef__NameAssignment_3 ) )
            // InternalModel2Blockly.g:1977:2: ( rule__ClassDef__NameAssignment_3 )
            {
             before(grammarAccess.getClassDefAccess().getNameAssignment_3()); 
            // InternalModel2Blockly.g:1978:2: ( rule__ClassDef__NameAssignment_3 )
            // InternalModel2Blockly.g:1978:3: rule__ClassDef__NameAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__NameAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getNameAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__3__Impl"


    // $ANTLR start "rule__ClassDef__Group__4"
    // InternalModel2Blockly.g:1986:1: rule__ClassDef__Group__4 : rule__ClassDef__Group__4__Impl rule__ClassDef__Group__5 ;
    public final void rule__ClassDef__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:1990:1: ( rule__ClassDef__Group__4__Impl rule__ClassDef__Group__5 )
            // InternalModel2Blockly.g:1991:2: rule__ClassDef__Group__4__Impl rule__ClassDef__Group__5
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__4"


    // $ANTLR start "rule__ClassDef__Group__4__Impl"
    // InternalModel2Blockly.g:1998:1: rule__ClassDef__Group__4__Impl : ( ( rule__ClassDef__Group_4__0 )? ) ;
    public final void rule__ClassDef__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2002:1: ( ( ( rule__ClassDef__Group_4__0 )? ) )
            // InternalModel2Blockly.g:2003:1: ( ( rule__ClassDef__Group_4__0 )? )
            {
            // InternalModel2Blockly.g:2003:1: ( ( rule__ClassDef__Group_4__0 )? )
            // InternalModel2Blockly.g:2004:2: ( rule__ClassDef__Group_4__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_4()); 
            // InternalModel2Blockly.g:2005:2: ( rule__ClassDef__Group_4__0 )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==49) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // InternalModel2Blockly.g:2005:3: rule__ClassDef__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__4__Impl"


    // $ANTLR start "rule__ClassDef__Group__5"
    // InternalModel2Blockly.g:2013:1: rule__ClassDef__Group__5 : rule__ClassDef__Group__5__Impl rule__ClassDef__Group__6 ;
    public final void rule__ClassDef__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2017:1: ( rule__ClassDef__Group__5__Impl rule__ClassDef__Group__6 )
            // InternalModel2Blockly.g:2018:2: rule__ClassDef__Group__5__Impl rule__ClassDef__Group__6
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__5"


    // $ANTLR start "rule__ClassDef__Group__5__Impl"
    // InternalModel2Blockly.g:2025:1: rule__ClassDef__Group__5__Impl : ( ( rule__ClassDef__Group_5__0 )? ) ;
    public final void rule__ClassDef__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2029:1: ( ( ( rule__ClassDef__Group_5__0 )? ) )
            // InternalModel2Blockly.g:2030:1: ( ( rule__ClassDef__Group_5__0 )? )
            {
            // InternalModel2Blockly.g:2030:1: ( ( rule__ClassDef__Group_5__0 )? )
            // InternalModel2Blockly.g:2031:2: ( rule__ClassDef__Group_5__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_5()); 
            // InternalModel2Blockly.g:2032:2: ( rule__ClassDef__Group_5__0 )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==44) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // InternalModel2Blockly.g:2032:3: rule__ClassDef__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__5__Impl"


    // $ANTLR start "rule__ClassDef__Group__6"
    // InternalModel2Blockly.g:2040:1: rule__ClassDef__Group__6 : rule__ClassDef__Group__6__Impl rule__ClassDef__Group__7 ;
    public final void rule__ClassDef__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2044:1: ( rule__ClassDef__Group__6__Impl rule__ClassDef__Group__7 )
            // InternalModel2Blockly.g:2045:2: rule__ClassDef__Group__6__Impl rule__ClassDef__Group__7
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__6"


    // $ANTLR start "rule__ClassDef__Group__6__Impl"
    // InternalModel2Blockly.g:2052:1: rule__ClassDef__Group__6__Impl : ( ( rule__ClassDef__Group_6__0 )? ) ;
    public final void rule__ClassDef__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2056:1: ( ( ( rule__ClassDef__Group_6__0 )? ) )
            // InternalModel2Blockly.g:2057:1: ( ( rule__ClassDef__Group_6__0 )? )
            {
            // InternalModel2Blockly.g:2057:1: ( ( rule__ClassDef__Group_6__0 )? )
            // InternalModel2Blockly.g:2058:2: ( rule__ClassDef__Group_6__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_6()); 
            // InternalModel2Blockly.g:2059:2: ( rule__ClassDef__Group_6__0 )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==32) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalModel2Blockly.g:2059:3: rule__ClassDef__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__6__Impl"


    // $ANTLR start "rule__ClassDef__Group__7"
    // InternalModel2Blockly.g:2067:1: rule__ClassDef__Group__7 : rule__ClassDef__Group__7__Impl rule__ClassDef__Group__8 ;
    public final void rule__ClassDef__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2071:1: ( rule__ClassDef__Group__7__Impl rule__ClassDef__Group__8 )
            // InternalModel2Blockly.g:2072:2: rule__ClassDef__Group__7__Impl rule__ClassDef__Group__8
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__7"


    // $ANTLR start "rule__ClassDef__Group__7__Impl"
    // InternalModel2Blockly.g:2079:1: rule__ClassDef__Group__7__Impl : ( ( rule__ClassDef__Group_7__0 )? ) ;
    public final void rule__ClassDef__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2083:1: ( ( ( rule__ClassDef__Group_7__0 )? ) )
            // InternalModel2Blockly.g:2084:1: ( ( rule__ClassDef__Group_7__0 )? )
            {
            // InternalModel2Blockly.g:2084:1: ( ( rule__ClassDef__Group_7__0 )? )
            // InternalModel2Blockly.g:2085:2: ( rule__ClassDef__Group_7__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_7()); 
            // InternalModel2Blockly.g:2086:2: ( rule__ClassDef__Group_7__0 )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==33) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalModel2Blockly.g:2086:3: rule__ClassDef__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__7__Impl"


    // $ANTLR start "rule__ClassDef__Group__8"
    // InternalModel2Blockly.g:2094:1: rule__ClassDef__Group__8 : rule__ClassDef__Group__8__Impl rule__ClassDef__Group__9 ;
    public final void rule__ClassDef__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2098:1: ( rule__ClassDef__Group__8__Impl rule__ClassDef__Group__9 )
            // InternalModel2Blockly.g:2099:2: rule__ClassDef__Group__8__Impl rule__ClassDef__Group__9
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__8"


    // $ANTLR start "rule__ClassDef__Group__8__Impl"
    // InternalModel2Blockly.g:2106:1: rule__ClassDef__Group__8__Impl : ( ( rule__ClassDef__Group_8__0 )? ) ;
    public final void rule__ClassDef__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2110:1: ( ( ( rule__ClassDef__Group_8__0 )? ) )
            // InternalModel2Blockly.g:2111:1: ( ( rule__ClassDef__Group_8__0 )? )
            {
            // InternalModel2Blockly.g:2111:1: ( ( rule__ClassDef__Group_8__0 )? )
            // InternalModel2Blockly.g:2112:2: ( rule__ClassDef__Group_8__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_8()); 
            // InternalModel2Blockly.g:2113:2: ( rule__ClassDef__Group_8__0 )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==50) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // InternalModel2Blockly.g:2113:3: rule__ClassDef__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__8__Impl"


    // $ANTLR start "rule__ClassDef__Group__9"
    // InternalModel2Blockly.g:2121:1: rule__ClassDef__Group__9 : rule__ClassDef__Group__9__Impl rule__ClassDef__Group__10 ;
    public final void rule__ClassDef__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2125:1: ( rule__ClassDef__Group__9__Impl rule__ClassDef__Group__10 )
            // InternalModel2Blockly.g:2126:2: rule__ClassDef__Group__9__Impl rule__ClassDef__Group__10
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__9"


    // $ANTLR start "rule__ClassDef__Group__9__Impl"
    // InternalModel2Blockly.g:2133:1: rule__ClassDef__Group__9__Impl : ( ( rule__ClassDef__Group_9__0 )? ) ;
    public final void rule__ClassDef__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2137:1: ( ( ( rule__ClassDef__Group_9__0 )? ) )
            // InternalModel2Blockly.g:2138:1: ( ( rule__ClassDef__Group_9__0 )? )
            {
            // InternalModel2Blockly.g:2138:1: ( ( rule__ClassDef__Group_9__0 )? )
            // InternalModel2Blockly.g:2139:2: ( rule__ClassDef__Group_9__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_9()); 
            // InternalModel2Blockly.g:2140:2: ( rule__ClassDef__Group_9__0 )?
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==51) ) {
                alt31=1;
            }
            switch (alt31) {
                case 1 :
                    // InternalModel2Blockly.g:2140:3: rule__ClassDef__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__9__Impl"


    // $ANTLR start "rule__ClassDef__Group__10"
    // InternalModel2Blockly.g:2148:1: rule__ClassDef__Group__10 : rule__ClassDef__Group__10__Impl rule__ClassDef__Group__11 ;
    public final void rule__ClassDef__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2152:1: ( rule__ClassDef__Group__10__Impl rule__ClassDef__Group__11 )
            // InternalModel2Blockly.g:2153:2: rule__ClassDef__Group__10__Impl rule__ClassDef__Group__11
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__10"


    // $ANTLR start "rule__ClassDef__Group__10__Impl"
    // InternalModel2Blockly.g:2160:1: rule__ClassDef__Group__10__Impl : ( ( rule__ClassDef__Group_10__0 )? ) ;
    public final void rule__ClassDef__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2164:1: ( ( ( rule__ClassDef__Group_10__0 )? ) )
            // InternalModel2Blockly.g:2165:1: ( ( rule__ClassDef__Group_10__0 )? )
            {
            // InternalModel2Blockly.g:2165:1: ( ( rule__ClassDef__Group_10__0 )? )
            // InternalModel2Blockly.g:2166:2: ( rule__ClassDef__Group_10__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_10()); 
            // InternalModel2Blockly.g:2167:2: ( rule__ClassDef__Group_10__0 )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==52) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalModel2Blockly.g:2167:3: rule__ClassDef__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__10__Impl"


    // $ANTLR start "rule__ClassDef__Group__11"
    // InternalModel2Blockly.g:2175:1: rule__ClassDef__Group__11 : rule__ClassDef__Group__11__Impl rule__ClassDef__Group__12 ;
    public final void rule__ClassDef__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2179:1: ( rule__ClassDef__Group__11__Impl rule__ClassDef__Group__12 )
            // InternalModel2Blockly.g:2180:2: rule__ClassDef__Group__11__Impl rule__ClassDef__Group__12
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__11"


    // $ANTLR start "rule__ClassDef__Group__11__Impl"
    // InternalModel2Blockly.g:2187:1: rule__ClassDef__Group__11__Impl : ( ( rule__ClassDef__Group_11__0 )? ) ;
    public final void rule__ClassDef__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2191:1: ( ( ( rule__ClassDef__Group_11__0 )? ) )
            // InternalModel2Blockly.g:2192:1: ( ( rule__ClassDef__Group_11__0 )? )
            {
            // InternalModel2Blockly.g:2192:1: ( ( rule__ClassDef__Group_11__0 )? )
            // InternalModel2Blockly.g:2193:2: ( rule__ClassDef__Group_11__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_11()); 
            // InternalModel2Blockly.g:2194:2: ( rule__ClassDef__Group_11__0 )?
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==53) ) {
                alt33=1;
            }
            switch (alt33) {
                case 1 :
                    // InternalModel2Blockly.g:2194:3: rule__ClassDef__Group_11__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_11__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__11__Impl"


    // $ANTLR start "rule__ClassDef__Group__12"
    // InternalModel2Blockly.g:2202:1: rule__ClassDef__Group__12 : rule__ClassDef__Group__12__Impl rule__ClassDef__Group__13 ;
    public final void rule__ClassDef__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2206:1: ( rule__ClassDef__Group__12__Impl rule__ClassDef__Group__13 )
            // InternalModel2Blockly.g:2207:2: rule__ClassDef__Group__12__Impl rule__ClassDef__Group__13
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__12"


    // $ANTLR start "rule__ClassDef__Group__12__Impl"
    // InternalModel2Blockly.g:2214:1: rule__ClassDef__Group__12__Impl : ( ( rule__ClassDef__InlineAssignment_12 )? ) ;
    public final void rule__ClassDef__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2218:1: ( ( ( rule__ClassDef__InlineAssignment_12 )? ) )
            // InternalModel2Blockly.g:2219:1: ( ( rule__ClassDef__InlineAssignment_12 )? )
            {
            // InternalModel2Blockly.g:2219:1: ( ( rule__ClassDef__InlineAssignment_12 )? )
            // InternalModel2Blockly.g:2220:2: ( rule__ClassDef__InlineAssignment_12 )?
            {
             before(grammarAccess.getClassDefAccess().getInlineAssignment_12()); 
            // InternalModel2Blockly.g:2221:2: ( rule__ClassDef__InlineAssignment_12 )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==91) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalModel2Blockly.g:2221:3: rule__ClassDef__InlineAssignment_12
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__InlineAssignment_12();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getInlineAssignment_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__12__Impl"


    // $ANTLR start "rule__ClassDef__Group__13"
    // InternalModel2Blockly.g:2229:1: rule__ClassDef__Group__13 : rule__ClassDef__Group__13__Impl rule__ClassDef__Group__14 ;
    public final void rule__ClassDef__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2233:1: ( rule__ClassDef__Group__13__Impl rule__ClassDef__Group__14 )
            // InternalModel2Blockly.g:2234:2: rule__ClassDef__Group__13__Impl rule__ClassDef__Group__14
            {
            pushFollow(FOLLOW_15);
            rule__ClassDef__Group__13__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__14();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__13"


    // $ANTLR start "rule__ClassDef__Group__13__Impl"
    // InternalModel2Blockly.g:2241:1: rule__ClassDef__Group__13__Impl : ( ( rule__ClassDef__Group_13__0 )? ) ;
    public final void rule__ClassDef__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2245:1: ( ( ( rule__ClassDef__Group_13__0 )? ) )
            // InternalModel2Blockly.g:2246:1: ( ( rule__ClassDef__Group_13__0 )? )
            {
            // InternalModel2Blockly.g:2246:1: ( ( rule__ClassDef__Group_13__0 )? )
            // InternalModel2Blockly.g:2247:2: ( rule__ClassDef__Group_13__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_13()); 
            // InternalModel2Blockly.g:2248:2: ( rule__ClassDef__Group_13__0 )?
            int alt35=2;
            int LA35_0 = input.LA(1);

            if ( (LA35_0==54) ) {
                alt35=1;
            }
            switch (alt35) {
                case 1 :
                    // InternalModel2Blockly.g:2248:3: rule__ClassDef__Group_13__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_13__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__13__Impl"


    // $ANTLR start "rule__ClassDef__Group__14"
    // InternalModel2Blockly.g:2256:1: rule__ClassDef__Group__14 : rule__ClassDef__Group__14__Impl rule__ClassDef__Group__15 ;
    public final void rule__ClassDef__Group__14() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2260:1: ( rule__ClassDef__Group__14__Impl rule__ClassDef__Group__15 )
            // InternalModel2Blockly.g:2261:2: rule__ClassDef__Group__14__Impl rule__ClassDef__Group__15
            {
            pushFollow(FOLLOW_16);
            rule__ClassDef__Group__14__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__15();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__14"


    // $ANTLR start "rule__ClassDef__Group__14__Impl"
    // InternalModel2Blockly.g:2268:1: rule__ClassDef__Group__14__Impl : ( '{' ) ;
    public final void rule__ClassDef__Group__14__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2272:1: ( ( '{' ) )
            // InternalModel2Blockly.g:2273:1: ( '{' )
            {
            // InternalModel2Blockly.g:2273:1: ( '{' )
            // InternalModel2Blockly.g:2274:2: '{'
            {
             before(grammarAccess.getClassDefAccess().getLeftCurlyBracketKeyword_14()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getLeftCurlyBracketKeyword_14()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__14__Impl"


    // $ANTLR start "rule__ClassDef__Group__15"
    // InternalModel2Blockly.g:2283:1: rule__ClassDef__Group__15 : rule__ClassDef__Group__15__Impl rule__ClassDef__Group__16 ;
    public final void rule__ClassDef__Group__15() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2287:1: ( rule__ClassDef__Group__15__Impl rule__ClassDef__Group__16 )
            // InternalModel2Blockly.g:2288:2: rule__ClassDef__Group__15__Impl rule__ClassDef__Group__16
            {
            pushFollow(FOLLOW_16);
            rule__ClassDef__Group__15__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__16();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__15"


    // $ANTLR start "rule__ClassDef__Group__15__Impl"
    // InternalModel2Blockly.g:2295:1: rule__ClassDef__Group__15__Impl : ( ( rule__ClassDef__FeaturesAssignment_15 )* ) ;
    public final void rule__ClassDef__Group__15__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2299:1: ( ( ( rule__ClassDef__FeaturesAssignment_15 )* ) )
            // InternalModel2Blockly.g:2300:1: ( ( rule__ClassDef__FeaturesAssignment_15 )* )
            {
            // InternalModel2Blockly.g:2300:1: ( ( rule__ClassDef__FeaturesAssignment_15 )* )
            // InternalModel2Blockly.g:2301:2: ( rule__ClassDef__FeaturesAssignment_15 )*
            {
             before(grammarAccess.getClassDefAccess().getFeaturesAssignment_15()); 
            // InternalModel2Blockly.g:2302:2: ( rule__ClassDef__FeaturesAssignment_15 )*
            loop36:
            do {
                int alt36=2;
                int LA36_0 = input.LA(1);

                if ( (LA36_0==55||LA36_0==63||LA36_0==67||LA36_0==69) ) {
                    alt36=1;
                }


                switch (alt36) {
            	case 1 :
            	    // InternalModel2Blockly.g:2302:3: rule__ClassDef__FeaturesAssignment_15
            	    {
            	    pushFollow(FOLLOW_17);
            	    rule__ClassDef__FeaturesAssignment_15();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop36;
                }
            } while (true);

             after(grammarAccess.getClassDefAccess().getFeaturesAssignment_15()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__15__Impl"


    // $ANTLR start "rule__ClassDef__Group__16"
    // InternalModel2Blockly.g:2310:1: rule__ClassDef__Group__16 : rule__ClassDef__Group__16__Impl ;
    public final void rule__ClassDef__Group__16() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2314:1: ( rule__ClassDef__Group__16__Impl )
            // InternalModel2Blockly.g:2315:2: rule__ClassDef__Group__16__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group__16__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__16"


    // $ANTLR start "rule__ClassDef__Group__16__Impl"
    // InternalModel2Blockly.g:2321:1: rule__ClassDef__Group__16__Impl : ( '}' ) ;
    public final void rule__ClassDef__Group__16__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2325:1: ( ( '}' ) )
            // InternalModel2Blockly.g:2326:1: ( '}' )
            {
            // InternalModel2Blockly.g:2326:1: ( '}' )
            // InternalModel2Blockly.g:2327:2: '}'
            {
             before(grammarAccess.getClassDefAccess().getRightCurlyBracketKeyword_16()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getRightCurlyBracketKeyword_16()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group__16__Impl"


    // $ANTLR start "rule__ClassDef__Group_1__0"
    // InternalModel2Blockly.g:2337:1: rule__ClassDef__Group_1__0 : rule__ClassDef__Group_1__0__Impl rule__ClassDef__Group_1__1 ;
    public final void rule__ClassDef__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2341:1: ( rule__ClassDef__Group_1__0__Impl rule__ClassDef__Group_1__1 )
            // InternalModel2Blockly.g:2342:2: rule__ClassDef__Group_1__0__Impl rule__ClassDef__Group_1__1
            {
            pushFollow(FOLLOW_18);
            rule__ClassDef__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1__0"


    // $ANTLR start "rule__ClassDef__Group_1__0__Impl"
    // InternalModel2Blockly.g:2349:1: rule__ClassDef__Group_1__0__Impl : ( ( rule__ClassDef__OutputAssignment_1_0 ) ) ;
    public final void rule__ClassDef__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2353:1: ( ( ( rule__ClassDef__OutputAssignment_1_0 ) ) )
            // InternalModel2Blockly.g:2354:1: ( ( rule__ClassDef__OutputAssignment_1_0 ) )
            {
            // InternalModel2Blockly.g:2354:1: ( ( rule__ClassDef__OutputAssignment_1_0 ) )
            // InternalModel2Blockly.g:2355:2: ( rule__ClassDef__OutputAssignment_1_0 )
            {
             before(grammarAccess.getClassDefAccess().getOutputAssignment_1_0()); 
            // InternalModel2Blockly.g:2356:2: ( rule__ClassDef__OutputAssignment_1_0 )
            // InternalModel2Blockly.g:2356:3: rule__ClassDef__OutputAssignment_1_0
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__OutputAssignment_1_0();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getOutputAssignment_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_1__1"
    // InternalModel2Blockly.g:2364:1: rule__ClassDef__Group_1__1 : rule__ClassDef__Group_1__1__Impl ;
    public final void rule__ClassDef__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2368:1: ( rule__ClassDef__Group_1__1__Impl )
            // InternalModel2Blockly.g:2369:2: rule__ClassDef__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1__1"


    // $ANTLR start "rule__ClassDef__Group_1__1__Impl"
    // InternalModel2Blockly.g:2375:1: rule__ClassDef__Group_1__1__Impl : ( ( rule__ClassDef__Group_1_1__0 )? ) ;
    public final void rule__ClassDef__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2379:1: ( ( ( rule__ClassDef__Group_1_1__0 )? ) )
            // InternalModel2Blockly.g:2380:1: ( ( rule__ClassDef__Group_1_1__0 )? )
            {
            // InternalModel2Blockly.g:2380:1: ( ( rule__ClassDef__Group_1_1__0 )? )
            // InternalModel2Blockly.g:2381:2: ( rule__ClassDef__Group_1_1__0 )?
            {
             before(grammarAccess.getClassDefAccess().getGroup_1_1()); 
            // InternalModel2Blockly.g:2382:2: ( rule__ClassDef__Group_1_1__0 )?
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==48) ) {
                alt37=1;
            }
            switch (alt37) {
                case 1 :
                    // InternalModel2Blockly.g:2382:3: rule__ClassDef__Group_1_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ClassDef__Group_1_1__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getClassDefAccess().getGroup_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_1_1__0"
    // InternalModel2Blockly.g:2391:1: rule__ClassDef__Group_1_1__0 : rule__ClassDef__Group_1_1__0__Impl rule__ClassDef__Group_1_1__1 ;
    public final void rule__ClassDef__Group_1_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2395:1: ( rule__ClassDef__Group_1_1__0__Impl rule__ClassDef__Group_1_1__1 )
            // InternalModel2Blockly.g:2396:2: rule__ClassDef__Group_1_1__0__Impl rule__ClassDef__Group_1_1__1
            {
            pushFollow(FOLLOW_4);
            rule__ClassDef__Group_1_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_1_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1_1__0"


    // $ANTLR start "rule__ClassDef__Group_1_1__0__Impl"
    // InternalModel2Blockly.g:2403:1: rule__ClassDef__Group_1_1__0__Impl : ( 'as' ) ;
    public final void rule__ClassDef__Group_1_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2407:1: ( ( 'as' ) )
            // InternalModel2Blockly.g:2408:1: ( 'as' )
            {
            // InternalModel2Blockly.g:2408:1: ( 'as' )
            // InternalModel2Blockly.g:2409:2: 'as'
            {
             before(grammarAccess.getClassDefAccess().getAsKeyword_1_1_0()); 
            match(input,48,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getAsKeyword_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1_1__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_1_1__1"
    // InternalModel2Blockly.g:2418:1: rule__ClassDef__Group_1_1__1 : rule__ClassDef__Group_1_1__1__Impl ;
    public final void rule__ClassDef__Group_1_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2422:1: ( rule__ClassDef__Group_1_1__1__Impl )
            // InternalModel2Blockly.g:2423:2: rule__ClassDef__Group_1_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_1_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1_1__1"


    // $ANTLR start "rule__ClassDef__Group_1_1__1__Impl"
    // InternalModel2Blockly.g:2429:1: rule__ClassDef__Group_1_1__1__Impl : ( ( rule__ClassDef__OutputTypeAssignment_1_1_1 ) ) ;
    public final void rule__ClassDef__Group_1_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2433:1: ( ( ( rule__ClassDef__OutputTypeAssignment_1_1_1 ) ) )
            // InternalModel2Blockly.g:2434:1: ( ( rule__ClassDef__OutputTypeAssignment_1_1_1 ) )
            {
            // InternalModel2Blockly.g:2434:1: ( ( rule__ClassDef__OutputTypeAssignment_1_1_1 ) )
            // InternalModel2Blockly.g:2435:2: ( rule__ClassDef__OutputTypeAssignment_1_1_1 )
            {
             before(grammarAccess.getClassDefAccess().getOutputTypeAssignment_1_1_1()); 
            // InternalModel2Blockly.g:2436:2: ( rule__ClassDef__OutputTypeAssignment_1_1_1 )
            // InternalModel2Blockly.g:2436:3: rule__ClassDef__OutputTypeAssignment_1_1_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__OutputTypeAssignment_1_1_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getOutputTypeAssignment_1_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_1_1__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_4__0"
    // InternalModel2Blockly.g:2445:1: rule__ClassDef__Group_4__0 : rule__ClassDef__Group_4__0__Impl rule__ClassDef__Group_4__1 ;
    public final void rule__ClassDef__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2449:1: ( rule__ClassDef__Group_4__0__Impl rule__ClassDef__Group_4__1 )
            // InternalModel2Blockly.g:2450:2: rule__ClassDef__Group_4__0__Impl rule__ClassDef__Group_4__1
            {
            pushFollow(FOLLOW_4);
            rule__ClassDef__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_4__0"


    // $ANTLR start "rule__ClassDef__Group_4__0__Impl"
    // InternalModel2Blockly.g:2457:1: rule__ClassDef__Group_4__0__Impl : ( 'extends' ) ;
    public final void rule__ClassDef__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2461:1: ( ( 'extends' ) )
            // InternalModel2Blockly.g:2462:1: ( 'extends' )
            {
            // InternalModel2Blockly.g:2462:1: ( 'extends' )
            // InternalModel2Blockly.g:2463:2: 'extends'
            {
             before(grammarAccess.getClassDefAccess().getExtendsKeyword_4_0()); 
            match(input,49,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getExtendsKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_4__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_4__1"
    // InternalModel2Blockly.g:2472:1: rule__ClassDef__Group_4__1 : rule__ClassDef__Group_4__1__Impl ;
    public final void rule__ClassDef__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2476:1: ( rule__ClassDef__Group_4__1__Impl )
            // InternalModel2Blockly.g:2477:2: rule__ClassDef__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_4__1"


    // $ANTLR start "rule__ClassDef__Group_4__1__Impl"
    // InternalModel2Blockly.g:2483:1: rule__ClassDef__Group_4__1__Impl : ( ( rule__ClassDef__SuperClassAssignment_4_1 ) ) ;
    public final void rule__ClassDef__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2487:1: ( ( ( rule__ClassDef__SuperClassAssignment_4_1 ) ) )
            // InternalModel2Blockly.g:2488:1: ( ( rule__ClassDef__SuperClassAssignment_4_1 ) )
            {
            // InternalModel2Blockly.g:2488:1: ( ( rule__ClassDef__SuperClassAssignment_4_1 ) )
            // InternalModel2Blockly.g:2489:2: ( rule__ClassDef__SuperClassAssignment_4_1 )
            {
             before(grammarAccess.getClassDefAccess().getSuperClassAssignment_4_1()); 
            // InternalModel2Blockly.g:2490:2: ( rule__ClassDef__SuperClassAssignment_4_1 )
            // InternalModel2Blockly.g:2490:3: rule__ClassDef__SuperClassAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__SuperClassAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getSuperClassAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_4__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_5__0"
    // InternalModel2Blockly.g:2499:1: rule__ClassDef__Group_5__0 : rule__ClassDef__Group_5__0__Impl rule__ClassDef__Group_5__1 ;
    public final void rule__ClassDef__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2503:1: ( rule__ClassDef__Group_5__0__Impl rule__ClassDef__Group_5__1 )
            // InternalModel2Blockly.g:2504:2: rule__ClassDef__Group_5__0__Impl rule__ClassDef__Group_5__1
            {
            pushFollow(FOLLOW_4);
            rule__ClassDef__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_5__0"


    // $ANTLR start "rule__ClassDef__Group_5__0__Impl"
    // InternalModel2Blockly.g:2511:1: rule__ClassDef__Group_5__0__Impl : ( 'category' ) ;
    public final void rule__ClassDef__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2515:1: ( ( 'category' ) )
            // InternalModel2Blockly.g:2516:1: ( 'category' )
            {
            // InternalModel2Blockly.g:2516:1: ( 'category' )
            // InternalModel2Blockly.g:2517:2: 'category'
            {
             before(grammarAccess.getClassDefAccess().getCategoryKeyword_5_0()); 
            match(input,44,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getCategoryKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_5__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_5__1"
    // InternalModel2Blockly.g:2526:1: rule__ClassDef__Group_5__1 : rule__ClassDef__Group_5__1__Impl ;
    public final void rule__ClassDef__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2530:1: ( rule__ClassDef__Group_5__1__Impl )
            // InternalModel2Blockly.g:2531:2: rule__ClassDef__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_5__1"


    // $ANTLR start "rule__ClassDef__Group_5__1__Impl"
    // InternalModel2Blockly.g:2537:1: rule__ClassDef__Group_5__1__Impl : ( ( rule__ClassDef__CategoryAssignment_5_1 ) ) ;
    public final void rule__ClassDef__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2541:1: ( ( ( rule__ClassDef__CategoryAssignment_5_1 ) ) )
            // InternalModel2Blockly.g:2542:1: ( ( rule__ClassDef__CategoryAssignment_5_1 ) )
            {
            // InternalModel2Blockly.g:2542:1: ( ( rule__ClassDef__CategoryAssignment_5_1 ) )
            // InternalModel2Blockly.g:2543:2: ( rule__ClassDef__CategoryAssignment_5_1 )
            {
             before(grammarAccess.getClassDefAccess().getCategoryAssignment_5_1()); 
            // InternalModel2Blockly.g:2544:2: ( rule__ClassDef__CategoryAssignment_5_1 )
            // InternalModel2Blockly.g:2544:3: rule__ClassDef__CategoryAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__CategoryAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getCategoryAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_5__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_6__0"
    // InternalModel2Blockly.g:2553:1: rule__ClassDef__Group_6__0 : rule__ClassDef__Group_6__0__Impl rule__ClassDef__Group_6__1 ;
    public final void rule__ClassDef__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2557:1: ( rule__ClassDef__Group_6__0__Impl rule__ClassDef__Group_6__1 )
            // InternalModel2Blockly.g:2558:2: rule__ClassDef__Group_6__0__Impl rule__ClassDef__Group_6__1
            {
            pushFollow(FOLLOW_12);
            rule__ClassDef__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_6__0"


    // $ANTLR start "rule__ClassDef__Group_6__0__Impl"
    // InternalModel2Blockly.g:2565:1: rule__ClassDef__Group_6__0__Impl : ( 'colour' ) ;
    public final void rule__ClassDef__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2569:1: ( ( 'colour' ) )
            // InternalModel2Blockly.g:2570:1: ( 'colour' )
            {
            // InternalModel2Blockly.g:2570:1: ( 'colour' )
            // InternalModel2Blockly.g:2571:2: 'colour'
            {
             before(grammarAccess.getClassDefAccess().getColourKeyword_6_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getColourKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_6__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_6__1"
    // InternalModel2Blockly.g:2580:1: rule__ClassDef__Group_6__1 : rule__ClassDef__Group_6__1__Impl ;
    public final void rule__ClassDef__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2584:1: ( rule__ClassDef__Group_6__1__Impl )
            // InternalModel2Blockly.g:2585:2: rule__ClassDef__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_6__1"


    // $ANTLR start "rule__ClassDef__Group_6__1__Impl"
    // InternalModel2Blockly.g:2591:1: rule__ClassDef__Group_6__1__Impl : ( ( rule__ClassDef__ColourAssignment_6_1 ) ) ;
    public final void rule__ClassDef__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2595:1: ( ( ( rule__ClassDef__ColourAssignment_6_1 ) ) )
            // InternalModel2Blockly.g:2596:1: ( ( rule__ClassDef__ColourAssignment_6_1 ) )
            {
            // InternalModel2Blockly.g:2596:1: ( ( rule__ClassDef__ColourAssignment_6_1 ) )
            // InternalModel2Blockly.g:2597:2: ( rule__ClassDef__ColourAssignment_6_1 )
            {
             before(grammarAccess.getClassDefAccess().getColourAssignment_6_1()); 
            // InternalModel2Blockly.g:2598:2: ( rule__ClassDef__ColourAssignment_6_1 )
            // InternalModel2Blockly.g:2598:3: rule__ClassDef__ColourAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__ColourAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getColourAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_6__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_7__0"
    // InternalModel2Blockly.g:2607:1: rule__ClassDef__Group_7__0 : rule__ClassDef__Group_7__0__Impl rule__ClassDef__Group_7__1 ;
    public final void rule__ClassDef__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2611:1: ( rule__ClassDef__Group_7__0__Impl rule__ClassDef__Group_7__1 )
            // InternalModel2Blockly.g:2612:2: rule__ClassDef__Group_7__0__Impl rule__ClassDef__Group_7__1
            {
            pushFollow(FOLLOW_10);
            rule__ClassDef__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_7__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_7__0"


    // $ANTLR start "rule__ClassDef__Group_7__0__Impl"
    // InternalModel2Blockly.g:2619:1: rule__ClassDef__Group_7__0__Impl : ( 'label' ) ;
    public final void rule__ClassDef__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2623:1: ( ( 'label' ) )
            // InternalModel2Blockly.g:2624:1: ( 'label' )
            {
            // InternalModel2Blockly.g:2624:1: ( 'label' )
            // InternalModel2Blockly.g:2625:2: 'label'
            {
             before(grammarAccess.getClassDefAccess().getLabelKeyword_7_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getLabelKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_7__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_7__1"
    // InternalModel2Blockly.g:2634:1: rule__ClassDef__Group_7__1 : rule__ClassDef__Group_7__1__Impl ;
    public final void rule__ClassDef__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2638:1: ( rule__ClassDef__Group_7__1__Impl )
            // InternalModel2Blockly.g:2639:2: rule__ClassDef__Group_7__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_7__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_7__1"


    // $ANTLR start "rule__ClassDef__Group_7__1__Impl"
    // InternalModel2Blockly.g:2645:1: rule__ClassDef__Group_7__1__Impl : ( ( rule__ClassDef__LabelAssignment_7_1 ) ) ;
    public final void rule__ClassDef__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2649:1: ( ( ( rule__ClassDef__LabelAssignment_7_1 ) ) )
            // InternalModel2Blockly.g:2650:1: ( ( rule__ClassDef__LabelAssignment_7_1 ) )
            {
            // InternalModel2Blockly.g:2650:1: ( ( rule__ClassDef__LabelAssignment_7_1 ) )
            // InternalModel2Blockly.g:2651:2: ( rule__ClassDef__LabelAssignment_7_1 )
            {
             before(grammarAccess.getClassDefAccess().getLabelAssignment_7_1()); 
            // InternalModel2Blockly.g:2652:2: ( rule__ClassDef__LabelAssignment_7_1 )
            // InternalModel2Blockly.g:2652:3: rule__ClassDef__LabelAssignment_7_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__LabelAssignment_7_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getLabelAssignment_7_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_7__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_8__0"
    // InternalModel2Blockly.g:2661:1: rule__ClassDef__Group_8__0 : rule__ClassDef__Group_8__0__Impl rule__ClassDef__Group_8__1 ;
    public final void rule__ClassDef__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2665:1: ( rule__ClassDef__Group_8__0__Impl rule__ClassDef__Group_8__1 )
            // InternalModel2Blockly.g:2666:2: rule__ClassDef__Group_8__0__Impl rule__ClassDef__Group_8__1
            {
            pushFollow(FOLLOW_10);
            rule__ClassDef__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_8__0"


    // $ANTLR start "rule__ClassDef__Group_8__0__Impl"
    // InternalModel2Blockly.g:2673:1: rule__ClassDef__Group_8__0__Impl : ( 'message0' ) ;
    public final void rule__ClassDef__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2677:1: ( ( 'message0' ) )
            // InternalModel2Blockly.g:2678:1: ( 'message0' )
            {
            // InternalModel2Blockly.g:2678:1: ( 'message0' )
            // InternalModel2Blockly.g:2679:2: 'message0'
            {
             before(grammarAccess.getClassDefAccess().getMessage0Keyword_8_0()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getMessage0Keyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_8__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_8__1"
    // InternalModel2Blockly.g:2688:1: rule__ClassDef__Group_8__1 : rule__ClassDef__Group_8__1__Impl ;
    public final void rule__ClassDef__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2692:1: ( rule__ClassDef__Group_8__1__Impl )
            // InternalModel2Blockly.g:2693:2: rule__ClassDef__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_8__1"


    // $ANTLR start "rule__ClassDef__Group_8__1__Impl"
    // InternalModel2Blockly.g:2699:1: rule__ClassDef__Group_8__1__Impl : ( ( rule__ClassDef__Message0Assignment_8_1 ) ) ;
    public final void rule__ClassDef__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2703:1: ( ( ( rule__ClassDef__Message0Assignment_8_1 ) ) )
            // InternalModel2Blockly.g:2704:1: ( ( rule__ClassDef__Message0Assignment_8_1 ) )
            {
            // InternalModel2Blockly.g:2704:1: ( ( rule__ClassDef__Message0Assignment_8_1 ) )
            // InternalModel2Blockly.g:2705:2: ( rule__ClassDef__Message0Assignment_8_1 )
            {
             before(grammarAccess.getClassDefAccess().getMessage0Assignment_8_1()); 
            // InternalModel2Blockly.g:2706:2: ( rule__ClassDef__Message0Assignment_8_1 )
            // InternalModel2Blockly.g:2706:3: rule__ClassDef__Message0Assignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Message0Assignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getMessage0Assignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_8__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_9__0"
    // InternalModel2Blockly.g:2715:1: rule__ClassDef__Group_9__0 : rule__ClassDef__Group_9__0__Impl rule__ClassDef__Group_9__1 ;
    public final void rule__ClassDef__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2719:1: ( rule__ClassDef__Group_9__0__Impl rule__ClassDef__Group_9__1 )
            // InternalModel2Blockly.g:2720:2: rule__ClassDef__Group_9__0__Impl rule__ClassDef__Group_9__1
            {
            pushFollow(FOLLOW_10);
            rule__ClassDef__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_9__0"


    // $ANTLR start "rule__ClassDef__Group_9__0__Impl"
    // InternalModel2Blockly.g:2727:1: rule__ClassDef__Group_9__0__Impl : ( 'tooltip' ) ;
    public final void rule__ClassDef__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2731:1: ( ( 'tooltip' ) )
            // InternalModel2Blockly.g:2732:1: ( 'tooltip' )
            {
            // InternalModel2Blockly.g:2732:1: ( 'tooltip' )
            // InternalModel2Blockly.g:2733:2: 'tooltip'
            {
             before(grammarAccess.getClassDefAccess().getTooltipKeyword_9_0()); 
            match(input,51,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getTooltipKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_9__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_9__1"
    // InternalModel2Blockly.g:2742:1: rule__ClassDef__Group_9__1 : rule__ClassDef__Group_9__1__Impl ;
    public final void rule__ClassDef__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2746:1: ( rule__ClassDef__Group_9__1__Impl )
            // InternalModel2Blockly.g:2747:2: rule__ClassDef__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_9__1"


    // $ANTLR start "rule__ClassDef__Group_9__1__Impl"
    // InternalModel2Blockly.g:2753:1: rule__ClassDef__Group_9__1__Impl : ( ( rule__ClassDef__TooltipAssignment_9_1 ) ) ;
    public final void rule__ClassDef__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2757:1: ( ( ( rule__ClassDef__TooltipAssignment_9_1 ) ) )
            // InternalModel2Blockly.g:2758:1: ( ( rule__ClassDef__TooltipAssignment_9_1 ) )
            {
            // InternalModel2Blockly.g:2758:1: ( ( rule__ClassDef__TooltipAssignment_9_1 ) )
            // InternalModel2Blockly.g:2759:2: ( rule__ClassDef__TooltipAssignment_9_1 )
            {
             before(grammarAccess.getClassDefAccess().getTooltipAssignment_9_1()); 
            // InternalModel2Blockly.g:2760:2: ( rule__ClassDef__TooltipAssignment_9_1 )
            // InternalModel2Blockly.g:2760:3: rule__ClassDef__TooltipAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__TooltipAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getTooltipAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_9__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_10__0"
    // InternalModel2Blockly.g:2769:1: rule__ClassDef__Group_10__0 : rule__ClassDef__Group_10__0__Impl rule__ClassDef__Group_10__1 ;
    public final void rule__ClassDef__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2773:1: ( rule__ClassDef__Group_10__0__Impl rule__ClassDef__Group_10__1 )
            // InternalModel2Blockly.g:2774:2: rule__ClassDef__Group_10__0__Impl rule__ClassDef__Group_10__1
            {
            pushFollow(FOLLOW_10);
            rule__ClassDef__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_10__0"


    // $ANTLR start "rule__ClassDef__Group_10__0__Impl"
    // InternalModel2Blockly.g:2781:1: rule__ClassDef__Group_10__0__Impl : ( 'helpUrl' ) ;
    public final void rule__ClassDef__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2785:1: ( ( 'helpUrl' ) )
            // InternalModel2Blockly.g:2786:1: ( 'helpUrl' )
            {
            // InternalModel2Blockly.g:2786:1: ( 'helpUrl' )
            // InternalModel2Blockly.g:2787:2: 'helpUrl'
            {
             before(grammarAccess.getClassDefAccess().getHelpUrlKeyword_10_0()); 
            match(input,52,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getHelpUrlKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_10__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_10__1"
    // InternalModel2Blockly.g:2796:1: rule__ClassDef__Group_10__1 : rule__ClassDef__Group_10__1__Impl ;
    public final void rule__ClassDef__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2800:1: ( rule__ClassDef__Group_10__1__Impl )
            // InternalModel2Blockly.g:2801:2: rule__ClassDef__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_10__1"


    // $ANTLR start "rule__ClassDef__Group_10__1__Impl"
    // InternalModel2Blockly.g:2807:1: rule__ClassDef__Group_10__1__Impl : ( ( rule__ClassDef__HelpUrlAssignment_10_1 ) ) ;
    public final void rule__ClassDef__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2811:1: ( ( ( rule__ClassDef__HelpUrlAssignment_10_1 ) ) )
            // InternalModel2Blockly.g:2812:1: ( ( rule__ClassDef__HelpUrlAssignment_10_1 ) )
            {
            // InternalModel2Blockly.g:2812:1: ( ( rule__ClassDef__HelpUrlAssignment_10_1 ) )
            // InternalModel2Blockly.g:2813:2: ( rule__ClassDef__HelpUrlAssignment_10_1 )
            {
             before(grammarAccess.getClassDefAccess().getHelpUrlAssignment_10_1()); 
            // InternalModel2Blockly.g:2814:2: ( rule__ClassDef__HelpUrlAssignment_10_1 )
            // InternalModel2Blockly.g:2814:3: rule__ClassDef__HelpUrlAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__HelpUrlAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getHelpUrlAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_10__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_11__0"
    // InternalModel2Blockly.g:2823:1: rule__ClassDef__Group_11__0 : rule__ClassDef__Group_11__0__Impl rule__ClassDef__Group_11__1 ;
    public final void rule__ClassDef__Group_11__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2827:1: ( rule__ClassDef__Group_11__0__Impl rule__ClassDef__Group_11__1 )
            // InternalModel2Blockly.g:2828:2: rule__ClassDef__Group_11__0__Impl rule__ClassDef__Group_11__1
            {
            pushFollow(FOLLOW_19);
            rule__ClassDef__Group_11__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_11__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_11__0"


    // $ANTLR start "rule__ClassDef__Group_11__0__Impl"
    // InternalModel2Blockly.g:2835:1: rule__ClassDef__Group_11__0__Impl : ( 'inputsInline' ) ;
    public final void rule__ClassDef__Group_11__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2839:1: ( ( 'inputsInline' ) )
            // InternalModel2Blockly.g:2840:1: ( 'inputsInline' )
            {
            // InternalModel2Blockly.g:2840:1: ( 'inputsInline' )
            // InternalModel2Blockly.g:2841:2: 'inputsInline'
            {
             before(grammarAccess.getClassDefAccess().getInputsInlineKeyword_11_0()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getInputsInlineKeyword_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_11__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_11__1"
    // InternalModel2Blockly.g:2850:1: rule__ClassDef__Group_11__1 : rule__ClassDef__Group_11__1__Impl ;
    public final void rule__ClassDef__Group_11__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2854:1: ( rule__ClassDef__Group_11__1__Impl )
            // InternalModel2Blockly.g:2855:2: rule__ClassDef__Group_11__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_11__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_11__1"


    // $ANTLR start "rule__ClassDef__Group_11__1__Impl"
    // InternalModel2Blockly.g:2861:1: rule__ClassDef__Group_11__1__Impl : ( ( rule__ClassDef__InputsInlineAssignment_11_1 ) ) ;
    public final void rule__ClassDef__Group_11__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2865:1: ( ( ( rule__ClassDef__InputsInlineAssignment_11_1 ) ) )
            // InternalModel2Blockly.g:2866:1: ( ( rule__ClassDef__InputsInlineAssignment_11_1 ) )
            {
            // InternalModel2Blockly.g:2866:1: ( ( rule__ClassDef__InputsInlineAssignment_11_1 ) )
            // InternalModel2Blockly.g:2867:2: ( rule__ClassDef__InputsInlineAssignment_11_1 )
            {
             before(grammarAccess.getClassDefAccess().getInputsInlineAssignment_11_1()); 
            // InternalModel2Blockly.g:2868:2: ( rule__ClassDef__InputsInlineAssignment_11_1 )
            // InternalModel2Blockly.g:2868:3: rule__ClassDef__InputsInlineAssignment_11_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__InputsInlineAssignment_11_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getInputsInlineAssignment_11_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_11__1__Impl"


    // $ANTLR start "rule__ClassDef__Group_13__0"
    // InternalModel2Blockly.g:2877:1: rule__ClassDef__Group_13__0 : rule__ClassDef__Group_13__0__Impl rule__ClassDef__Group_13__1 ;
    public final void rule__ClassDef__Group_13__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2881:1: ( rule__ClassDef__Group_13__0__Impl rule__ClassDef__Group_13__1 )
            // InternalModel2Blockly.g:2882:2: rule__ClassDef__Group_13__0__Impl rule__ClassDef__Group_13__1
            {
            pushFollow(FOLLOW_10);
            rule__ClassDef__Group_13__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_13__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_13__0"


    // $ANTLR start "rule__ClassDef__Group_13__0__Impl"
    // InternalModel2Blockly.g:2889:1: rule__ClassDef__Group_13__0__Impl : ( 'code' ) ;
    public final void rule__ClassDef__Group_13__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2893:1: ( ( 'code' ) )
            // InternalModel2Blockly.g:2894:1: ( 'code' )
            {
            // InternalModel2Blockly.g:2894:1: ( 'code' )
            // InternalModel2Blockly.g:2895:2: 'code'
            {
             before(grammarAccess.getClassDefAccess().getCodeKeyword_13_0()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getCodeKeyword_13_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_13__0__Impl"


    // $ANTLR start "rule__ClassDef__Group_13__1"
    // InternalModel2Blockly.g:2904:1: rule__ClassDef__Group_13__1 : rule__ClassDef__Group_13__1__Impl ;
    public final void rule__ClassDef__Group_13__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2908:1: ( rule__ClassDef__Group_13__1__Impl )
            // InternalModel2Blockly.g:2909:2: rule__ClassDef__Group_13__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__Group_13__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_13__1"


    // $ANTLR start "rule__ClassDef__Group_13__1__Impl"
    // InternalModel2Blockly.g:2915:1: rule__ClassDef__Group_13__1__Impl : ( ( rule__ClassDef__CodeTemplateAssignment_13_1 ) ) ;
    public final void rule__ClassDef__Group_13__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2919:1: ( ( ( rule__ClassDef__CodeTemplateAssignment_13_1 ) ) )
            // InternalModel2Blockly.g:2920:1: ( ( rule__ClassDef__CodeTemplateAssignment_13_1 ) )
            {
            // InternalModel2Blockly.g:2920:1: ( ( rule__ClassDef__CodeTemplateAssignment_13_1 ) )
            // InternalModel2Blockly.g:2921:2: ( rule__ClassDef__CodeTemplateAssignment_13_1 )
            {
             before(grammarAccess.getClassDefAccess().getCodeTemplateAssignment_13_1()); 
            // InternalModel2Blockly.g:2922:2: ( rule__ClassDef__CodeTemplateAssignment_13_1 )
            // InternalModel2Blockly.g:2922:3: rule__ClassDef__CodeTemplateAssignment_13_1
            {
            pushFollow(FOLLOW_2);
            rule__ClassDef__CodeTemplateAssignment_13_1();

            state._fsp--;


            }

             after(grammarAccess.getClassDefAccess().getCodeTemplateAssignment_13_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Group_13__1__Impl"


    // $ANTLR start "rule__Attribute__Group__0"
    // InternalModel2Blockly.g:2931:1: rule__Attribute__Group__0 : rule__Attribute__Group__0__Impl rule__Attribute__Group__1 ;
    public final void rule__Attribute__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2935:1: ( rule__Attribute__Group__0__Impl rule__Attribute__Group__1 )
            // InternalModel2Blockly.g:2936:2: rule__Attribute__Group__0__Impl rule__Attribute__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Attribute__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__0"


    // $ANTLR start "rule__Attribute__Group__0__Impl"
    // InternalModel2Blockly.g:2943:1: rule__Attribute__Group__0__Impl : ( 'attribute' ) ;
    public final void rule__Attribute__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2947:1: ( ( 'attribute' ) )
            // InternalModel2Blockly.g:2948:1: ( 'attribute' )
            {
            // InternalModel2Blockly.g:2948:1: ( 'attribute' )
            // InternalModel2Blockly.g:2949:2: 'attribute'
            {
             before(grammarAccess.getAttributeAccess().getAttributeKeyword_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getAttributeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__0__Impl"


    // $ANTLR start "rule__Attribute__Group__1"
    // InternalModel2Blockly.g:2958:1: rule__Attribute__Group__1 : rule__Attribute__Group__1__Impl rule__Attribute__Group__2 ;
    public final void rule__Attribute__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2962:1: ( rule__Attribute__Group__1__Impl rule__Attribute__Group__2 )
            // InternalModel2Blockly.g:2963:2: rule__Attribute__Group__1__Impl rule__Attribute__Group__2
            {
            pushFollow(FOLLOW_20);
            rule__Attribute__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__1"


    // $ANTLR start "rule__Attribute__Group__1__Impl"
    // InternalModel2Blockly.g:2970:1: rule__Attribute__Group__1__Impl : ( ( rule__Attribute__NameAssignment_1 ) ) ;
    public final void rule__Attribute__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2974:1: ( ( ( rule__Attribute__NameAssignment_1 ) ) )
            // InternalModel2Blockly.g:2975:1: ( ( rule__Attribute__NameAssignment_1 ) )
            {
            // InternalModel2Blockly.g:2975:1: ( ( rule__Attribute__NameAssignment_1 ) )
            // InternalModel2Blockly.g:2976:2: ( rule__Attribute__NameAssignment_1 )
            {
             before(grammarAccess.getAttributeAccess().getNameAssignment_1()); 
            // InternalModel2Blockly.g:2977:2: ( rule__Attribute__NameAssignment_1 )
            // InternalModel2Blockly.g:2977:3: rule__Attribute__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__1__Impl"


    // $ANTLR start "rule__Attribute__Group__2"
    // InternalModel2Blockly.g:2985:1: rule__Attribute__Group__2 : rule__Attribute__Group__2__Impl rule__Attribute__Group__3 ;
    public final void rule__Attribute__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:2989:1: ( rule__Attribute__Group__2__Impl rule__Attribute__Group__3 )
            // InternalModel2Blockly.g:2990:2: rule__Attribute__Group__2__Impl rule__Attribute__Group__3
            {
            pushFollow(FOLLOW_21);
            rule__Attribute__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__2"


    // $ANTLR start "rule__Attribute__Group__2__Impl"
    // InternalModel2Blockly.g:2997:1: rule__Attribute__Group__2__Impl : ( ':' ) ;
    public final void rule__Attribute__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3001:1: ( ( ':' ) )
            // InternalModel2Blockly.g:3002:1: ( ':' )
            {
            // InternalModel2Blockly.g:3002:1: ( ':' )
            // InternalModel2Blockly.g:3003:2: ':'
            {
             before(grammarAccess.getAttributeAccess().getColonKeyword_2()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getColonKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__2__Impl"


    // $ANTLR start "rule__Attribute__Group__3"
    // InternalModel2Blockly.g:3012:1: rule__Attribute__Group__3 : rule__Attribute__Group__3__Impl rule__Attribute__Group__4 ;
    public final void rule__Attribute__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3016:1: ( rule__Attribute__Group__3__Impl rule__Attribute__Group__4 )
            // InternalModel2Blockly.g:3017:2: rule__Attribute__Group__3__Impl rule__Attribute__Group__4
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__3"


    // $ANTLR start "rule__Attribute__Group__3__Impl"
    // InternalModel2Blockly.g:3024:1: rule__Attribute__Group__3__Impl : ( ( rule__Attribute__TypeAssignment_3 ) ) ;
    public final void rule__Attribute__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3028:1: ( ( ( rule__Attribute__TypeAssignment_3 ) ) )
            // InternalModel2Blockly.g:3029:1: ( ( rule__Attribute__TypeAssignment_3 ) )
            {
            // InternalModel2Blockly.g:3029:1: ( ( rule__Attribute__TypeAssignment_3 ) )
            // InternalModel2Blockly.g:3030:2: ( rule__Attribute__TypeAssignment_3 )
            {
             before(grammarAccess.getAttributeAccess().getTypeAssignment_3()); 
            // InternalModel2Blockly.g:3031:2: ( rule__Attribute__TypeAssignment_3 )
            // InternalModel2Blockly.g:3031:3: rule__Attribute__TypeAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__TypeAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getTypeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__3__Impl"


    // $ANTLR start "rule__Attribute__Group__4"
    // InternalModel2Blockly.g:3039:1: rule__Attribute__Group__4 : rule__Attribute__Group__4__Impl rule__Attribute__Group__5 ;
    public final void rule__Attribute__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3043:1: ( rule__Attribute__Group__4__Impl rule__Attribute__Group__5 )
            // InternalModel2Blockly.g:3044:2: rule__Attribute__Group__4__Impl rule__Attribute__Group__5
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__4"


    // $ANTLR start "rule__Attribute__Group__4__Impl"
    // InternalModel2Blockly.g:3051:1: rule__Attribute__Group__4__Impl : ( ( rule__Attribute__CardinalityAssignment_4 )? ) ;
    public final void rule__Attribute__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3055:1: ( ( ( rule__Attribute__CardinalityAssignment_4 )? ) )
            // InternalModel2Blockly.g:3056:1: ( ( rule__Attribute__CardinalityAssignment_4 )? )
            {
            // InternalModel2Blockly.g:3056:1: ( ( rule__Attribute__CardinalityAssignment_4 )? )
            // InternalModel2Blockly.g:3057:2: ( rule__Attribute__CardinalityAssignment_4 )?
            {
             before(grammarAccess.getAttributeAccess().getCardinalityAssignment_4()); 
            // InternalModel2Blockly.g:3058:2: ( rule__Attribute__CardinalityAssignment_4 )?
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==64) ) {
                alt38=1;
            }
            switch (alt38) {
                case 1 :
                    // InternalModel2Blockly.g:3058:3: rule__Attribute__CardinalityAssignment_4
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__CardinalityAssignment_4();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getCardinalityAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__4__Impl"


    // $ANTLR start "rule__Attribute__Group__5"
    // InternalModel2Blockly.g:3066:1: rule__Attribute__Group__5 : rule__Attribute__Group__5__Impl rule__Attribute__Group__6 ;
    public final void rule__Attribute__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3070:1: ( rule__Attribute__Group__5__Impl rule__Attribute__Group__6 )
            // InternalModel2Blockly.g:3071:2: rule__Attribute__Group__5__Impl rule__Attribute__Group__6
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__5"


    // $ANTLR start "rule__Attribute__Group__5__Impl"
    // InternalModel2Blockly.g:3078:1: rule__Attribute__Group__5__Impl : ( ( rule__Attribute__Group_5__0 )? ) ;
    public final void rule__Attribute__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3082:1: ( ( ( rule__Attribute__Group_5__0 )? ) )
            // InternalModel2Blockly.g:3083:1: ( ( rule__Attribute__Group_5__0 )? )
            {
            // InternalModel2Blockly.g:3083:1: ( ( rule__Attribute__Group_5__0 )? )
            // InternalModel2Blockly.g:3084:2: ( rule__Attribute__Group_5__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_5()); 
            // InternalModel2Blockly.g:3085:2: ( rule__Attribute__Group_5__0 )?
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==25) ) {
                alt39=1;
            }
            switch (alt39) {
                case 1 :
                    // InternalModel2Blockly.g:3085:3: rule__Attribute__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__5__Impl"


    // $ANTLR start "rule__Attribute__Group__6"
    // InternalModel2Blockly.g:3093:1: rule__Attribute__Group__6 : rule__Attribute__Group__6__Impl rule__Attribute__Group__7 ;
    public final void rule__Attribute__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3097:1: ( rule__Attribute__Group__6__Impl rule__Attribute__Group__7 )
            // InternalModel2Blockly.g:3098:2: rule__Attribute__Group__6__Impl rule__Attribute__Group__7
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__6"


    // $ANTLR start "rule__Attribute__Group__6__Impl"
    // InternalModel2Blockly.g:3105:1: rule__Attribute__Group__6__Impl : ( ( rule__Attribute__Group_6__0 )? ) ;
    public final void rule__Attribute__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3109:1: ( ( ( rule__Attribute__Group_6__0 )? ) )
            // InternalModel2Blockly.g:3110:1: ( ( rule__Attribute__Group_6__0 )? )
            {
            // InternalModel2Blockly.g:3110:1: ( ( rule__Attribute__Group_6__0 )? )
            // InternalModel2Blockly.g:3111:2: ( rule__Attribute__Group_6__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_6()); 
            // InternalModel2Blockly.g:3112:2: ( rule__Attribute__Group_6__0 )?
            int alt40=2;
            int LA40_0 = input.LA(1);

            if ( (LA40_0==57) ) {
                alt40=1;
            }
            switch (alt40) {
                case 1 :
                    // InternalModel2Blockly.g:3112:3: rule__Attribute__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__6__Impl"


    // $ANTLR start "rule__Attribute__Group__7"
    // InternalModel2Blockly.g:3120:1: rule__Attribute__Group__7 : rule__Attribute__Group__7__Impl rule__Attribute__Group__8 ;
    public final void rule__Attribute__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3124:1: ( rule__Attribute__Group__7__Impl rule__Attribute__Group__8 )
            // InternalModel2Blockly.g:3125:2: rule__Attribute__Group__7__Impl rule__Attribute__Group__8
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__7"


    // $ANTLR start "rule__Attribute__Group__7__Impl"
    // InternalModel2Blockly.g:3132:1: rule__Attribute__Group__7__Impl : ( ( rule__Attribute__Group_7__0 )? ) ;
    public final void rule__Attribute__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3136:1: ( ( ( rule__Attribute__Group_7__0 )? ) )
            // InternalModel2Blockly.g:3137:1: ( ( rule__Attribute__Group_7__0 )? )
            {
            // InternalModel2Blockly.g:3137:1: ( ( rule__Attribute__Group_7__0 )? )
            // InternalModel2Blockly.g:3138:2: ( rule__Attribute__Group_7__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_7()); 
            // InternalModel2Blockly.g:3139:2: ( rule__Attribute__Group_7__0 )?
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==58) ) {
                alt41=1;
            }
            switch (alt41) {
                case 1 :
                    // InternalModel2Blockly.g:3139:3: rule__Attribute__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__7__Impl"


    // $ANTLR start "rule__Attribute__Group__8"
    // InternalModel2Blockly.g:3147:1: rule__Attribute__Group__8 : rule__Attribute__Group__8__Impl rule__Attribute__Group__9 ;
    public final void rule__Attribute__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3151:1: ( rule__Attribute__Group__8__Impl rule__Attribute__Group__9 )
            // InternalModel2Blockly.g:3152:2: rule__Attribute__Group__8__Impl rule__Attribute__Group__9
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__8"


    // $ANTLR start "rule__Attribute__Group__8__Impl"
    // InternalModel2Blockly.g:3159:1: rule__Attribute__Group__8__Impl : ( ( rule__Attribute__Group_8__0 )? ) ;
    public final void rule__Attribute__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3163:1: ( ( ( rule__Attribute__Group_8__0 )? ) )
            // InternalModel2Blockly.g:3164:1: ( ( rule__Attribute__Group_8__0 )? )
            {
            // InternalModel2Blockly.g:3164:1: ( ( rule__Attribute__Group_8__0 )? )
            // InternalModel2Blockly.g:3165:2: ( rule__Attribute__Group_8__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_8()); 
            // InternalModel2Blockly.g:3166:2: ( rule__Attribute__Group_8__0 )?
            int alt42=2;
            int LA42_0 = input.LA(1);

            if ( (LA42_0==59) ) {
                alt42=1;
            }
            switch (alt42) {
                case 1 :
                    // InternalModel2Blockly.g:3166:3: rule__Attribute__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__8__Impl"


    // $ANTLR start "rule__Attribute__Group__9"
    // InternalModel2Blockly.g:3174:1: rule__Attribute__Group__9 : rule__Attribute__Group__9__Impl rule__Attribute__Group__10 ;
    public final void rule__Attribute__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3178:1: ( rule__Attribute__Group__9__Impl rule__Attribute__Group__10 )
            // InternalModel2Blockly.g:3179:2: rule__Attribute__Group__9__Impl rule__Attribute__Group__10
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__9"


    // $ANTLR start "rule__Attribute__Group__9__Impl"
    // InternalModel2Blockly.g:3186:1: rule__Attribute__Group__9__Impl : ( ( rule__Attribute__Group_9__0 )? ) ;
    public final void rule__Attribute__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3190:1: ( ( ( rule__Attribute__Group_9__0 )? ) )
            // InternalModel2Blockly.g:3191:1: ( ( rule__Attribute__Group_9__0 )? )
            {
            // InternalModel2Blockly.g:3191:1: ( ( rule__Attribute__Group_9__0 )? )
            // InternalModel2Blockly.g:3192:2: ( rule__Attribute__Group_9__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_9()); 
            // InternalModel2Blockly.g:3193:2: ( rule__Attribute__Group_9__0 )?
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==60) ) {
                alt43=1;
            }
            switch (alt43) {
                case 1 :
                    // InternalModel2Blockly.g:3193:3: rule__Attribute__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__9__Impl"


    // $ANTLR start "rule__Attribute__Group__10"
    // InternalModel2Blockly.g:3201:1: rule__Attribute__Group__10 : rule__Attribute__Group__10__Impl rule__Attribute__Group__11 ;
    public final void rule__Attribute__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3205:1: ( rule__Attribute__Group__10__Impl rule__Attribute__Group__11 )
            // InternalModel2Blockly.g:3206:2: rule__Attribute__Group__10__Impl rule__Attribute__Group__11
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__10"


    // $ANTLR start "rule__Attribute__Group__10__Impl"
    // InternalModel2Blockly.g:3213:1: rule__Attribute__Group__10__Impl : ( ( rule__Attribute__Group_10__0 )? ) ;
    public final void rule__Attribute__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3217:1: ( ( ( rule__Attribute__Group_10__0 )? ) )
            // InternalModel2Blockly.g:3218:1: ( ( rule__Attribute__Group_10__0 )? )
            {
            // InternalModel2Blockly.g:3218:1: ( ( rule__Attribute__Group_10__0 )? )
            // InternalModel2Blockly.g:3219:2: ( rule__Attribute__Group_10__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_10()); 
            // InternalModel2Blockly.g:3220:2: ( rule__Attribute__Group_10__0 )?
            int alt44=2;
            int LA44_0 = input.LA(1);

            if ( (LA44_0==61) ) {
                alt44=1;
            }
            switch (alt44) {
                case 1 :
                    // InternalModel2Blockly.g:3220:3: rule__Attribute__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__10__Impl"


    // $ANTLR start "rule__Attribute__Group__11"
    // InternalModel2Blockly.g:3228:1: rule__Attribute__Group__11 : rule__Attribute__Group__11__Impl rule__Attribute__Group__12 ;
    public final void rule__Attribute__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3232:1: ( rule__Attribute__Group__11__Impl rule__Attribute__Group__12 )
            // InternalModel2Blockly.g:3233:2: rule__Attribute__Group__11__Impl rule__Attribute__Group__12
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__11"


    // $ANTLR start "rule__Attribute__Group__11__Impl"
    // InternalModel2Blockly.g:3240:1: rule__Attribute__Group__11__Impl : ( ( rule__Attribute__Group_11__0 )? ) ;
    public final void rule__Attribute__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3244:1: ( ( ( rule__Attribute__Group_11__0 )? ) )
            // InternalModel2Blockly.g:3245:1: ( ( rule__Attribute__Group_11__0 )? )
            {
            // InternalModel2Blockly.g:3245:1: ( ( rule__Attribute__Group_11__0 )? )
            // InternalModel2Blockly.g:3246:2: ( rule__Attribute__Group_11__0 )?
            {
             before(grammarAccess.getAttributeAccess().getGroup_11()); 
            // InternalModel2Blockly.g:3247:2: ( rule__Attribute__Group_11__0 )?
            int alt45=2;
            int LA45_0 = input.LA(1);

            if ( (LA45_0==62) ) {
                alt45=1;
            }
            switch (alt45) {
                case 1 :
                    // InternalModel2Blockly.g:3247:3: rule__Attribute__Group_11__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__Group_11__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getGroup_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__11__Impl"


    // $ANTLR start "rule__Attribute__Group__12"
    // InternalModel2Blockly.g:3255:1: rule__Attribute__Group__12 : rule__Attribute__Group__12__Impl rule__Attribute__Group__13 ;
    public final void rule__Attribute__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3259:1: ( rule__Attribute__Group__12__Impl rule__Attribute__Group__13 )
            // InternalModel2Blockly.g:3260:2: rule__Attribute__Group__12__Impl rule__Attribute__Group__13
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__12"


    // $ANTLR start "rule__Attribute__Group__12__Impl"
    // InternalModel2Blockly.g:3267:1: rule__Attribute__Group__12__Impl : ( ( rule__Attribute__RequiredAssignment_12 )? ) ;
    public final void rule__Attribute__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3271:1: ( ( ( rule__Attribute__RequiredAssignment_12 )? ) )
            // InternalModel2Blockly.g:3272:1: ( ( rule__Attribute__RequiredAssignment_12 )? )
            {
            // InternalModel2Blockly.g:3272:1: ( ( rule__Attribute__RequiredAssignment_12 )? )
            // InternalModel2Blockly.g:3273:2: ( rule__Attribute__RequiredAssignment_12 )?
            {
             before(grammarAccess.getAttributeAccess().getRequiredAssignment_12()); 
            // InternalModel2Blockly.g:3274:2: ( rule__Attribute__RequiredAssignment_12 )?
            int alt46=2;
            int LA46_0 = input.LA(1);

            if ( (LA46_0==92) ) {
                alt46=1;
            }
            switch (alt46) {
                case 1 :
                    // InternalModel2Blockly.g:3274:3: rule__Attribute__RequiredAssignment_12
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__RequiredAssignment_12();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getRequiredAssignment_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__12__Impl"


    // $ANTLR start "rule__Attribute__Group__13"
    // InternalModel2Blockly.g:3282:1: rule__Attribute__Group__13 : rule__Attribute__Group__13__Impl rule__Attribute__Group__14 ;
    public final void rule__Attribute__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3286:1: ( rule__Attribute__Group__13__Impl rule__Attribute__Group__14 )
            // InternalModel2Blockly.g:3287:2: rule__Attribute__Group__13__Impl rule__Attribute__Group__14
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__13__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__14();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__13"


    // $ANTLR start "rule__Attribute__Group__13__Impl"
    // InternalModel2Blockly.g:3294:1: rule__Attribute__Group__13__Impl : ( ( rule__Attribute__IdAssignment_13 )? ) ;
    public final void rule__Attribute__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3298:1: ( ( ( rule__Attribute__IdAssignment_13 )? ) )
            // InternalModel2Blockly.g:3299:1: ( ( rule__Attribute__IdAssignment_13 )? )
            {
            // InternalModel2Blockly.g:3299:1: ( ( rule__Attribute__IdAssignment_13 )? )
            // InternalModel2Blockly.g:3300:2: ( rule__Attribute__IdAssignment_13 )?
            {
             before(grammarAccess.getAttributeAccess().getIdAssignment_13()); 
            // InternalModel2Blockly.g:3301:2: ( rule__Attribute__IdAssignment_13 )?
            int alt47=2;
            int LA47_0 = input.LA(1);

            if ( (LA47_0==93) ) {
                alt47=1;
            }
            switch (alt47) {
                case 1 :
                    // InternalModel2Blockly.g:3301:3: rule__Attribute__IdAssignment_13
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__IdAssignment_13();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getIdAssignment_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__13__Impl"


    // $ANTLR start "rule__Attribute__Group__14"
    // InternalModel2Blockly.g:3309:1: rule__Attribute__Group__14 : rule__Attribute__Group__14__Impl rule__Attribute__Group__15 ;
    public final void rule__Attribute__Group__14() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3313:1: ( rule__Attribute__Group__14__Impl rule__Attribute__Group__15 )
            // InternalModel2Blockly.g:3314:2: rule__Attribute__Group__14__Impl rule__Attribute__Group__15
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__14__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__15();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__14"


    // $ANTLR start "rule__Attribute__Group__14__Impl"
    // InternalModel2Blockly.g:3321:1: rule__Attribute__Group__14__Impl : ( ( rule__Attribute__UniqueAssignment_14 )? ) ;
    public final void rule__Attribute__Group__14__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3325:1: ( ( ( rule__Attribute__UniqueAssignment_14 )? ) )
            // InternalModel2Blockly.g:3326:1: ( ( rule__Attribute__UniqueAssignment_14 )? )
            {
            // InternalModel2Blockly.g:3326:1: ( ( rule__Attribute__UniqueAssignment_14 )? )
            // InternalModel2Blockly.g:3327:2: ( rule__Attribute__UniqueAssignment_14 )?
            {
             before(grammarAccess.getAttributeAccess().getUniqueAssignment_14()); 
            // InternalModel2Blockly.g:3328:2: ( rule__Attribute__UniqueAssignment_14 )?
            int alt48=2;
            int LA48_0 = input.LA(1);

            if ( (LA48_0==94) ) {
                alt48=1;
            }
            switch (alt48) {
                case 1 :
                    // InternalModel2Blockly.g:3328:3: rule__Attribute__UniqueAssignment_14
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__UniqueAssignment_14();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getUniqueAssignment_14()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__14__Impl"


    // $ANTLR start "rule__Attribute__Group__15"
    // InternalModel2Blockly.g:3336:1: rule__Attribute__Group__15 : rule__Attribute__Group__15__Impl rule__Attribute__Group__16 ;
    public final void rule__Attribute__Group__15() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3340:1: ( rule__Attribute__Group__15__Impl rule__Attribute__Group__16 )
            // InternalModel2Blockly.g:3341:2: rule__Attribute__Group__15__Impl rule__Attribute__Group__16
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__15__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__16();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__15"


    // $ANTLR start "rule__Attribute__Group__15__Impl"
    // InternalModel2Blockly.g:3348:1: rule__Attribute__Group__15__Impl : ( ( rule__Attribute__NonUniqueAssignment_15 )? ) ;
    public final void rule__Attribute__Group__15__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3352:1: ( ( ( rule__Attribute__NonUniqueAssignment_15 )? ) )
            // InternalModel2Blockly.g:3353:1: ( ( rule__Attribute__NonUniqueAssignment_15 )? )
            {
            // InternalModel2Blockly.g:3353:1: ( ( rule__Attribute__NonUniqueAssignment_15 )? )
            // InternalModel2Blockly.g:3354:2: ( rule__Attribute__NonUniqueAssignment_15 )?
            {
             before(grammarAccess.getAttributeAccess().getNonUniqueAssignment_15()); 
            // InternalModel2Blockly.g:3355:2: ( rule__Attribute__NonUniqueAssignment_15 )?
            int alt49=2;
            int LA49_0 = input.LA(1);

            if ( (LA49_0==95) ) {
                alt49=1;
            }
            switch (alt49) {
                case 1 :
                    // InternalModel2Blockly.g:3355:3: rule__Attribute__NonUniqueAssignment_15
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__NonUniqueAssignment_15();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getNonUniqueAssignment_15()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__15__Impl"


    // $ANTLR start "rule__Attribute__Group__16"
    // InternalModel2Blockly.g:3363:1: rule__Attribute__Group__16 : rule__Attribute__Group__16__Impl rule__Attribute__Group__17 ;
    public final void rule__Attribute__Group__16() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3367:1: ( rule__Attribute__Group__16__Impl rule__Attribute__Group__17 )
            // InternalModel2Blockly.g:3368:2: rule__Attribute__Group__16__Impl rule__Attribute__Group__17
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__16__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__17();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__16"


    // $ANTLR start "rule__Attribute__Group__16__Impl"
    // InternalModel2Blockly.g:3375:1: rule__Attribute__Group__16__Impl : ( ( rule__Attribute__OrderedAssignment_16 )? ) ;
    public final void rule__Attribute__Group__16__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3379:1: ( ( ( rule__Attribute__OrderedAssignment_16 )? ) )
            // InternalModel2Blockly.g:3380:1: ( ( rule__Attribute__OrderedAssignment_16 )? )
            {
            // InternalModel2Blockly.g:3380:1: ( ( rule__Attribute__OrderedAssignment_16 )? )
            // InternalModel2Blockly.g:3381:2: ( rule__Attribute__OrderedAssignment_16 )?
            {
             before(grammarAccess.getAttributeAccess().getOrderedAssignment_16()); 
            // InternalModel2Blockly.g:3382:2: ( rule__Attribute__OrderedAssignment_16 )?
            int alt50=2;
            int LA50_0 = input.LA(1);

            if ( (LA50_0==96) ) {
                alt50=1;
            }
            switch (alt50) {
                case 1 :
                    // InternalModel2Blockly.g:3382:3: rule__Attribute__OrderedAssignment_16
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__OrderedAssignment_16();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getOrderedAssignment_16()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__16__Impl"


    // $ANTLR start "rule__Attribute__Group__17"
    // InternalModel2Blockly.g:3390:1: rule__Attribute__Group__17 : rule__Attribute__Group__17__Impl rule__Attribute__Group__18 ;
    public final void rule__Attribute__Group__17() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3394:1: ( rule__Attribute__Group__17__Impl rule__Attribute__Group__18 )
            // InternalModel2Blockly.g:3395:2: rule__Attribute__Group__17__Impl rule__Attribute__Group__18
            {
            pushFollow(FOLLOW_22);
            rule__Attribute__Group__17__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group__18();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__17"


    // $ANTLR start "rule__Attribute__Group__17__Impl"
    // InternalModel2Blockly.g:3402:1: rule__Attribute__Group__17__Impl : ( ( rule__Attribute__UnorderedAssignment_17 )? ) ;
    public final void rule__Attribute__Group__17__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3406:1: ( ( ( rule__Attribute__UnorderedAssignment_17 )? ) )
            // InternalModel2Blockly.g:3407:1: ( ( rule__Attribute__UnorderedAssignment_17 )? )
            {
            // InternalModel2Blockly.g:3407:1: ( ( rule__Attribute__UnorderedAssignment_17 )? )
            // InternalModel2Blockly.g:3408:2: ( rule__Attribute__UnorderedAssignment_17 )?
            {
             before(grammarAccess.getAttributeAccess().getUnorderedAssignment_17()); 
            // InternalModel2Blockly.g:3409:2: ( rule__Attribute__UnorderedAssignment_17 )?
            int alt51=2;
            int LA51_0 = input.LA(1);

            if ( (LA51_0==97) ) {
                alt51=1;
            }
            switch (alt51) {
                case 1 :
                    // InternalModel2Blockly.g:3409:3: rule__Attribute__UnorderedAssignment_17
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__UnorderedAssignment_17();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getUnorderedAssignment_17()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__17__Impl"


    // $ANTLR start "rule__Attribute__Group__18"
    // InternalModel2Blockly.g:3417:1: rule__Attribute__Group__18 : rule__Attribute__Group__18__Impl ;
    public final void rule__Attribute__Group__18() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3421:1: ( rule__Attribute__Group__18__Impl )
            // InternalModel2Blockly.g:3422:2: rule__Attribute__Group__18__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group__18__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__18"


    // $ANTLR start "rule__Attribute__Group__18__Impl"
    // InternalModel2Blockly.g:3428:1: rule__Attribute__Group__18__Impl : ( ( rule__Attribute__UiAssignment_18 )? ) ;
    public final void rule__Attribute__Group__18__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3432:1: ( ( ( rule__Attribute__UiAssignment_18 )? ) )
            // InternalModel2Blockly.g:3433:1: ( ( rule__Attribute__UiAssignment_18 )? )
            {
            // InternalModel2Blockly.g:3433:1: ( ( rule__Attribute__UiAssignment_18 )? )
            // InternalModel2Blockly.g:3434:2: ( rule__Attribute__UiAssignment_18 )?
            {
             before(grammarAccess.getAttributeAccess().getUiAssignment_18()); 
            // InternalModel2Blockly.g:3435:2: ( rule__Attribute__UiAssignment_18 )?
            int alt52=2;
            int LA52_0 = input.LA(1);

            if ( ((LA52_0>=71 && LA52_0<=78)||(LA52_0>=98 && LA52_0<=99)) ) {
                alt52=1;
            }
            switch (alt52) {
                case 1 :
                    // InternalModel2Blockly.g:3435:3: rule__Attribute__UiAssignment_18
                    {
                    pushFollow(FOLLOW_2);
                    rule__Attribute__UiAssignment_18();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAttributeAccess().getUiAssignment_18()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group__18__Impl"


    // $ANTLR start "rule__Attribute__Group_5__0"
    // InternalModel2Blockly.g:3444:1: rule__Attribute__Group_5__0 : rule__Attribute__Group_5__0__Impl rule__Attribute__Group_5__1 ;
    public final void rule__Attribute__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3448:1: ( rule__Attribute__Group_5__0__Impl rule__Attribute__Group_5__1 )
            // InternalModel2Blockly.g:3449:2: rule__Attribute__Group_5__0__Impl rule__Attribute__Group_5__1
            {
            pushFollow(FOLLOW_10);
            rule__Attribute__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_5__0"


    // $ANTLR start "rule__Attribute__Group_5__0__Impl"
    // InternalModel2Blockly.g:3456:1: rule__Attribute__Group_5__0__Impl : ( 'default' ) ;
    public final void rule__Attribute__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3460:1: ( ( 'default' ) )
            // InternalModel2Blockly.g:3461:1: ( 'default' )
            {
            // InternalModel2Blockly.g:3461:1: ( 'default' )
            // InternalModel2Blockly.g:3462:2: 'default'
            {
             before(grammarAccess.getAttributeAccess().getDefaultKeyword_5_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getDefaultKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_5__0__Impl"


    // $ANTLR start "rule__Attribute__Group_5__1"
    // InternalModel2Blockly.g:3471:1: rule__Attribute__Group_5__1 : rule__Attribute__Group_5__1__Impl ;
    public final void rule__Attribute__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3475:1: ( rule__Attribute__Group_5__1__Impl )
            // InternalModel2Blockly.g:3476:2: rule__Attribute__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_5__1"


    // $ANTLR start "rule__Attribute__Group_5__1__Impl"
    // InternalModel2Blockly.g:3482:1: rule__Attribute__Group_5__1__Impl : ( ( rule__Attribute__DefaultValueAssignment_5_1 ) ) ;
    public final void rule__Attribute__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3486:1: ( ( ( rule__Attribute__DefaultValueAssignment_5_1 ) ) )
            // InternalModel2Blockly.g:3487:1: ( ( rule__Attribute__DefaultValueAssignment_5_1 ) )
            {
            // InternalModel2Blockly.g:3487:1: ( ( rule__Attribute__DefaultValueAssignment_5_1 ) )
            // InternalModel2Blockly.g:3488:2: ( rule__Attribute__DefaultValueAssignment_5_1 )
            {
             before(grammarAccess.getAttributeAccess().getDefaultValueAssignment_5_1()); 
            // InternalModel2Blockly.g:3489:2: ( rule__Attribute__DefaultValueAssignment_5_1 )
            // InternalModel2Blockly.g:3489:3: rule__Attribute__DefaultValueAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__DefaultValueAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getDefaultValueAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_5__1__Impl"


    // $ANTLR start "rule__Attribute__Group_6__0"
    // InternalModel2Blockly.g:3498:1: rule__Attribute__Group_6__0 : rule__Attribute__Group_6__0__Impl rule__Attribute__Group_6__1 ;
    public final void rule__Attribute__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3502:1: ( rule__Attribute__Group_6__0__Impl rule__Attribute__Group_6__1 )
            // InternalModel2Blockly.g:3503:2: rule__Attribute__Group_6__0__Impl rule__Attribute__Group_6__1
            {
            pushFollow(FOLLOW_10);
            rule__Attribute__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_6__0"


    // $ANTLR start "rule__Attribute__Group_6__0__Impl"
    // InternalModel2Blockly.g:3510:1: rule__Attribute__Group_6__0__Impl : ( 'min' ) ;
    public final void rule__Attribute__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3514:1: ( ( 'min' ) )
            // InternalModel2Blockly.g:3515:1: ( 'min' )
            {
            // InternalModel2Blockly.g:3515:1: ( 'min' )
            // InternalModel2Blockly.g:3516:2: 'min'
            {
             before(grammarAccess.getAttributeAccess().getMinKeyword_6_0()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getMinKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_6__0__Impl"


    // $ANTLR start "rule__Attribute__Group_6__1"
    // InternalModel2Blockly.g:3525:1: rule__Attribute__Group_6__1 : rule__Attribute__Group_6__1__Impl ;
    public final void rule__Attribute__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3529:1: ( rule__Attribute__Group_6__1__Impl )
            // InternalModel2Blockly.g:3530:2: rule__Attribute__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_6__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_6__1"


    // $ANTLR start "rule__Attribute__Group_6__1__Impl"
    // InternalModel2Blockly.g:3536:1: rule__Attribute__Group_6__1__Impl : ( ( rule__Attribute__MinAssignment_6_1 ) ) ;
    public final void rule__Attribute__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3540:1: ( ( ( rule__Attribute__MinAssignment_6_1 ) ) )
            // InternalModel2Blockly.g:3541:1: ( ( rule__Attribute__MinAssignment_6_1 ) )
            {
            // InternalModel2Blockly.g:3541:1: ( ( rule__Attribute__MinAssignment_6_1 ) )
            // InternalModel2Blockly.g:3542:2: ( rule__Attribute__MinAssignment_6_1 )
            {
             before(grammarAccess.getAttributeAccess().getMinAssignment_6_1()); 
            // InternalModel2Blockly.g:3543:2: ( rule__Attribute__MinAssignment_6_1 )
            // InternalModel2Blockly.g:3543:3: rule__Attribute__MinAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__MinAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getMinAssignment_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_6__1__Impl"


    // $ANTLR start "rule__Attribute__Group_7__0"
    // InternalModel2Blockly.g:3552:1: rule__Attribute__Group_7__0 : rule__Attribute__Group_7__0__Impl rule__Attribute__Group_7__1 ;
    public final void rule__Attribute__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3556:1: ( rule__Attribute__Group_7__0__Impl rule__Attribute__Group_7__1 )
            // InternalModel2Blockly.g:3557:2: rule__Attribute__Group_7__0__Impl rule__Attribute__Group_7__1
            {
            pushFollow(FOLLOW_10);
            rule__Attribute__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_7__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_7__0"


    // $ANTLR start "rule__Attribute__Group_7__0__Impl"
    // InternalModel2Blockly.g:3564:1: rule__Attribute__Group_7__0__Impl : ( 'max' ) ;
    public final void rule__Attribute__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3568:1: ( ( 'max' ) )
            // InternalModel2Blockly.g:3569:1: ( 'max' )
            {
            // InternalModel2Blockly.g:3569:1: ( 'max' )
            // InternalModel2Blockly.g:3570:2: 'max'
            {
             before(grammarAccess.getAttributeAccess().getMaxKeyword_7_0()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getMaxKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_7__0__Impl"


    // $ANTLR start "rule__Attribute__Group_7__1"
    // InternalModel2Blockly.g:3579:1: rule__Attribute__Group_7__1 : rule__Attribute__Group_7__1__Impl ;
    public final void rule__Attribute__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3583:1: ( rule__Attribute__Group_7__1__Impl )
            // InternalModel2Blockly.g:3584:2: rule__Attribute__Group_7__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_7__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_7__1"


    // $ANTLR start "rule__Attribute__Group_7__1__Impl"
    // InternalModel2Blockly.g:3590:1: rule__Attribute__Group_7__1__Impl : ( ( rule__Attribute__MaxAssignment_7_1 ) ) ;
    public final void rule__Attribute__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3594:1: ( ( ( rule__Attribute__MaxAssignment_7_1 ) ) )
            // InternalModel2Blockly.g:3595:1: ( ( rule__Attribute__MaxAssignment_7_1 ) )
            {
            // InternalModel2Blockly.g:3595:1: ( ( rule__Attribute__MaxAssignment_7_1 ) )
            // InternalModel2Blockly.g:3596:2: ( rule__Attribute__MaxAssignment_7_1 )
            {
             before(grammarAccess.getAttributeAccess().getMaxAssignment_7_1()); 
            // InternalModel2Blockly.g:3597:2: ( rule__Attribute__MaxAssignment_7_1 )
            // InternalModel2Blockly.g:3597:3: rule__Attribute__MaxAssignment_7_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__MaxAssignment_7_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getMaxAssignment_7_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_7__1__Impl"


    // $ANTLR start "rule__Attribute__Group_8__0"
    // InternalModel2Blockly.g:3606:1: rule__Attribute__Group_8__0 : rule__Attribute__Group_8__0__Impl rule__Attribute__Group_8__1 ;
    public final void rule__Attribute__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3610:1: ( rule__Attribute__Group_8__0__Impl rule__Attribute__Group_8__1 )
            // InternalModel2Blockly.g:3611:2: rule__Attribute__Group_8__0__Impl rule__Attribute__Group_8__1
            {
            pushFollow(FOLLOW_10);
            rule__Attribute__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_8__0"


    // $ANTLR start "rule__Attribute__Group_8__0__Impl"
    // InternalModel2Blockly.g:3618:1: rule__Attribute__Group_8__0__Impl : ( 'src' ) ;
    public final void rule__Attribute__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3622:1: ( ( 'src' ) )
            // InternalModel2Blockly.g:3623:1: ( 'src' )
            {
            // InternalModel2Blockly.g:3623:1: ( 'src' )
            // InternalModel2Blockly.g:3624:2: 'src'
            {
             before(grammarAccess.getAttributeAccess().getSrcKeyword_8_0()); 
            match(input,59,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getSrcKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_8__0__Impl"


    // $ANTLR start "rule__Attribute__Group_8__1"
    // InternalModel2Blockly.g:3633:1: rule__Attribute__Group_8__1 : rule__Attribute__Group_8__1__Impl ;
    public final void rule__Attribute__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3637:1: ( rule__Attribute__Group_8__1__Impl )
            // InternalModel2Blockly.g:3638:2: rule__Attribute__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_8__1"


    // $ANTLR start "rule__Attribute__Group_8__1__Impl"
    // InternalModel2Blockly.g:3644:1: rule__Attribute__Group_8__1__Impl : ( ( rule__Attribute__ImageUrlAssignment_8_1 ) ) ;
    public final void rule__Attribute__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3648:1: ( ( ( rule__Attribute__ImageUrlAssignment_8_1 ) ) )
            // InternalModel2Blockly.g:3649:1: ( ( rule__Attribute__ImageUrlAssignment_8_1 ) )
            {
            // InternalModel2Blockly.g:3649:1: ( ( rule__Attribute__ImageUrlAssignment_8_1 ) )
            // InternalModel2Blockly.g:3650:2: ( rule__Attribute__ImageUrlAssignment_8_1 )
            {
             before(grammarAccess.getAttributeAccess().getImageUrlAssignment_8_1()); 
            // InternalModel2Blockly.g:3651:2: ( rule__Attribute__ImageUrlAssignment_8_1 )
            // InternalModel2Blockly.g:3651:3: rule__Attribute__ImageUrlAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__ImageUrlAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getImageUrlAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_8__1__Impl"


    // $ANTLR start "rule__Attribute__Group_9__0"
    // InternalModel2Blockly.g:3660:1: rule__Attribute__Group_9__0 : rule__Attribute__Group_9__0__Impl rule__Attribute__Group_9__1 ;
    public final void rule__Attribute__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3664:1: ( rule__Attribute__Group_9__0__Impl rule__Attribute__Group_9__1 )
            // InternalModel2Blockly.g:3665:2: rule__Attribute__Group_9__0__Impl rule__Attribute__Group_9__1
            {
            pushFollow(FOLLOW_23);
            rule__Attribute__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_9__0"


    // $ANTLR start "rule__Attribute__Group_9__0__Impl"
    // InternalModel2Blockly.g:3672:1: rule__Attribute__Group_9__0__Impl : ( 'width' ) ;
    public final void rule__Attribute__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3676:1: ( ( 'width' ) )
            // InternalModel2Blockly.g:3677:1: ( 'width' )
            {
            // InternalModel2Blockly.g:3677:1: ( 'width' )
            // InternalModel2Blockly.g:3678:2: 'width'
            {
             before(grammarAccess.getAttributeAccess().getWidthKeyword_9_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getWidthKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_9__0__Impl"


    // $ANTLR start "rule__Attribute__Group_9__1"
    // InternalModel2Blockly.g:3687:1: rule__Attribute__Group_9__1 : rule__Attribute__Group_9__1__Impl ;
    public final void rule__Attribute__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3691:1: ( rule__Attribute__Group_9__1__Impl )
            // InternalModel2Blockly.g:3692:2: rule__Attribute__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_9__1"


    // $ANTLR start "rule__Attribute__Group_9__1__Impl"
    // InternalModel2Blockly.g:3698:1: rule__Attribute__Group_9__1__Impl : ( ( rule__Attribute__ImageWidthAssignment_9_1 ) ) ;
    public final void rule__Attribute__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3702:1: ( ( ( rule__Attribute__ImageWidthAssignment_9_1 ) ) )
            // InternalModel2Blockly.g:3703:1: ( ( rule__Attribute__ImageWidthAssignment_9_1 ) )
            {
            // InternalModel2Blockly.g:3703:1: ( ( rule__Attribute__ImageWidthAssignment_9_1 ) )
            // InternalModel2Blockly.g:3704:2: ( rule__Attribute__ImageWidthAssignment_9_1 )
            {
             before(grammarAccess.getAttributeAccess().getImageWidthAssignment_9_1()); 
            // InternalModel2Blockly.g:3705:2: ( rule__Attribute__ImageWidthAssignment_9_1 )
            // InternalModel2Blockly.g:3705:3: rule__Attribute__ImageWidthAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__ImageWidthAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getImageWidthAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_9__1__Impl"


    // $ANTLR start "rule__Attribute__Group_10__0"
    // InternalModel2Blockly.g:3714:1: rule__Attribute__Group_10__0 : rule__Attribute__Group_10__0__Impl rule__Attribute__Group_10__1 ;
    public final void rule__Attribute__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3718:1: ( rule__Attribute__Group_10__0__Impl rule__Attribute__Group_10__1 )
            // InternalModel2Blockly.g:3719:2: rule__Attribute__Group_10__0__Impl rule__Attribute__Group_10__1
            {
            pushFollow(FOLLOW_23);
            rule__Attribute__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_10__0"


    // $ANTLR start "rule__Attribute__Group_10__0__Impl"
    // InternalModel2Blockly.g:3726:1: rule__Attribute__Group_10__0__Impl : ( 'height' ) ;
    public final void rule__Attribute__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3730:1: ( ( 'height' ) )
            // InternalModel2Blockly.g:3731:1: ( 'height' )
            {
            // InternalModel2Blockly.g:3731:1: ( 'height' )
            // InternalModel2Blockly.g:3732:2: 'height'
            {
             before(grammarAccess.getAttributeAccess().getHeightKeyword_10_0()); 
            match(input,61,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getHeightKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_10__0__Impl"


    // $ANTLR start "rule__Attribute__Group_10__1"
    // InternalModel2Blockly.g:3741:1: rule__Attribute__Group_10__1 : rule__Attribute__Group_10__1__Impl ;
    public final void rule__Attribute__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3745:1: ( rule__Attribute__Group_10__1__Impl )
            // InternalModel2Blockly.g:3746:2: rule__Attribute__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_10__1"


    // $ANTLR start "rule__Attribute__Group_10__1__Impl"
    // InternalModel2Blockly.g:3752:1: rule__Attribute__Group_10__1__Impl : ( ( rule__Attribute__ImageHeightAssignment_10_1 ) ) ;
    public final void rule__Attribute__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3756:1: ( ( ( rule__Attribute__ImageHeightAssignment_10_1 ) ) )
            // InternalModel2Blockly.g:3757:1: ( ( rule__Attribute__ImageHeightAssignment_10_1 ) )
            {
            // InternalModel2Blockly.g:3757:1: ( ( rule__Attribute__ImageHeightAssignment_10_1 ) )
            // InternalModel2Blockly.g:3758:2: ( rule__Attribute__ImageHeightAssignment_10_1 )
            {
             before(grammarAccess.getAttributeAccess().getImageHeightAssignment_10_1()); 
            // InternalModel2Blockly.g:3759:2: ( rule__Attribute__ImageHeightAssignment_10_1 )
            // InternalModel2Blockly.g:3759:3: rule__Attribute__ImageHeightAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__ImageHeightAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getImageHeightAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_10__1__Impl"


    // $ANTLR start "rule__Attribute__Group_11__0"
    // InternalModel2Blockly.g:3768:1: rule__Attribute__Group_11__0 : rule__Attribute__Group_11__0__Impl rule__Attribute__Group_11__1 ;
    public final void rule__Attribute__Group_11__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3772:1: ( rule__Attribute__Group_11__0__Impl rule__Attribute__Group_11__1 )
            // InternalModel2Blockly.g:3773:2: rule__Attribute__Group_11__0__Impl rule__Attribute__Group_11__1
            {
            pushFollow(FOLLOW_10);
            rule__Attribute__Group_11__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Attribute__Group_11__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_11__0"


    // $ANTLR start "rule__Attribute__Group_11__0__Impl"
    // InternalModel2Blockly.g:3780:1: rule__Attribute__Group_11__0__Impl : ( 'alt' ) ;
    public final void rule__Attribute__Group_11__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3784:1: ( ( 'alt' ) )
            // InternalModel2Blockly.g:3785:1: ( 'alt' )
            {
            // InternalModel2Blockly.g:3785:1: ( 'alt' )
            // InternalModel2Blockly.g:3786:2: 'alt'
            {
             before(grammarAccess.getAttributeAccess().getAltKeyword_11_0()); 
            match(input,62,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getAltKeyword_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_11__0__Impl"


    // $ANTLR start "rule__Attribute__Group_11__1"
    // InternalModel2Blockly.g:3795:1: rule__Attribute__Group_11__1 : rule__Attribute__Group_11__1__Impl ;
    public final void rule__Attribute__Group_11__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3799:1: ( rule__Attribute__Group_11__1__Impl )
            // InternalModel2Blockly.g:3800:2: rule__Attribute__Group_11__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__Group_11__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_11__1"


    // $ANTLR start "rule__Attribute__Group_11__1__Impl"
    // InternalModel2Blockly.g:3806:1: rule__Attribute__Group_11__1__Impl : ( ( rule__Attribute__ImageAltAssignment_11_1 ) ) ;
    public final void rule__Attribute__Group_11__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3810:1: ( ( ( rule__Attribute__ImageAltAssignment_11_1 ) ) )
            // InternalModel2Blockly.g:3811:1: ( ( rule__Attribute__ImageAltAssignment_11_1 ) )
            {
            // InternalModel2Blockly.g:3811:1: ( ( rule__Attribute__ImageAltAssignment_11_1 ) )
            // InternalModel2Blockly.g:3812:2: ( rule__Attribute__ImageAltAssignment_11_1 )
            {
             before(grammarAccess.getAttributeAccess().getImageAltAssignment_11_1()); 
            // InternalModel2Blockly.g:3813:2: ( rule__Attribute__ImageAltAssignment_11_1 )
            // InternalModel2Blockly.g:3813:3: rule__Attribute__ImageAltAssignment_11_1
            {
            pushFollow(FOLLOW_2);
            rule__Attribute__ImageAltAssignment_11_1();

            state._fsp--;


            }

             after(grammarAccess.getAttributeAccess().getImageAltAssignment_11_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__Group_11__1__Impl"


    // $ANTLR start "rule__Containment__Group__0"
    // InternalModel2Blockly.g:3822:1: rule__Containment__Group__0 : rule__Containment__Group__0__Impl rule__Containment__Group__1 ;
    public final void rule__Containment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3826:1: ( rule__Containment__Group__0__Impl rule__Containment__Group__1 )
            // InternalModel2Blockly.g:3827:2: rule__Containment__Group__0__Impl rule__Containment__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Containment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__0"


    // $ANTLR start "rule__Containment__Group__0__Impl"
    // InternalModel2Blockly.g:3834:1: rule__Containment__Group__0__Impl : ( 'contains' ) ;
    public final void rule__Containment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3838:1: ( ( 'contains' ) )
            // InternalModel2Blockly.g:3839:1: ( 'contains' )
            {
            // InternalModel2Blockly.g:3839:1: ( 'contains' )
            // InternalModel2Blockly.g:3840:2: 'contains'
            {
             before(grammarAccess.getContainmentAccess().getContainsKeyword_0()); 
            match(input,63,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getContainsKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__0__Impl"


    // $ANTLR start "rule__Containment__Group__1"
    // InternalModel2Blockly.g:3849:1: rule__Containment__Group__1 : rule__Containment__Group__1__Impl rule__Containment__Group__2 ;
    public final void rule__Containment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3853:1: ( rule__Containment__Group__1__Impl rule__Containment__Group__2 )
            // InternalModel2Blockly.g:3854:2: rule__Containment__Group__1__Impl rule__Containment__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Containment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__1"


    // $ANTLR start "rule__Containment__Group__1__Impl"
    // InternalModel2Blockly.g:3861:1: rule__Containment__Group__1__Impl : ( ( rule__Containment__TypeAssignment_1 ) ) ;
    public final void rule__Containment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3865:1: ( ( ( rule__Containment__TypeAssignment_1 ) ) )
            // InternalModel2Blockly.g:3866:1: ( ( rule__Containment__TypeAssignment_1 ) )
            {
            // InternalModel2Blockly.g:3866:1: ( ( rule__Containment__TypeAssignment_1 ) )
            // InternalModel2Blockly.g:3867:2: ( rule__Containment__TypeAssignment_1 )
            {
             before(grammarAccess.getContainmentAccess().getTypeAssignment_1()); 
            // InternalModel2Blockly.g:3868:2: ( rule__Containment__TypeAssignment_1 )
            // InternalModel2Blockly.g:3868:3: rule__Containment__TypeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Containment__TypeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getContainmentAccess().getTypeAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__1__Impl"


    // $ANTLR start "rule__Containment__Group__2"
    // InternalModel2Blockly.g:3876:1: rule__Containment__Group__2 : rule__Containment__Group__2__Impl rule__Containment__Group__3 ;
    public final void rule__Containment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3880:1: ( rule__Containment__Group__2__Impl rule__Containment__Group__3 )
            // InternalModel2Blockly.g:3881:2: rule__Containment__Group__2__Impl rule__Containment__Group__3
            {
            pushFollow(FOLLOW_24);
            rule__Containment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__2"


    // $ANTLR start "rule__Containment__Group__2__Impl"
    // InternalModel2Blockly.g:3888:1: rule__Containment__Group__2__Impl : ( ( rule__Containment__NameAssignment_2 ) ) ;
    public final void rule__Containment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3892:1: ( ( ( rule__Containment__NameAssignment_2 ) ) )
            // InternalModel2Blockly.g:3893:1: ( ( rule__Containment__NameAssignment_2 ) )
            {
            // InternalModel2Blockly.g:3893:1: ( ( rule__Containment__NameAssignment_2 ) )
            // InternalModel2Blockly.g:3894:2: ( rule__Containment__NameAssignment_2 )
            {
             before(grammarAccess.getContainmentAccess().getNameAssignment_2()); 
            // InternalModel2Blockly.g:3895:2: ( rule__Containment__NameAssignment_2 )
            // InternalModel2Blockly.g:3895:3: rule__Containment__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Containment__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getContainmentAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__2__Impl"


    // $ANTLR start "rule__Containment__Group__3"
    // InternalModel2Blockly.g:3903:1: rule__Containment__Group__3 : rule__Containment__Group__3__Impl rule__Containment__Group__4 ;
    public final void rule__Containment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3907:1: ( rule__Containment__Group__3__Impl rule__Containment__Group__4 )
            // InternalModel2Blockly.g:3908:2: rule__Containment__Group__3__Impl rule__Containment__Group__4
            {
            pushFollow(FOLLOW_24);
            rule__Containment__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__3"


    // $ANTLR start "rule__Containment__Group__3__Impl"
    // InternalModel2Blockly.g:3915:1: rule__Containment__Group__3__Impl : ( ( rule__Containment__Group_3__0 )? ) ;
    public final void rule__Containment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3919:1: ( ( ( rule__Containment__Group_3__0 )? ) )
            // InternalModel2Blockly.g:3920:1: ( ( rule__Containment__Group_3__0 )? )
            {
            // InternalModel2Blockly.g:3920:1: ( ( rule__Containment__Group_3__0 )? )
            // InternalModel2Blockly.g:3921:2: ( rule__Containment__Group_3__0 )?
            {
             before(grammarAccess.getContainmentAccess().getGroup_3()); 
            // InternalModel2Blockly.g:3922:2: ( rule__Containment__Group_3__0 )?
            int alt53=2;
            int LA53_0 = input.LA(1);

            if ( (LA53_0==64) ) {
                alt53=1;
            }
            switch (alt53) {
                case 1 :
                    // InternalModel2Blockly.g:3922:3: rule__Containment__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Containment__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getContainmentAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__3__Impl"


    // $ANTLR start "rule__Containment__Group__4"
    // InternalModel2Blockly.g:3930:1: rule__Containment__Group__4 : rule__Containment__Group__4__Impl ;
    public final void rule__Containment__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3934:1: ( rule__Containment__Group__4__Impl )
            // InternalModel2Blockly.g:3935:2: rule__Containment__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Containment__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__4"


    // $ANTLR start "rule__Containment__Group__4__Impl"
    // InternalModel2Blockly.g:3941:1: rule__Containment__Group__4__Impl : ( ( rule__Containment__UiAssignment_4 )? ) ;
    public final void rule__Containment__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3945:1: ( ( ( rule__Containment__UiAssignment_4 )? ) )
            // InternalModel2Blockly.g:3946:1: ( ( rule__Containment__UiAssignment_4 )? )
            {
            // InternalModel2Blockly.g:3946:1: ( ( rule__Containment__UiAssignment_4 )? )
            // InternalModel2Blockly.g:3947:2: ( rule__Containment__UiAssignment_4 )?
            {
             before(grammarAccess.getContainmentAccess().getUiAssignment_4()); 
            // InternalModel2Blockly.g:3948:2: ( rule__Containment__UiAssignment_4 )?
            int alt54=2;
            int LA54_0 = input.LA(1);

            if ( ((LA54_0>=71 && LA54_0<=78)||(LA54_0>=98 && LA54_0<=99)) ) {
                alt54=1;
            }
            switch (alt54) {
                case 1 :
                    // InternalModel2Blockly.g:3948:3: rule__Containment__UiAssignment_4
                    {
                    pushFollow(FOLLOW_2);
                    rule__Containment__UiAssignment_4();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getContainmentAccess().getUiAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group__4__Impl"


    // $ANTLR start "rule__Containment__Group_3__0"
    // InternalModel2Blockly.g:3957:1: rule__Containment__Group_3__0 : rule__Containment__Group_3__0__Impl rule__Containment__Group_3__1 ;
    public final void rule__Containment__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3961:1: ( rule__Containment__Group_3__0__Impl rule__Containment__Group_3__1 )
            // InternalModel2Blockly.g:3962:2: rule__Containment__Group_3__0__Impl rule__Containment__Group_3__1
            {
            pushFollow(FOLLOW_23);
            rule__Containment__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__0"


    // $ANTLR start "rule__Containment__Group_3__0__Impl"
    // InternalModel2Blockly.g:3969:1: rule__Containment__Group_3__0__Impl : ( '[' ) ;
    public final void rule__Containment__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3973:1: ( ( '[' ) )
            // InternalModel2Blockly.g:3974:1: ( '[' )
            {
            // InternalModel2Blockly.g:3974:1: ( '[' )
            // InternalModel2Blockly.g:3975:2: '['
            {
             before(grammarAccess.getContainmentAccess().getLeftSquareBracketKeyword_3_0()); 
            match(input,64,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getLeftSquareBracketKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__0__Impl"


    // $ANTLR start "rule__Containment__Group_3__1"
    // InternalModel2Blockly.g:3984:1: rule__Containment__Group_3__1 : rule__Containment__Group_3__1__Impl rule__Containment__Group_3__2 ;
    public final void rule__Containment__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:3988:1: ( rule__Containment__Group_3__1__Impl rule__Containment__Group_3__2 )
            // InternalModel2Blockly.g:3989:2: rule__Containment__Group_3__1__Impl rule__Containment__Group_3__2
            {
            pushFollow(FOLLOW_25);
            rule__Containment__Group_3__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group_3__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__1"


    // $ANTLR start "rule__Containment__Group_3__1__Impl"
    // InternalModel2Blockly.g:3996:1: rule__Containment__Group_3__1__Impl : ( ( rule__Containment__LowerAssignment_3_1 ) ) ;
    public final void rule__Containment__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4000:1: ( ( ( rule__Containment__LowerAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:4001:1: ( ( rule__Containment__LowerAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:4001:1: ( ( rule__Containment__LowerAssignment_3_1 ) )
            // InternalModel2Blockly.g:4002:2: ( rule__Containment__LowerAssignment_3_1 )
            {
             before(grammarAccess.getContainmentAccess().getLowerAssignment_3_1()); 
            // InternalModel2Blockly.g:4003:2: ( rule__Containment__LowerAssignment_3_1 )
            // InternalModel2Blockly.g:4003:3: rule__Containment__LowerAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Containment__LowerAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getContainmentAccess().getLowerAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__1__Impl"


    // $ANTLR start "rule__Containment__Group_3__2"
    // InternalModel2Blockly.g:4011:1: rule__Containment__Group_3__2 : rule__Containment__Group_3__2__Impl rule__Containment__Group_3__3 ;
    public final void rule__Containment__Group_3__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4015:1: ( rule__Containment__Group_3__2__Impl rule__Containment__Group_3__3 )
            // InternalModel2Blockly.g:4016:2: rule__Containment__Group_3__2__Impl rule__Containment__Group_3__3
            {
            pushFollow(FOLLOW_23);
            rule__Containment__Group_3__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group_3__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__2"


    // $ANTLR start "rule__Containment__Group_3__2__Impl"
    // InternalModel2Blockly.g:4023:1: rule__Containment__Group_3__2__Impl : ( '..' ) ;
    public final void rule__Containment__Group_3__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4027:1: ( ( '..' ) )
            // InternalModel2Blockly.g:4028:1: ( '..' )
            {
            // InternalModel2Blockly.g:4028:1: ( '..' )
            // InternalModel2Blockly.g:4029:2: '..'
            {
             before(grammarAccess.getContainmentAccess().getFullStopFullStopKeyword_3_2()); 
            match(input,65,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getFullStopFullStopKeyword_3_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__2__Impl"


    // $ANTLR start "rule__Containment__Group_3__3"
    // InternalModel2Blockly.g:4038:1: rule__Containment__Group_3__3 : rule__Containment__Group_3__3__Impl rule__Containment__Group_3__4 ;
    public final void rule__Containment__Group_3__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4042:1: ( rule__Containment__Group_3__3__Impl rule__Containment__Group_3__4 )
            // InternalModel2Blockly.g:4043:2: rule__Containment__Group_3__3__Impl rule__Containment__Group_3__4
            {
            pushFollow(FOLLOW_26);
            rule__Containment__Group_3__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Containment__Group_3__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__3"


    // $ANTLR start "rule__Containment__Group_3__3__Impl"
    // InternalModel2Blockly.g:4050:1: rule__Containment__Group_3__3__Impl : ( ( rule__Containment__UpperAssignment_3_3 ) ) ;
    public final void rule__Containment__Group_3__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4054:1: ( ( ( rule__Containment__UpperAssignment_3_3 ) ) )
            // InternalModel2Blockly.g:4055:1: ( ( rule__Containment__UpperAssignment_3_3 ) )
            {
            // InternalModel2Blockly.g:4055:1: ( ( rule__Containment__UpperAssignment_3_3 ) )
            // InternalModel2Blockly.g:4056:2: ( rule__Containment__UpperAssignment_3_3 )
            {
             before(grammarAccess.getContainmentAccess().getUpperAssignment_3_3()); 
            // InternalModel2Blockly.g:4057:2: ( rule__Containment__UpperAssignment_3_3 )
            // InternalModel2Blockly.g:4057:3: rule__Containment__UpperAssignment_3_3
            {
            pushFollow(FOLLOW_2);
            rule__Containment__UpperAssignment_3_3();

            state._fsp--;


            }

             after(grammarAccess.getContainmentAccess().getUpperAssignment_3_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__3__Impl"


    // $ANTLR start "rule__Containment__Group_3__4"
    // InternalModel2Blockly.g:4065:1: rule__Containment__Group_3__4 : rule__Containment__Group_3__4__Impl ;
    public final void rule__Containment__Group_3__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4069:1: ( rule__Containment__Group_3__4__Impl )
            // InternalModel2Blockly.g:4070:2: rule__Containment__Group_3__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Containment__Group_3__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__4"


    // $ANTLR start "rule__Containment__Group_3__4__Impl"
    // InternalModel2Blockly.g:4076:1: rule__Containment__Group_3__4__Impl : ( ']' ) ;
    public final void rule__Containment__Group_3__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4080:1: ( ( ']' ) )
            // InternalModel2Blockly.g:4081:1: ( ']' )
            {
            // InternalModel2Blockly.g:4081:1: ( ']' )
            // InternalModel2Blockly.g:4082:2: ']'
            {
             before(grammarAccess.getContainmentAccess().getRightSquareBracketKeyword_3_4()); 
            match(input,66,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getRightSquareBracketKeyword_3_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__Group_3__4__Impl"


    // $ANTLR start "rule__Reference__Group__0"
    // InternalModel2Blockly.g:4092:1: rule__Reference__Group__0 : rule__Reference__Group__0__Impl rule__Reference__Group__1 ;
    public final void rule__Reference__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4096:1: ( rule__Reference__Group__0__Impl rule__Reference__Group__1 )
            // InternalModel2Blockly.g:4097:2: rule__Reference__Group__0__Impl rule__Reference__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Reference__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__0"


    // $ANTLR start "rule__Reference__Group__0__Impl"
    // InternalModel2Blockly.g:4104:1: rule__Reference__Group__0__Impl : ( 'reference' ) ;
    public final void rule__Reference__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4108:1: ( ( 'reference' ) )
            // InternalModel2Blockly.g:4109:1: ( 'reference' )
            {
            // InternalModel2Blockly.g:4109:1: ( 'reference' )
            // InternalModel2Blockly.g:4110:2: 'reference'
            {
             before(grammarAccess.getReferenceAccess().getReferenceKeyword_0()); 
            match(input,67,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getReferenceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__0__Impl"


    // $ANTLR start "rule__Reference__Group__1"
    // InternalModel2Blockly.g:4119:1: rule__Reference__Group__1 : rule__Reference__Group__1__Impl rule__Reference__Group__2 ;
    public final void rule__Reference__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4123:1: ( rule__Reference__Group__1__Impl rule__Reference__Group__2 )
            // InternalModel2Blockly.g:4124:2: rule__Reference__Group__1__Impl rule__Reference__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Reference__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__1"


    // $ANTLR start "rule__Reference__Group__1__Impl"
    // InternalModel2Blockly.g:4131:1: rule__Reference__Group__1__Impl : ( ( rule__Reference__TypeAssignment_1 ) ) ;
    public final void rule__Reference__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4135:1: ( ( ( rule__Reference__TypeAssignment_1 ) ) )
            // InternalModel2Blockly.g:4136:1: ( ( rule__Reference__TypeAssignment_1 ) )
            {
            // InternalModel2Blockly.g:4136:1: ( ( rule__Reference__TypeAssignment_1 ) )
            // InternalModel2Blockly.g:4137:2: ( rule__Reference__TypeAssignment_1 )
            {
             before(grammarAccess.getReferenceAccess().getTypeAssignment_1()); 
            // InternalModel2Blockly.g:4138:2: ( rule__Reference__TypeAssignment_1 )
            // InternalModel2Blockly.g:4138:3: rule__Reference__TypeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Reference__TypeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getReferenceAccess().getTypeAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__1__Impl"


    // $ANTLR start "rule__Reference__Group__2"
    // InternalModel2Blockly.g:4146:1: rule__Reference__Group__2 : rule__Reference__Group__2__Impl rule__Reference__Group__3 ;
    public final void rule__Reference__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4150:1: ( rule__Reference__Group__2__Impl rule__Reference__Group__3 )
            // InternalModel2Blockly.g:4151:2: rule__Reference__Group__2__Impl rule__Reference__Group__3
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__2"


    // $ANTLR start "rule__Reference__Group__2__Impl"
    // InternalModel2Blockly.g:4158:1: rule__Reference__Group__2__Impl : ( ( rule__Reference__NameAssignment_2 ) ) ;
    public final void rule__Reference__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4162:1: ( ( ( rule__Reference__NameAssignment_2 ) ) )
            // InternalModel2Blockly.g:4163:1: ( ( rule__Reference__NameAssignment_2 ) )
            {
            // InternalModel2Blockly.g:4163:1: ( ( rule__Reference__NameAssignment_2 ) )
            // InternalModel2Blockly.g:4164:2: ( rule__Reference__NameAssignment_2 )
            {
             before(grammarAccess.getReferenceAccess().getNameAssignment_2()); 
            // InternalModel2Blockly.g:4165:2: ( rule__Reference__NameAssignment_2 )
            // InternalModel2Blockly.g:4165:3: rule__Reference__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Reference__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getReferenceAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__2__Impl"


    // $ANTLR start "rule__Reference__Group__3"
    // InternalModel2Blockly.g:4173:1: rule__Reference__Group__3 : rule__Reference__Group__3__Impl rule__Reference__Group__4 ;
    public final void rule__Reference__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4177:1: ( rule__Reference__Group__3__Impl rule__Reference__Group__4 )
            // InternalModel2Blockly.g:4178:2: rule__Reference__Group__3__Impl rule__Reference__Group__4
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__3"


    // $ANTLR start "rule__Reference__Group__3__Impl"
    // InternalModel2Blockly.g:4185:1: rule__Reference__Group__3__Impl : ( ( rule__Reference__CardinalityAssignment_3 )? ) ;
    public final void rule__Reference__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4189:1: ( ( ( rule__Reference__CardinalityAssignment_3 )? ) )
            // InternalModel2Blockly.g:4190:1: ( ( rule__Reference__CardinalityAssignment_3 )? )
            {
            // InternalModel2Blockly.g:4190:1: ( ( rule__Reference__CardinalityAssignment_3 )? )
            // InternalModel2Blockly.g:4191:2: ( rule__Reference__CardinalityAssignment_3 )?
            {
             before(grammarAccess.getReferenceAccess().getCardinalityAssignment_3()); 
            // InternalModel2Blockly.g:4192:2: ( rule__Reference__CardinalityAssignment_3 )?
            int alt55=2;
            int LA55_0 = input.LA(1);

            if ( (LA55_0==64) ) {
                alt55=1;
            }
            switch (alt55) {
                case 1 :
                    // InternalModel2Blockly.g:4192:3: rule__Reference__CardinalityAssignment_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__CardinalityAssignment_3();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getCardinalityAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__3__Impl"


    // $ANTLR start "rule__Reference__Group__4"
    // InternalModel2Blockly.g:4200:1: rule__Reference__Group__4 : rule__Reference__Group__4__Impl rule__Reference__Group__5 ;
    public final void rule__Reference__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4204:1: ( rule__Reference__Group__4__Impl rule__Reference__Group__5 )
            // InternalModel2Blockly.g:4205:2: rule__Reference__Group__4__Impl rule__Reference__Group__5
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__4"


    // $ANTLR start "rule__Reference__Group__4__Impl"
    // InternalModel2Blockly.g:4212:1: rule__Reference__Group__4__Impl : ( ( rule__Reference__Group_4__0 )? ) ;
    public final void rule__Reference__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4216:1: ( ( ( rule__Reference__Group_4__0 )? ) )
            // InternalModel2Blockly.g:4217:1: ( ( rule__Reference__Group_4__0 )? )
            {
            // InternalModel2Blockly.g:4217:1: ( ( rule__Reference__Group_4__0 )? )
            // InternalModel2Blockly.g:4218:2: ( rule__Reference__Group_4__0 )?
            {
             before(grammarAccess.getReferenceAccess().getGroup_4()); 
            // InternalModel2Blockly.g:4219:2: ( rule__Reference__Group_4__0 )?
            int alt56=2;
            int LA56_0 = input.LA(1);

            if ( (LA56_0==68) ) {
                alt56=1;
            }
            switch (alt56) {
                case 1 :
                    // InternalModel2Blockly.g:4219:3: rule__Reference__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__4__Impl"


    // $ANTLR start "rule__Reference__Group__5"
    // InternalModel2Blockly.g:4227:1: rule__Reference__Group__5 : rule__Reference__Group__5__Impl rule__Reference__Group__6 ;
    public final void rule__Reference__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4231:1: ( rule__Reference__Group__5__Impl rule__Reference__Group__6 )
            // InternalModel2Blockly.g:4232:2: rule__Reference__Group__5__Impl rule__Reference__Group__6
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__5"


    // $ANTLR start "rule__Reference__Group__5__Impl"
    // InternalModel2Blockly.g:4239:1: rule__Reference__Group__5__Impl : ( ( rule__Reference__RequiredAssignment_5 )? ) ;
    public final void rule__Reference__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4243:1: ( ( ( rule__Reference__RequiredAssignment_5 )? ) )
            // InternalModel2Blockly.g:4244:1: ( ( rule__Reference__RequiredAssignment_5 )? )
            {
            // InternalModel2Blockly.g:4244:1: ( ( rule__Reference__RequiredAssignment_5 )? )
            // InternalModel2Blockly.g:4245:2: ( rule__Reference__RequiredAssignment_5 )?
            {
             before(grammarAccess.getReferenceAccess().getRequiredAssignment_5()); 
            // InternalModel2Blockly.g:4246:2: ( rule__Reference__RequiredAssignment_5 )?
            int alt57=2;
            int LA57_0 = input.LA(1);

            if ( (LA57_0==92) ) {
                alt57=1;
            }
            switch (alt57) {
                case 1 :
                    // InternalModel2Blockly.g:4246:3: rule__Reference__RequiredAssignment_5
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__RequiredAssignment_5();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getRequiredAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__5__Impl"


    // $ANTLR start "rule__Reference__Group__6"
    // InternalModel2Blockly.g:4254:1: rule__Reference__Group__6 : rule__Reference__Group__6__Impl rule__Reference__Group__7 ;
    public final void rule__Reference__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4258:1: ( rule__Reference__Group__6__Impl rule__Reference__Group__7 )
            // InternalModel2Blockly.g:4259:2: rule__Reference__Group__6__Impl rule__Reference__Group__7
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__6"


    // $ANTLR start "rule__Reference__Group__6__Impl"
    // InternalModel2Blockly.g:4266:1: rule__Reference__Group__6__Impl : ( ( rule__Reference__UniqueAssignment_6 )? ) ;
    public final void rule__Reference__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4270:1: ( ( ( rule__Reference__UniqueAssignment_6 )? ) )
            // InternalModel2Blockly.g:4271:1: ( ( rule__Reference__UniqueAssignment_6 )? )
            {
            // InternalModel2Blockly.g:4271:1: ( ( rule__Reference__UniqueAssignment_6 )? )
            // InternalModel2Blockly.g:4272:2: ( rule__Reference__UniqueAssignment_6 )?
            {
             before(grammarAccess.getReferenceAccess().getUniqueAssignment_6()); 
            // InternalModel2Blockly.g:4273:2: ( rule__Reference__UniqueAssignment_6 )?
            int alt58=2;
            int LA58_0 = input.LA(1);

            if ( (LA58_0==94) ) {
                alt58=1;
            }
            switch (alt58) {
                case 1 :
                    // InternalModel2Blockly.g:4273:3: rule__Reference__UniqueAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__UniqueAssignment_6();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getUniqueAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__6__Impl"


    // $ANTLR start "rule__Reference__Group__7"
    // InternalModel2Blockly.g:4281:1: rule__Reference__Group__7 : rule__Reference__Group__7__Impl rule__Reference__Group__8 ;
    public final void rule__Reference__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4285:1: ( rule__Reference__Group__7__Impl rule__Reference__Group__8 )
            // InternalModel2Blockly.g:4286:2: rule__Reference__Group__7__Impl rule__Reference__Group__8
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__7"


    // $ANTLR start "rule__Reference__Group__7__Impl"
    // InternalModel2Blockly.g:4293:1: rule__Reference__Group__7__Impl : ( ( rule__Reference__NonUniqueAssignment_7 )? ) ;
    public final void rule__Reference__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4297:1: ( ( ( rule__Reference__NonUniqueAssignment_7 )? ) )
            // InternalModel2Blockly.g:4298:1: ( ( rule__Reference__NonUniqueAssignment_7 )? )
            {
            // InternalModel2Blockly.g:4298:1: ( ( rule__Reference__NonUniqueAssignment_7 )? )
            // InternalModel2Blockly.g:4299:2: ( rule__Reference__NonUniqueAssignment_7 )?
            {
             before(grammarAccess.getReferenceAccess().getNonUniqueAssignment_7()); 
            // InternalModel2Blockly.g:4300:2: ( rule__Reference__NonUniqueAssignment_7 )?
            int alt59=2;
            int LA59_0 = input.LA(1);

            if ( (LA59_0==95) ) {
                alt59=1;
            }
            switch (alt59) {
                case 1 :
                    // InternalModel2Blockly.g:4300:3: rule__Reference__NonUniqueAssignment_7
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__NonUniqueAssignment_7();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getNonUniqueAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__7__Impl"


    // $ANTLR start "rule__Reference__Group__8"
    // InternalModel2Blockly.g:4308:1: rule__Reference__Group__8 : rule__Reference__Group__8__Impl rule__Reference__Group__9 ;
    public final void rule__Reference__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4312:1: ( rule__Reference__Group__8__Impl rule__Reference__Group__9 )
            // InternalModel2Blockly.g:4313:2: rule__Reference__Group__8__Impl rule__Reference__Group__9
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__8"


    // $ANTLR start "rule__Reference__Group__8__Impl"
    // InternalModel2Blockly.g:4320:1: rule__Reference__Group__8__Impl : ( ( rule__Reference__OrderedAssignment_8 )? ) ;
    public final void rule__Reference__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4324:1: ( ( ( rule__Reference__OrderedAssignment_8 )? ) )
            // InternalModel2Blockly.g:4325:1: ( ( rule__Reference__OrderedAssignment_8 )? )
            {
            // InternalModel2Blockly.g:4325:1: ( ( rule__Reference__OrderedAssignment_8 )? )
            // InternalModel2Blockly.g:4326:2: ( rule__Reference__OrderedAssignment_8 )?
            {
             before(grammarAccess.getReferenceAccess().getOrderedAssignment_8()); 
            // InternalModel2Blockly.g:4327:2: ( rule__Reference__OrderedAssignment_8 )?
            int alt60=2;
            int LA60_0 = input.LA(1);

            if ( (LA60_0==96) ) {
                alt60=1;
            }
            switch (alt60) {
                case 1 :
                    // InternalModel2Blockly.g:4327:3: rule__Reference__OrderedAssignment_8
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__OrderedAssignment_8();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getOrderedAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__8__Impl"


    // $ANTLR start "rule__Reference__Group__9"
    // InternalModel2Blockly.g:4335:1: rule__Reference__Group__9 : rule__Reference__Group__9__Impl rule__Reference__Group__10 ;
    public final void rule__Reference__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4339:1: ( rule__Reference__Group__9__Impl rule__Reference__Group__10 )
            // InternalModel2Blockly.g:4340:2: rule__Reference__Group__9__Impl rule__Reference__Group__10
            {
            pushFollow(FOLLOW_27);
            rule__Reference__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__9"


    // $ANTLR start "rule__Reference__Group__9__Impl"
    // InternalModel2Blockly.g:4347:1: rule__Reference__Group__9__Impl : ( ( rule__Reference__UnorderedAssignment_9 )? ) ;
    public final void rule__Reference__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4351:1: ( ( ( rule__Reference__UnorderedAssignment_9 )? ) )
            // InternalModel2Blockly.g:4352:1: ( ( rule__Reference__UnorderedAssignment_9 )? )
            {
            // InternalModel2Blockly.g:4352:1: ( ( rule__Reference__UnorderedAssignment_9 )? )
            // InternalModel2Blockly.g:4353:2: ( rule__Reference__UnorderedAssignment_9 )?
            {
             before(grammarAccess.getReferenceAccess().getUnorderedAssignment_9()); 
            // InternalModel2Blockly.g:4354:2: ( rule__Reference__UnorderedAssignment_9 )?
            int alt61=2;
            int LA61_0 = input.LA(1);

            if ( (LA61_0==97) ) {
                alt61=1;
            }
            switch (alt61) {
                case 1 :
                    // InternalModel2Blockly.g:4354:3: rule__Reference__UnorderedAssignment_9
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__UnorderedAssignment_9();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getUnorderedAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__9__Impl"


    // $ANTLR start "rule__Reference__Group__10"
    // InternalModel2Blockly.g:4362:1: rule__Reference__Group__10 : rule__Reference__Group__10__Impl ;
    public final void rule__Reference__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4366:1: ( rule__Reference__Group__10__Impl )
            // InternalModel2Blockly.g:4367:2: rule__Reference__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Reference__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__10"


    // $ANTLR start "rule__Reference__Group__10__Impl"
    // InternalModel2Blockly.g:4373:1: rule__Reference__Group__10__Impl : ( ( rule__Reference__UiAssignment_10 )? ) ;
    public final void rule__Reference__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4377:1: ( ( ( rule__Reference__UiAssignment_10 )? ) )
            // InternalModel2Blockly.g:4378:1: ( ( rule__Reference__UiAssignment_10 )? )
            {
            // InternalModel2Blockly.g:4378:1: ( ( rule__Reference__UiAssignment_10 )? )
            // InternalModel2Blockly.g:4379:2: ( rule__Reference__UiAssignment_10 )?
            {
             before(grammarAccess.getReferenceAccess().getUiAssignment_10()); 
            // InternalModel2Blockly.g:4380:2: ( rule__Reference__UiAssignment_10 )?
            int alt62=2;
            int LA62_0 = input.LA(1);

            if ( ((LA62_0>=71 && LA62_0<=78)||(LA62_0>=98 && LA62_0<=99)) ) {
                alt62=1;
            }
            switch (alt62) {
                case 1 :
                    // InternalModel2Blockly.g:4380:3: rule__Reference__UiAssignment_10
                    {
                    pushFollow(FOLLOW_2);
                    rule__Reference__UiAssignment_10();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getReferenceAccess().getUiAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group__10__Impl"


    // $ANTLR start "rule__Reference__Group_4__0"
    // InternalModel2Blockly.g:4389:1: rule__Reference__Group_4__0 : rule__Reference__Group_4__0__Impl rule__Reference__Group_4__1 ;
    public final void rule__Reference__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4393:1: ( rule__Reference__Group_4__0__Impl rule__Reference__Group_4__1 )
            // InternalModel2Blockly.g:4394:2: rule__Reference__Group_4__0__Impl rule__Reference__Group_4__1
            {
            pushFollow(FOLLOW_4);
            rule__Reference__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Reference__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group_4__0"


    // $ANTLR start "rule__Reference__Group_4__0__Impl"
    // InternalModel2Blockly.g:4401:1: rule__Reference__Group_4__0__Impl : ( 'opposite' ) ;
    public final void rule__Reference__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4405:1: ( ( 'opposite' ) )
            // InternalModel2Blockly.g:4406:1: ( 'opposite' )
            {
            // InternalModel2Blockly.g:4406:1: ( 'opposite' )
            // InternalModel2Blockly.g:4407:2: 'opposite'
            {
             before(grammarAccess.getReferenceAccess().getOppositeKeyword_4_0()); 
            match(input,68,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getOppositeKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group_4__0__Impl"


    // $ANTLR start "rule__Reference__Group_4__1"
    // InternalModel2Blockly.g:4416:1: rule__Reference__Group_4__1 : rule__Reference__Group_4__1__Impl ;
    public final void rule__Reference__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4420:1: ( rule__Reference__Group_4__1__Impl )
            // InternalModel2Blockly.g:4421:2: rule__Reference__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Reference__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group_4__1"


    // $ANTLR start "rule__Reference__Group_4__1__Impl"
    // InternalModel2Blockly.g:4427:1: rule__Reference__Group_4__1__Impl : ( ( rule__Reference__OppositeNameAssignment_4_1 ) ) ;
    public final void rule__Reference__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4431:1: ( ( ( rule__Reference__OppositeNameAssignment_4_1 ) ) )
            // InternalModel2Blockly.g:4432:1: ( ( rule__Reference__OppositeNameAssignment_4_1 ) )
            {
            // InternalModel2Blockly.g:4432:1: ( ( rule__Reference__OppositeNameAssignment_4_1 ) )
            // InternalModel2Blockly.g:4433:2: ( rule__Reference__OppositeNameAssignment_4_1 )
            {
             before(grammarAccess.getReferenceAccess().getOppositeNameAssignment_4_1()); 
            // InternalModel2Blockly.g:4434:2: ( rule__Reference__OppositeNameAssignment_4_1 )
            // InternalModel2Blockly.g:4434:3: rule__Reference__OppositeNameAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Reference__OppositeNameAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getReferenceAccess().getOppositeNameAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__Group_4__1__Impl"


    // $ANTLR start "rule__ValueInput__Group__0"
    // InternalModel2Blockly.g:4443:1: rule__ValueInput__Group__0 : rule__ValueInput__Group__0__Impl rule__ValueInput__Group__1 ;
    public final void rule__ValueInput__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4447:1: ( rule__ValueInput__Group__0__Impl rule__ValueInput__Group__1 )
            // InternalModel2Blockly.g:4448:2: rule__ValueInput__Group__0__Impl rule__ValueInput__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__ValueInput__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__0"


    // $ANTLR start "rule__ValueInput__Group__0__Impl"
    // InternalModel2Blockly.g:4455:1: rule__ValueInput__Group__0__Impl : ( 'value' ) ;
    public final void rule__ValueInput__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4459:1: ( ( 'value' ) )
            // InternalModel2Blockly.g:4460:1: ( 'value' )
            {
            // InternalModel2Blockly.g:4460:1: ( 'value' )
            // InternalModel2Blockly.g:4461:2: 'value'
            {
             before(grammarAccess.getValueInputAccess().getValueKeyword_0()); 
            match(input,69,FOLLOW_2); 
             after(grammarAccess.getValueInputAccess().getValueKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__0__Impl"


    // $ANTLR start "rule__ValueInput__Group__1"
    // InternalModel2Blockly.g:4470:1: rule__ValueInput__Group__1 : rule__ValueInput__Group__1__Impl rule__ValueInput__Group__2 ;
    public final void rule__ValueInput__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4474:1: ( rule__ValueInput__Group__1__Impl rule__ValueInput__Group__2 )
            // InternalModel2Blockly.g:4475:2: rule__ValueInput__Group__1__Impl rule__ValueInput__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__ValueInput__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__1"


    // $ANTLR start "rule__ValueInput__Group__1__Impl"
    // InternalModel2Blockly.g:4482:1: rule__ValueInput__Group__1__Impl : ( ( rule__ValueInput__TypeAssignment_1 ) ) ;
    public final void rule__ValueInput__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4486:1: ( ( ( rule__ValueInput__TypeAssignment_1 ) ) )
            // InternalModel2Blockly.g:4487:1: ( ( rule__ValueInput__TypeAssignment_1 ) )
            {
            // InternalModel2Blockly.g:4487:1: ( ( rule__ValueInput__TypeAssignment_1 ) )
            // InternalModel2Blockly.g:4488:2: ( rule__ValueInput__TypeAssignment_1 )
            {
             before(grammarAccess.getValueInputAccess().getTypeAssignment_1()); 
            // InternalModel2Blockly.g:4489:2: ( rule__ValueInput__TypeAssignment_1 )
            // InternalModel2Blockly.g:4489:3: rule__ValueInput__TypeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__TypeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getValueInputAccess().getTypeAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__1__Impl"


    // $ANTLR start "rule__ValueInput__Group__2"
    // InternalModel2Blockly.g:4497:1: rule__ValueInput__Group__2 : rule__ValueInput__Group__2__Impl rule__ValueInput__Group__3 ;
    public final void rule__ValueInput__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4501:1: ( rule__ValueInput__Group__2__Impl rule__ValueInput__Group__3 )
            // InternalModel2Blockly.g:4502:2: rule__ValueInput__Group__2__Impl rule__ValueInput__Group__3
            {
            pushFollow(FOLLOW_28);
            rule__ValueInput__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__2"


    // $ANTLR start "rule__ValueInput__Group__2__Impl"
    // InternalModel2Blockly.g:4509:1: rule__ValueInput__Group__2__Impl : ( ( rule__ValueInput__NameAssignment_2 ) ) ;
    public final void rule__ValueInput__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4513:1: ( ( ( rule__ValueInput__NameAssignment_2 ) ) )
            // InternalModel2Blockly.g:4514:1: ( ( rule__ValueInput__NameAssignment_2 ) )
            {
            // InternalModel2Blockly.g:4514:1: ( ( rule__ValueInput__NameAssignment_2 ) )
            // InternalModel2Blockly.g:4515:2: ( rule__ValueInput__NameAssignment_2 )
            {
             before(grammarAccess.getValueInputAccess().getNameAssignment_2()); 
            // InternalModel2Blockly.g:4516:2: ( rule__ValueInput__NameAssignment_2 )
            // InternalModel2Blockly.g:4516:3: rule__ValueInput__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getValueInputAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__2__Impl"


    // $ANTLR start "rule__ValueInput__Group__3"
    // InternalModel2Blockly.g:4524:1: rule__ValueInput__Group__3 : rule__ValueInput__Group__3__Impl rule__ValueInput__Group__4 ;
    public final void rule__ValueInput__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4528:1: ( rule__ValueInput__Group__3__Impl rule__ValueInput__Group__4 )
            // InternalModel2Blockly.g:4529:2: rule__ValueInput__Group__3__Impl rule__ValueInput__Group__4
            {
            pushFollow(FOLLOW_28);
            rule__ValueInput__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__3"


    // $ANTLR start "rule__ValueInput__Group__3__Impl"
    // InternalModel2Blockly.g:4536:1: rule__ValueInput__Group__3__Impl : ( ( rule__ValueInput__Group_3__0 )? ) ;
    public final void rule__ValueInput__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4540:1: ( ( ( rule__ValueInput__Group_3__0 )? ) )
            // InternalModel2Blockly.g:4541:1: ( ( rule__ValueInput__Group_3__0 )? )
            {
            // InternalModel2Blockly.g:4541:1: ( ( rule__ValueInput__Group_3__0 )? )
            // InternalModel2Blockly.g:4542:2: ( rule__ValueInput__Group_3__0 )?
            {
             before(grammarAccess.getValueInputAccess().getGroup_3()); 
            // InternalModel2Blockly.g:4543:2: ( rule__ValueInput__Group_3__0 )?
            int alt63=2;
            int LA63_0 = input.LA(1);

            if ( (LA63_0==70) ) {
                alt63=1;
            }
            switch (alt63) {
                case 1 :
                    // InternalModel2Blockly.g:4543:3: rule__ValueInput__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ValueInput__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getValueInputAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__3__Impl"


    // $ANTLR start "rule__ValueInput__Group__4"
    // InternalModel2Blockly.g:4551:1: rule__ValueInput__Group__4 : rule__ValueInput__Group__4__Impl ;
    public final void rule__ValueInput__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4555:1: ( rule__ValueInput__Group__4__Impl )
            // InternalModel2Blockly.g:4556:2: rule__ValueInput__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__4"


    // $ANTLR start "rule__ValueInput__Group__4__Impl"
    // InternalModel2Blockly.g:4562:1: rule__ValueInput__Group__4__Impl : ( ( rule__ValueInput__UiAssignment_4 )? ) ;
    public final void rule__ValueInput__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4566:1: ( ( ( rule__ValueInput__UiAssignment_4 )? ) )
            // InternalModel2Blockly.g:4567:1: ( ( rule__ValueInput__UiAssignment_4 )? )
            {
            // InternalModel2Blockly.g:4567:1: ( ( rule__ValueInput__UiAssignment_4 )? )
            // InternalModel2Blockly.g:4568:2: ( rule__ValueInput__UiAssignment_4 )?
            {
             before(grammarAccess.getValueInputAccess().getUiAssignment_4()); 
            // InternalModel2Blockly.g:4569:2: ( rule__ValueInput__UiAssignment_4 )?
            int alt64=2;
            int LA64_0 = input.LA(1);

            if ( ((LA64_0>=71 && LA64_0<=78)||(LA64_0>=98 && LA64_0<=99)) ) {
                alt64=1;
            }
            switch (alt64) {
                case 1 :
                    // InternalModel2Blockly.g:4569:3: rule__ValueInput__UiAssignment_4
                    {
                    pushFollow(FOLLOW_2);
                    rule__ValueInput__UiAssignment_4();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getValueInputAccess().getUiAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group__4__Impl"


    // $ANTLR start "rule__ValueInput__Group_3__0"
    // InternalModel2Blockly.g:4578:1: rule__ValueInput__Group_3__0 : rule__ValueInput__Group_3__0__Impl rule__ValueInput__Group_3__1 ;
    public final void rule__ValueInput__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4582:1: ( rule__ValueInput__Group_3__0__Impl rule__ValueInput__Group_3__1 )
            // InternalModel2Blockly.g:4583:2: rule__ValueInput__Group_3__0__Impl rule__ValueInput__Group_3__1
            {
            pushFollow(FOLLOW_4);
            rule__ValueInput__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueInput__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group_3__0"


    // $ANTLR start "rule__ValueInput__Group_3__0__Impl"
    // InternalModel2Blockly.g:4590:1: rule__ValueInput__Group_3__0__Impl : ( 'shadow' ) ;
    public final void rule__ValueInput__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4594:1: ( ( 'shadow' ) )
            // InternalModel2Blockly.g:4595:1: ( 'shadow' )
            {
            // InternalModel2Blockly.g:4595:1: ( 'shadow' )
            // InternalModel2Blockly.g:4596:2: 'shadow'
            {
             before(grammarAccess.getValueInputAccess().getShadowKeyword_3_0()); 
            match(input,70,FOLLOW_2); 
             after(grammarAccess.getValueInputAccess().getShadowKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group_3__0__Impl"


    // $ANTLR start "rule__ValueInput__Group_3__1"
    // InternalModel2Blockly.g:4605:1: rule__ValueInput__Group_3__1 : rule__ValueInput__Group_3__1__Impl ;
    public final void rule__ValueInput__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4609:1: ( rule__ValueInput__Group_3__1__Impl )
            // InternalModel2Blockly.g:4610:2: rule__ValueInput__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group_3__1"


    // $ANTLR start "rule__ValueInput__Group_3__1__Impl"
    // InternalModel2Blockly.g:4616:1: rule__ValueInput__Group_3__1__Impl : ( ( rule__ValueInput__ShadowTypeAssignment_3_1 ) ) ;
    public final void rule__ValueInput__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4620:1: ( ( ( rule__ValueInput__ShadowTypeAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:4621:1: ( ( rule__ValueInput__ShadowTypeAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:4621:1: ( ( rule__ValueInput__ShadowTypeAssignment_3_1 ) )
            // InternalModel2Blockly.g:4622:2: ( rule__ValueInput__ShadowTypeAssignment_3_1 )
            {
             before(grammarAccess.getValueInputAccess().getShadowTypeAssignment_3_1()); 
            // InternalModel2Blockly.g:4623:2: ( rule__ValueInput__ShadowTypeAssignment_3_1 )
            // InternalModel2Blockly.g:4623:3: rule__ValueInput__ShadowTypeAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__ValueInput__ShadowTypeAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getValueInputAccess().getShadowTypeAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__Group_3__1__Impl"


    // $ANTLR start "rule__Cardinality__Group__0"
    // InternalModel2Blockly.g:4632:1: rule__Cardinality__Group__0 : rule__Cardinality__Group__0__Impl rule__Cardinality__Group__1 ;
    public final void rule__Cardinality__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4636:1: ( rule__Cardinality__Group__0__Impl rule__Cardinality__Group__1 )
            // InternalModel2Blockly.g:4637:2: rule__Cardinality__Group__0__Impl rule__Cardinality__Group__1
            {
            pushFollow(FOLLOW_23);
            rule__Cardinality__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__0"


    // $ANTLR start "rule__Cardinality__Group__0__Impl"
    // InternalModel2Blockly.g:4644:1: rule__Cardinality__Group__0__Impl : ( '[' ) ;
    public final void rule__Cardinality__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4648:1: ( ( '[' ) )
            // InternalModel2Blockly.g:4649:1: ( '[' )
            {
            // InternalModel2Blockly.g:4649:1: ( '[' )
            // InternalModel2Blockly.g:4650:2: '['
            {
             before(grammarAccess.getCardinalityAccess().getLeftSquareBracketKeyword_0()); 
            match(input,64,FOLLOW_2); 
             after(grammarAccess.getCardinalityAccess().getLeftSquareBracketKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__0__Impl"


    // $ANTLR start "rule__Cardinality__Group__1"
    // InternalModel2Blockly.g:4659:1: rule__Cardinality__Group__1 : rule__Cardinality__Group__1__Impl rule__Cardinality__Group__2 ;
    public final void rule__Cardinality__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4663:1: ( rule__Cardinality__Group__1__Impl rule__Cardinality__Group__2 )
            // InternalModel2Blockly.g:4664:2: rule__Cardinality__Group__1__Impl rule__Cardinality__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__Cardinality__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__1"


    // $ANTLR start "rule__Cardinality__Group__1__Impl"
    // InternalModel2Blockly.g:4671:1: rule__Cardinality__Group__1__Impl : ( ( rule__Cardinality__LowerAssignment_1 ) ) ;
    public final void rule__Cardinality__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4675:1: ( ( ( rule__Cardinality__LowerAssignment_1 ) ) )
            // InternalModel2Blockly.g:4676:1: ( ( rule__Cardinality__LowerAssignment_1 ) )
            {
            // InternalModel2Blockly.g:4676:1: ( ( rule__Cardinality__LowerAssignment_1 ) )
            // InternalModel2Blockly.g:4677:2: ( rule__Cardinality__LowerAssignment_1 )
            {
             before(grammarAccess.getCardinalityAccess().getLowerAssignment_1()); 
            // InternalModel2Blockly.g:4678:2: ( rule__Cardinality__LowerAssignment_1 )
            // InternalModel2Blockly.g:4678:3: rule__Cardinality__LowerAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Cardinality__LowerAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCardinalityAccess().getLowerAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__1__Impl"


    // $ANTLR start "rule__Cardinality__Group__2"
    // InternalModel2Blockly.g:4686:1: rule__Cardinality__Group__2 : rule__Cardinality__Group__2__Impl rule__Cardinality__Group__3 ;
    public final void rule__Cardinality__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4690:1: ( rule__Cardinality__Group__2__Impl rule__Cardinality__Group__3 )
            // InternalModel2Blockly.g:4691:2: rule__Cardinality__Group__2__Impl rule__Cardinality__Group__3
            {
            pushFollow(FOLLOW_23);
            rule__Cardinality__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__2"


    // $ANTLR start "rule__Cardinality__Group__2__Impl"
    // InternalModel2Blockly.g:4698:1: rule__Cardinality__Group__2__Impl : ( '..' ) ;
    public final void rule__Cardinality__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4702:1: ( ( '..' ) )
            // InternalModel2Blockly.g:4703:1: ( '..' )
            {
            // InternalModel2Blockly.g:4703:1: ( '..' )
            // InternalModel2Blockly.g:4704:2: '..'
            {
             before(grammarAccess.getCardinalityAccess().getFullStopFullStopKeyword_2()); 
            match(input,65,FOLLOW_2); 
             after(grammarAccess.getCardinalityAccess().getFullStopFullStopKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__2__Impl"


    // $ANTLR start "rule__Cardinality__Group__3"
    // InternalModel2Blockly.g:4713:1: rule__Cardinality__Group__3 : rule__Cardinality__Group__3__Impl rule__Cardinality__Group__4 ;
    public final void rule__Cardinality__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4717:1: ( rule__Cardinality__Group__3__Impl rule__Cardinality__Group__4 )
            // InternalModel2Blockly.g:4718:2: rule__Cardinality__Group__3__Impl rule__Cardinality__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__Cardinality__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__3"


    // $ANTLR start "rule__Cardinality__Group__3__Impl"
    // InternalModel2Blockly.g:4725:1: rule__Cardinality__Group__3__Impl : ( ( rule__Cardinality__UpperAssignment_3 ) ) ;
    public final void rule__Cardinality__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4729:1: ( ( ( rule__Cardinality__UpperAssignment_3 ) ) )
            // InternalModel2Blockly.g:4730:1: ( ( rule__Cardinality__UpperAssignment_3 ) )
            {
            // InternalModel2Blockly.g:4730:1: ( ( rule__Cardinality__UpperAssignment_3 ) )
            // InternalModel2Blockly.g:4731:2: ( rule__Cardinality__UpperAssignment_3 )
            {
             before(grammarAccess.getCardinalityAccess().getUpperAssignment_3()); 
            // InternalModel2Blockly.g:4732:2: ( rule__Cardinality__UpperAssignment_3 )
            // InternalModel2Blockly.g:4732:3: rule__Cardinality__UpperAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Cardinality__UpperAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getCardinalityAccess().getUpperAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__3__Impl"


    // $ANTLR start "rule__Cardinality__Group__4"
    // InternalModel2Blockly.g:4740:1: rule__Cardinality__Group__4 : rule__Cardinality__Group__4__Impl ;
    public final void rule__Cardinality__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4744:1: ( rule__Cardinality__Group__4__Impl )
            // InternalModel2Blockly.g:4745:2: rule__Cardinality__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Cardinality__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__4"


    // $ANTLR start "rule__Cardinality__Group__4__Impl"
    // InternalModel2Blockly.g:4751:1: rule__Cardinality__Group__4__Impl : ( ']' ) ;
    public final void rule__Cardinality__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4755:1: ( ( ']' ) )
            // InternalModel2Blockly.g:4756:1: ( ']' )
            {
            // InternalModel2Blockly.g:4756:1: ( ']' )
            // InternalModel2Blockly.g:4757:2: ']'
            {
             before(grammarAccess.getCardinalityAccess().getRightSquareBracketKeyword_4()); 
            match(input,66,FOLLOW_2); 
             after(grammarAccess.getCardinalityAccess().getRightSquareBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__Group__4__Impl"


    // $ANTLR start "rule__UiOptions__Group_0__0"
    // InternalModel2Blockly.g:4767:1: rule__UiOptions__Group_0__0 : rule__UiOptions__Group_0__0__Impl rule__UiOptions__Group_0__1 ;
    public final void rule__UiOptions__Group_0__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4771:1: ( rule__UiOptions__Group_0__0__Impl rule__UiOptions__Group_0__1 )
            // InternalModel2Blockly.g:4772:2: rule__UiOptions__Group_0__0__Impl rule__UiOptions__Group_0__1
            {
            pushFollow(FOLLOW_29);
            rule__UiOptions__Group_0__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_0__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_0__0"


    // $ANTLR start "rule__UiOptions__Group_0__0__Impl"
    // InternalModel2Blockly.g:4779:1: rule__UiOptions__Group_0__0__Impl : ( 'widget' ) ;
    public final void rule__UiOptions__Group_0__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4783:1: ( ( 'widget' ) )
            // InternalModel2Blockly.g:4784:1: ( 'widget' )
            {
            // InternalModel2Blockly.g:4784:1: ( 'widget' )
            // InternalModel2Blockly.g:4785:2: 'widget'
            {
             before(grammarAccess.getUiOptionsAccess().getWidgetKeyword_0_0()); 
            match(input,71,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getWidgetKeyword_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_0__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_0__1"
    // InternalModel2Blockly.g:4794:1: rule__UiOptions__Group_0__1 : rule__UiOptions__Group_0__1__Impl ;
    public final void rule__UiOptions__Group_0__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4798:1: ( rule__UiOptions__Group_0__1__Impl )
            // InternalModel2Blockly.g:4799:2: rule__UiOptions__Group_0__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_0__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_0__1"


    // $ANTLR start "rule__UiOptions__Group_0__1__Impl"
    // InternalModel2Blockly.g:4805:1: rule__UiOptions__Group_0__1__Impl : ( ( rule__UiOptions__WidgetAssignment_0_1 ) ) ;
    public final void rule__UiOptions__Group_0__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4809:1: ( ( ( rule__UiOptions__WidgetAssignment_0_1 ) ) )
            // InternalModel2Blockly.g:4810:1: ( ( rule__UiOptions__WidgetAssignment_0_1 ) )
            {
            // InternalModel2Blockly.g:4810:1: ( ( rule__UiOptions__WidgetAssignment_0_1 ) )
            // InternalModel2Blockly.g:4811:2: ( rule__UiOptions__WidgetAssignment_0_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getWidgetAssignment_0_1()); 
            // InternalModel2Blockly.g:4812:2: ( rule__UiOptions__WidgetAssignment_0_1 )
            // InternalModel2Blockly.g:4812:3: rule__UiOptions__WidgetAssignment_0_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__WidgetAssignment_0_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getWidgetAssignment_0_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_0__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_1__0"
    // InternalModel2Blockly.g:4821:1: rule__UiOptions__Group_1__0 : rule__UiOptions__Group_1__0__Impl rule__UiOptions__Group_1__1 ;
    public final void rule__UiOptions__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4825:1: ( rule__UiOptions__Group_1__0__Impl rule__UiOptions__Group_1__1 )
            // InternalModel2Blockly.g:4826:2: rule__UiOptions__Group_1__0__Impl rule__UiOptions__Group_1__1
            {
            pushFollow(FOLLOW_10);
            rule__UiOptions__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_1__0"


    // $ANTLR start "rule__UiOptions__Group_1__0__Impl"
    // InternalModel2Blockly.g:4833:1: rule__UiOptions__Group_1__0__Impl : ( 'uiLabel' ) ;
    public final void rule__UiOptions__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4837:1: ( ( 'uiLabel' ) )
            // InternalModel2Blockly.g:4838:1: ( 'uiLabel' )
            {
            // InternalModel2Blockly.g:4838:1: ( 'uiLabel' )
            // InternalModel2Blockly.g:4839:2: 'uiLabel'
            {
             before(grammarAccess.getUiOptionsAccess().getUiLabelKeyword_1_0()); 
            match(input,72,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getUiLabelKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_1__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_1__1"
    // InternalModel2Blockly.g:4848:1: rule__UiOptions__Group_1__1 : rule__UiOptions__Group_1__1__Impl ;
    public final void rule__UiOptions__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4852:1: ( rule__UiOptions__Group_1__1__Impl )
            // InternalModel2Blockly.g:4853:2: rule__UiOptions__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_1__1"


    // $ANTLR start "rule__UiOptions__Group_1__1__Impl"
    // InternalModel2Blockly.g:4859:1: rule__UiOptions__Group_1__1__Impl : ( ( rule__UiOptions__UiLabelAssignment_1_1 ) ) ;
    public final void rule__UiOptions__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4863:1: ( ( ( rule__UiOptions__UiLabelAssignment_1_1 ) ) )
            // InternalModel2Blockly.g:4864:1: ( ( rule__UiOptions__UiLabelAssignment_1_1 ) )
            {
            // InternalModel2Blockly.g:4864:1: ( ( rule__UiOptions__UiLabelAssignment_1_1 ) )
            // InternalModel2Blockly.g:4865:2: ( rule__UiOptions__UiLabelAssignment_1_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getUiLabelAssignment_1_1()); 
            // InternalModel2Blockly.g:4866:2: ( rule__UiOptions__UiLabelAssignment_1_1 )
            // InternalModel2Blockly.g:4866:3: rule__UiOptions__UiLabelAssignment_1_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__UiLabelAssignment_1_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getUiLabelAssignment_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_1__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_2__0"
    // InternalModel2Blockly.g:4875:1: rule__UiOptions__Group_2__0 : rule__UiOptions__Group_2__0__Impl rule__UiOptions__Group_2__1 ;
    public final void rule__UiOptions__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4879:1: ( rule__UiOptions__Group_2__0__Impl rule__UiOptions__Group_2__1 )
            // InternalModel2Blockly.g:4880:2: rule__UiOptions__Group_2__0__Impl rule__UiOptions__Group_2__1
            {
            pushFollow(FOLLOW_10);
            rule__UiOptions__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_2__0"


    // $ANTLR start "rule__UiOptions__Group_2__0__Impl"
    // InternalModel2Blockly.g:4887:1: rule__UiOptions__Group_2__0__Impl : ( 'help' ) ;
    public final void rule__UiOptions__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4891:1: ( ( 'help' ) )
            // InternalModel2Blockly.g:4892:1: ( 'help' )
            {
            // InternalModel2Blockly.g:4892:1: ( 'help' )
            // InternalModel2Blockly.g:4893:2: 'help'
            {
             before(grammarAccess.getUiOptionsAccess().getHelpKeyword_2_0()); 
            match(input,73,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getHelpKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_2__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_2__1"
    // InternalModel2Blockly.g:4902:1: rule__UiOptions__Group_2__1 : rule__UiOptions__Group_2__1__Impl ;
    public final void rule__UiOptions__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4906:1: ( rule__UiOptions__Group_2__1__Impl )
            // InternalModel2Blockly.g:4907:2: rule__UiOptions__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_2__1"


    // $ANTLR start "rule__UiOptions__Group_2__1__Impl"
    // InternalModel2Blockly.g:4913:1: rule__UiOptions__Group_2__1__Impl : ( ( rule__UiOptions__HelpAssignment_2_1 ) ) ;
    public final void rule__UiOptions__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4917:1: ( ( ( rule__UiOptions__HelpAssignment_2_1 ) ) )
            // InternalModel2Blockly.g:4918:1: ( ( rule__UiOptions__HelpAssignment_2_1 ) )
            {
            // InternalModel2Blockly.g:4918:1: ( ( rule__UiOptions__HelpAssignment_2_1 ) )
            // InternalModel2Blockly.g:4919:2: ( rule__UiOptions__HelpAssignment_2_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getHelpAssignment_2_1()); 
            // InternalModel2Blockly.g:4920:2: ( rule__UiOptions__HelpAssignment_2_1 )
            // InternalModel2Blockly.g:4920:3: rule__UiOptions__HelpAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__HelpAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getHelpAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_2__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_3__0"
    // InternalModel2Blockly.g:4929:1: rule__UiOptions__Group_3__0 : rule__UiOptions__Group_3__0__Impl rule__UiOptions__Group_3__1 ;
    public final void rule__UiOptions__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4933:1: ( rule__UiOptions__Group_3__0__Impl rule__UiOptions__Group_3__1 )
            // InternalModel2Blockly.g:4934:2: rule__UiOptions__Group_3__0__Impl rule__UiOptions__Group_3__1
            {
            pushFollow(FOLLOW_10);
            rule__UiOptions__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_3__0"


    // $ANTLR start "rule__UiOptions__Group_3__0__Impl"
    // InternalModel2Blockly.g:4941:1: rule__UiOptions__Group_3__0__Impl : ( 'placeholder' ) ;
    public final void rule__UiOptions__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4945:1: ( ( 'placeholder' ) )
            // InternalModel2Blockly.g:4946:1: ( 'placeholder' )
            {
            // InternalModel2Blockly.g:4946:1: ( 'placeholder' )
            // InternalModel2Blockly.g:4947:2: 'placeholder'
            {
             before(grammarAccess.getUiOptionsAccess().getPlaceholderKeyword_3_0()); 
            match(input,74,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getPlaceholderKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_3__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_3__1"
    // InternalModel2Blockly.g:4956:1: rule__UiOptions__Group_3__1 : rule__UiOptions__Group_3__1__Impl ;
    public final void rule__UiOptions__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4960:1: ( rule__UiOptions__Group_3__1__Impl )
            // InternalModel2Blockly.g:4961:2: rule__UiOptions__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_3__1"


    // $ANTLR start "rule__UiOptions__Group_3__1__Impl"
    // InternalModel2Blockly.g:4967:1: rule__UiOptions__Group_3__1__Impl : ( ( rule__UiOptions__PlaceholderAssignment_3_1 ) ) ;
    public final void rule__UiOptions__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4971:1: ( ( ( rule__UiOptions__PlaceholderAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:4972:1: ( ( rule__UiOptions__PlaceholderAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:4972:1: ( ( rule__UiOptions__PlaceholderAssignment_3_1 ) )
            // InternalModel2Blockly.g:4973:2: ( rule__UiOptions__PlaceholderAssignment_3_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getPlaceholderAssignment_3_1()); 
            // InternalModel2Blockly.g:4974:2: ( rule__UiOptions__PlaceholderAssignment_3_1 )
            // InternalModel2Blockly.g:4974:3: rule__UiOptions__PlaceholderAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__PlaceholderAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getPlaceholderAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_3__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_4__0"
    // InternalModel2Blockly.g:4983:1: rule__UiOptions__Group_4__0 : rule__UiOptions__Group_4__0__Impl rule__UiOptions__Group_4__1 ;
    public final void rule__UiOptions__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4987:1: ( rule__UiOptions__Group_4__0__Impl rule__UiOptions__Group_4__1 )
            // InternalModel2Blockly.g:4988:2: rule__UiOptions__Group_4__0__Impl rule__UiOptions__Group_4__1
            {
            pushFollow(FOLLOW_10);
            rule__UiOptions__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_4__0"


    // $ANTLR start "rule__UiOptions__Group_4__0__Impl"
    // InternalModel2Blockly.g:4995:1: rule__UiOptions__Group_4__0__Impl : ( 'group' ) ;
    public final void rule__UiOptions__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:4999:1: ( ( 'group' ) )
            // InternalModel2Blockly.g:5000:1: ( 'group' )
            {
            // InternalModel2Blockly.g:5000:1: ( 'group' )
            // InternalModel2Blockly.g:5001:2: 'group'
            {
             before(grammarAccess.getUiOptionsAccess().getGroupKeyword_4_0()); 
            match(input,75,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getGroupKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_4__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_4__1"
    // InternalModel2Blockly.g:5010:1: rule__UiOptions__Group_4__1 : rule__UiOptions__Group_4__1__Impl ;
    public final void rule__UiOptions__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5014:1: ( rule__UiOptions__Group_4__1__Impl )
            // InternalModel2Blockly.g:5015:2: rule__UiOptions__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_4__1"


    // $ANTLR start "rule__UiOptions__Group_4__1__Impl"
    // InternalModel2Blockly.g:5021:1: rule__UiOptions__Group_4__1__Impl : ( ( rule__UiOptions__GroupAssignment_4_1 ) ) ;
    public final void rule__UiOptions__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5025:1: ( ( ( rule__UiOptions__GroupAssignment_4_1 ) ) )
            // InternalModel2Blockly.g:5026:1: ( ( rule__UiOptions__GroupAssignment_4_1 ) )
            {
            // InternalModel2Blockly.g:5026:1: ( ( rule__UiOptions__GroupAssignment_4_1 ) )
            // InternalModel2Blockly.g:5027:2: ( rule__UiOptions__GroupAssignment_4_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getGroupAssignment_4_1()); 
            // InternalModel2Blockly.g:5028:2: ( rule__UiOptions__GroupAssignment_4_1 )
            // InternalModel2Blockly.g:5028:3: rule__UiOptions__GroupAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__GroupAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getGroupAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_4__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_5__0"
    // InternalModel2Blockly.g:5037:1: rule__UiOptions__Group_5__0 : rule__UiOptions__Group_5__0__Impl rule__UiOptions__Group_5__1 ;
    public final void rule__UiOptions__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5041:1: ( rule__UiOptions__Group_5__0__Impl rule__UiOptions__Group_5__1 )
            // InternalModel2Blockly.g:5042:2: rule__UiOptions__Group_5__0__Impl rule__UiOptions__Group_5__1
            {
            pushFollow(FOLLOW_23);
            rule__UiOptions__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_5__0"


    // $ANTLR start "rule__UiOptions__Group_5__0__Impl"
    // InternalModel2Blockly.g:5049:1: rule__UiOptions__Group_5__0__Impl : ( 'order' ) ;
    public final void rule__UiOptions__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5053:1: ( ( 'order' ) )
            // InternalModel2Blockly.g:5054:1: ( 'order' )
            {
            // InternalModel2Blockly.g:5054:1: ( 'order' )
            // InternalModel2Blockly.g:5055:2: 'order'
            {
             before(grammarAccess.getUiOptionsAccess().getOrderKeyword_5_0()); 
            match(input,76,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getOrderKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_5__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_5__1"
    // InternalModel2Blockly.g:5064:1: rule__UiOptions__Group_5__1 : rule__UiOptions__Group_5__1__Impl ;
    public final void rule__UiOptions__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5068:1: ( rule__UiOptions__Group_5__1__Impl )
            // InternalModel2Blockly.g:5069:2: rule__UiOptions__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_5__1"


    // $ANTLR start "rule__UiOptions__Group_5__1__Impl"
    // InternalModel2Blockly.g:5075:1: rule__UiOptions__Group_5__1__Impl : ( ( rule__UiOptions__OrderAssignment_5_1 ) ) ;
    public final void rule__UiOptions__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5079:1: ( ( ( rule__UiOptions__OrderAssignment_5_1 ) ) )
            // InternalModel2Blockly.g:5080:1: ( ( rule__UiOptions__OrderAssignment_5_1 ) )
            {
            // InternalModel2Blockly.g:5080:1: ( ( rule__UiOptions__OrderAssignment_5_1 ) )
            // InternalModel2Blockly.g:5081:2: ( rule__UiOptions__OrderAssignment_5_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getOrderAssignment_5_1()); 
            // InternalModel2Blockly.g:5082:2: ( rule__UiOptions__OrderAssignment_5_1 )
            // InternalModel2Blockly.g:5082:3: rule__UiOptions__OrderAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__OrderAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getOrderAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_5__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_8__0"
    // InternalModel2Blockly.g:5091:1: rule__UiOptions__Group_8__0 : rule__UiOptions__Group_8__0__Impl rule__UiOptions__Group_8__1 ;
    public final void rule__UiOptions__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5095:1: ( rule__UiOptions__Group_8__0__Impl rule__UiOptions__Group_8__1 )
            // InternalModel2Blockly.g:5096:2: rule__UiOptions__Group_8__0__Impl rule__UiOptions__Group_8__1
            {
            pushFollow(FOLLOW_30);
            rule__UiOptions__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_8__0"


    // $ANTLR start "rule__UiOptions__Group_8__0__Impl"
    // InternalModel2Blockly.g:5103:1: rule__UiOptions__Group_8__0__Impl : ( 'variant' ) ;
    public final void rule__UiOptions__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5107:1: ( ( 'variant' ) )
            // InternalModel2Blockly.g:5108:1: ( 'variant' )
            {
            // InternalModel2Blockly.g:5108:1: ( 'variant' )
            // InternalModel2Blockly.g:5109:2: 'variant'
            {
             before(grammarAccess.getUiOptionsAccess().getVariantKeyword_8_0()); 
            match(input,77,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getVariantKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_8__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_8__1"
    // InternalModel2Blockly.g:5118:1: rule__UiOptions__Group_8__1 : rule__UiOptions__Group_8__1__Impl ;
    public final void rule__UiOptions__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5122:1: ( rule__UiOptions__Group_8__1__Impl )
            // InternalModel2Blockly.g:5123:2: rule__UiOptions__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_8__1"


    // $ANTLR start "rule__UiOptions__Group_8__1__Impl"
    // InternalModel2Blockly.g:5129:1: rule__UiOptions__Group_8__1__Impl : ( ( rule__UiOptions__VariantAssignment_8_1 ) ) ;
    public final void rule__UiOptions__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5133:1: ( ( ( rule__UiOptions__VariantAssignment_8_1 ) ) )
            // InternalModel2Blockly.g:5134:1: ( ( rule__UiOptions__VariantAssignment_8_1 ) )
            {
            // InternalModel2Blockly.g:5134:1: ( ( rule__UiOptions__VariantAssignment_8_1 ) )
            // InternalModel2Blockly.g:5135:2: ( rule__UiOptions__VariantAssignment_8_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getVariantAssignment_8_1()); 
            // InternalModel2Blockly.g:5136:2: ( rule__UiOptions__VariantAssignment_8_1 )
            // InternalModel2Blockly.g:5136:3: rule__UiOptions__VariantAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__VariantAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getVariantAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_8__1__Impl"


    // $ANTLR start "rule__UiOptions__Group_9__0"
    // InternalModel2Blockly.g:5145:1: rule__UiOptions__Group_9__0 : rule__UiOptions__Group_9__0__Impl rule__UiOptions__Group_9__1 ;
    public final void rule__UiOptions__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5149:1: ( rule__UiOptions__Group_9__0__Impl rule__UiOptions__Group_9__1 )
            // InternalModel2Blockly.g:5150:2: rule__UiOptions__Group_9__0__Impl rule__UiOptions__Group_9__1
            {
            pushFollow(FOLLOW_4);
            rule__UiOptions__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_9__0"


    // $ANTLR start "rule__UiOptions__Group_9__0__Impl"
    // InternalModel2Blockly.g:5157:1: rule__UiOptions__Group_9__0__Impl : ( 'referenceLabelField' ) ;
    public final void rule__UiOptions__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5161:1: ( ( 'referenceLabelField' ) )
            // InternalModel2Blockly.g:5162:1: ( 'referenceLabelField' )
            {
            // InternalModel2Blockly.g:5162:1: ( 'referenceLabelField' )
            // InternalModel2Blockly.g:5163:2: 'referenceLabelField'
            {
             before(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldKeyword_9_0()); 
            match(input,78,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_9__0__Impl"


    // $ANTLR start "rule__UiOptions__Group_9__1"
    // InternalModel2Blockly.g:5172:1: rule__UiOptions__Group_9__1 : rule__UiOptions__Group_9__1__Impl ;
    public final void rule__UiOptions__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5176:1: ( rule__UiOptions__Group_9__1__Impl )
            // InternalModel2Blockly.g:5177:2: rule__UiOptions__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_9__1"


    // $ANTLR start "rule__UiOptions__Group_9__1__Impl"
    // InternalModel2Blockly.g:5183:1: rule__UiOptions__Group_9__1__Impl : ( ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 ) ) ;
    public final void rule__UiOptions__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5187:1: ( ( ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 ) ) )
            // InternalModel2Blockly.g:5188:1: ( ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 ) )
            {
            // InternalModel2Blockly.g:5188:1: ( ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 ) )
            // InternalModel2Blockly.g:5189:2: ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 )
            {
             before(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldAssignment_9_1()); 
            // InternalModel2Blockly.g:5190:2: ( rule__UiOptions__ReferenceLabelFieldAssignment_9_1 )
            // InternalModel2Blockly.g:5190:3: rule__UiOptions__ReferenceLabelFieldAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__UiOptions__ReferenceLabelFieldAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__Group_9__1__Impl"


    // $ANTLR start "rule__EnumType__Group__0"
    // InternalModel2Blockly.g:5199:1: rule__EnumType__Group__0 : rule__EnumType__Group__0__Impl rule__EnumType__Group__1 ;
    public final void rule__EnumType__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5203:1: ( rule__EnumType__Group__0__Impl rule__EnumType__Group__1 )
            // InternalModel2Blockly.g:5204:2: rule__EnumType__Group__0__Impl rule__EnumType__Group__1
            {
            pushFollow(FOLLOW_31);
            rule__EnumType__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumType__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__0"


    // $ANTLR start "rule__EnumType__Group__0__Impl"
    // InternalModel2Blockly.g:5211:1: rule__EnumType__Group__0__Impl : ( 'enum' ) ;
    public final void rule__EnumType__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5215:1: ( ( 'enum' ) )
            // InternalModel2Blockly.g:5216:1: ( 'enum' )
            {
            // InternalModel2Blockly.g:5216:1: ( 'enum' )
            // InternalModel2Blockly.g:5217:2: 'enum'
            {
             before(grammarAccess.getEnumTypeAccess().getEnumKeyword_0()); 
            match(input,79,FOLLOW_2); 
             after(grammarAccess.getEnumTypeAccess().getEnumKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__0__Impl"


    // $ANTLR start "rule__EnumType__Group__1"
    // InternalModel2Blockly.g:5226:1: rule__EnumType__Group__1 : rule__EnumType__Group__1__Impl rule__EnumType__Group__2 ;
    public final void rule__EnumType__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5230:1: ( rule__EnumType__Group__1__Impl rule__EnumType__Group__2 )
            // InternalModel2Blockly.g:5231:2: rule__EnumType__Group__1__Impl rule__EnumType__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__EnumType__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumType__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__1"


    // $ANTLR start "rule__EnumType__Group__1__Impl"
    // InternalModel2Blockly.g:5238:1: rule__EnumType__Group__1__Impl : ( '{' ) ;
    public final void rule__EnumType__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5242:1: ( ( '{' ) )
            // InternalModel2Blockly.g:5243:1: ( '{' )
            {
            // InternalModel2Blockly.g:5243:1: ( '{' )
            // InternalModel2Blockly.g:5244:2: '{'
            {
             before(grammarAccess.getEnumTypeAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getEnumTypeAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__1__Impl"


    // $ANTLR start "rule__EnumType__Group__2"
    // InternalModel2Blockly.g:5253:1: rule__EnumType__Group__2 : rule__EnumType__Group__2__Impl rule__EnumType__Group__3 ;
    public final void rule__EnumType__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5257:1: ( rule__EnumType__Group__2__Impl rule__EnumType__Group__3 )
            // InternalModel2Blockly.g:5258:2: rule__EnumType__Group__2__Impl rule__EnumType__Group__3
            {
            pushFollow(FOLLOW_32);
            rule__EnumType__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumType__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__2"


    // $ANTLR start "rule__EnumType__Group__2__Impl"
    // InternalModel2Blockly.g:5265:1: rule__EnumType__Group__2__Impl : ( ( rule__EnumType__LiteralsAssignment_2 ) ) ;
    public final void rule__EnumType__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5269:1: ( ( ( rule__EnumType__LiteralsAssignment_2 ) ) )
            // InternalModel2Blockly.g:5270:1: ( ( rule__EnumType__LiteralsAssignment_2 ) )
            {
            // InternalModel2Blockly.g:5270:1: ( ( rule__EnumType__LiteralsAssignment_2 ) )
            // InternalModel2Blockly.g:5271:2: ( rule__EnumType__LiteralsAssignment_2 )
            {
             before(grammarAccess.getEnumTypeAccess().getLiteralsAssignment_2()); 
            // InternalModel2Blockly.g:5272:2: ( rule__EnumType__LiteralsAssignment_2 )
            // InternalModel2Blockly.g:5272:3: rule__EnumType__LiteralsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__EnumType__LiteralsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getEnumTypeAccess().getLiteralsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__2__Impl"


    // $ANTLR start "rule__EnumType__Group__3"
    // InternalModel2Blockly.g:5280:1: rule__EnumType__Group__3 : rule__EnumType__Group__3__Impl rule__EnumType__Group__4 ;
    public final void rule__EnumType__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5284:1: ( rule__EnumType__Group__3__Impl rule__EnumType__Group__4 )
            // InternalModel2Blockly.g:5285:2: rule__EnumType__Group__3__Impl rule__EnumType__Group__4
            {
            pushFollow(FOLLOW_32);
            rule__EnumType__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumType__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__3"


    // $ANTLR start "rule__EnumType__Group__3__Impl"
    // InternalModel2Blockly.g:5292:1: rule__EnumType__Group__3__Impl : ( ( rule__EnumType__Group_3__0 )* ) ;
    public final void rule__EnumType__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5296:1: ( ( ( rule__EnumType__Group_3__0 )* ) )
            // InternalModel2Blockly.g:5297:1: ( ( rule__EnumType__Group_3__0 )* )
            {
            // InternalModel2Blockly.g:5297:1: ( ( rule__EnumType__Group_3__0 )* )
            // InternalModel2Blockly.g:5298:2: ( rule__EnumType__Group_3__0 )*
            {
             before(grammarAccess.getEnumTypeAccess().getGroup_3()); 
            // InternalModel2Blockly.g:5299:2: ( rule__EnumType__Group_3__0 )*
            loop65:
            do {
                int alt65=2;
                int LA65_0 = input.LA(1);

                if ( (LA65_0==80) ) {
                    alt65=1;
                }


                switch (alt65) {
            	case 1 :
            	    // InternalModel2Blockly.g:5299:3: rule__EnumType__Group_3__0
            	    {
            	    pushFollow(FOLLOW_33);
            	    rule__EnumType__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop65;
                }
            } while (true);

             after(grammarAccess.getEnumTypeAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__3__Impl"


    // $ANTLR start "rule__EnumType__Group__4"
    // InternalModel2Blockly.g:5307:1: rule__EnumType__Group__4 : rule__EnumType__Group__4__Impl ;
    public final void rule__EnumType__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5311:1: ( rule__EnumType__Group__4__Impl )
            // InternalModel2Blockly.g:5312:2: rule__EnumType__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EnumType__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__4"


    // $ANTLR start "rule__EnumType__Group__4__Impl"
    // InternalModel2Blockly.g:5318:1: rule__EnumType__Group__4__Impl : ( '}' ) ;
    public final void rule__EnumType__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5322:1: ( ( '}' ) )
            // InternalModel2Blockly.g:5323:1: ( '}' )
            {
            // InternalModel2Blockly.g:5323:1: ( '}' )
            // InternalModel2Blockly.g:5324:2: '}'
            {
             before(grammarAccess.getEnumTypeAccess().getRightCurlyBracketKeyword_4()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getEnumTypeAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group__4__Impl"


    // $ANTLR start "rule__EnumType__Group_3__0"
    // InternalModel2Blockly.g:5334:1: rule__EnumType__Group_3__0 : rule__EnumType__Group_3__0__Impl rule__EnumType__Group_3__1 ;
    public final void rule__EnumType__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5338:1: ( rule__EnumType__Group_3__0__Impl rule__EnumType__Group_3__1 )
            // InternalModel2Blockly.g:5339:2: rule__EnumType__Group_3__0__Impl rule__EnumType__Group_3__1
            {
            pushFollow(FOLLOW_4);
            rule__EnumType__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumType__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group_3__0"


    // $ANTLR start "rule__EnumType__Group_3__0__Impl"
    // InternalModel2Blockly.g:5346:1: rule__EnumType__Group_3__0__Impl : ( ',' ) ;
    public final void rule__EnumType__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5350:1: ( ( ',' ) )
            // InternalModel2Blockly.g:5351:1: ( ',' )
            {
            // InternalModel2Blockly.g:5351:1: ( ',' )
            // InternalModel2Blockly.g:5352:2: ','
            {
             before(grammarAccess.getEnumTypeAccess().getCommaKeyword_3_0()); 
            match(input,80,FOLLOW_2); 
             after(grammarAccess.getEnumTypeAccess().getCommaKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group_3__0__Impl"


    // $ANTLR start "rule__EnumType__Group_3__1"
    // InternalModel2Blockly.g:5361:1: rule__EnumType__Group_3__1 : rule__EnumType__Group_3__1__Impl ;
    public final void rule__EnumType__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5365:1: ( rule__EnumType__Group_3__1__Impl )
            // InternalModel2Blockly.g:5366:2: rule__EnumType__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EnumType__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group_3__1"


    // $ANTLR start "rule__EnumType__Group_3__1__Impl"
    // InternalModel2Blockly.g:5372:1: rule__EnumType__Group_3__1__Impl : ( ( rule__EnumType__LiteralsAssignment_3_1 ) ) ;
    public final void rule__EnumType__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5376:1: ( ( ( rule__EnumType__LiteralsAssignment_3_1 ) ) )
            // InternalModel2Blockly.g:5377:1: ( ( rule__EnumType__LiteralsAssignment_3_1 ) )
            {
            // InternalModel2Blockly.g:5377:1: ( ( rule__EnumType__LiteralsAssignment_3_1 ) )
            // InternalModel2Blockly.g:5378:2: ( rule__EnumType__LiteralsAssignment_3_1 )
            {
             before(grammarAccess.getEnumTypeAccess().getLiteralsAssignment_3_1()); 
            // InternalModel2Blockly.g:5379:2: ( rule__EnumType__LiteralsAssignment_3_1 )
            // InternalModel2Blockly.g:5379:3: rule__EnumType__LiteralsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__EnumType__LiteralsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getEnumTypeAccess().getLiteralsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__Group_3__1__Impl"


    // $ANTLR start "rule__EnumLiteral__Group__0"
    // InternalModel2Blockly.g:5388:1: rule__EnumLiteral__Group__0 : rule__EnumLiteral__Group__0__Impl rule__EnumLiteral__Group__1 ;
    public final void rule__EnumLiteral__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5392:1: ( rule__EnumLiteral__Group__0__Impl rule__EnumLiteral__Group__1 )
            // InternalModel2Blockly.g:5393:2: rule__EnumLiteral__Group__0__Impl rule__EnumLiteral__Group__1
            {
            pushFollow(FOLLOW_34);
            rule__EnumLiteral__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumLiteral__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group__0"


    // $ANTLR start "rule__EnumLiteral__Group__0__Impl"
    // InternalModel2Blockly.g:5400:1: rule__EnumLiteral__Group__0__Impl : ( ( rule__EnumLiteral__NameAssignment_0 ) ) ;
    public final void rule__EnumLiteral__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5404:1: ( ( ( rule__EnumLiteral__NameAssignment_0 ) ) )
            // InternalModel2Blockly.g:5405:1: ( ( rule__EnumLiteral__NameAssignment_0 ) )
            {
            // InternalModel2Blockly.g:5405:1: ( ( rule__EnumLiteral__NameAssignment_0 ) )
            // InternalModel2Blockly.g:5406:2: ( rule__EnumLiteral__NameAssignment_0 )
            {
             before(grammarAccess.getEnumLiteralAccess().getNameAssignment_0()); 
            // InternalModel2Blockly.g:5407:2: ( rule__EnumLiteral__NameAssignment_0 )
            // InternalModel2Blockly.g:5407:3: rule__EnumLiteral__NameAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__EnumLiteral__NameAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getEnumLiteralAccess().getNameAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group__0__Impl"


    // $ANTLR start "rule__EnumLiteral__Group__1"
    // InternalModel2Blockly.g:5415:1: rule__EnumLiteral__Group__1 : rule__EnumLiteral__Group__1__Impl ;
    public final void rule__EnumLiteral__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5419:1: ( rule__EnumLiteral__Group__1__Impl )
            // InternalModel2Blockly.g:5420:2: rule__EnumLiteral__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EnumLiteral__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group__1"


    // $ANTLR start "rule__EnumLiteral__Group__1__Impl"
    // InternalModel2Blockly.g:5426:1: rule__EnumLiteral__Group__1__Impl : ( ( rule__EnumLiteral__Group_1__0 )? ) ;
    public final void rule__EnumLiteral__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5430:1: ( ( ( rule__EnumLiteral__Group_1__0 )? ) )
            // InternalModel2Blockly.g:5431:1: ( ( rule__EnumLiteral__Group_1__0 )? )
            {
            // InternalModel2Blockly.g:5431:1: ( ( rule__EnumLiteral__Group_1__0 )? )
            // InternalModel2Blockly.g:5432:2: ( rule__EnumLiteral__Group_1__0 )?
            {
             before(grammarAccess.getEnumLiteralAccess().getGroup_1()); 
            // InternalModel2Blockly.g:5433:2: ( rule__EnumLiteral__Group_1__0 )?
            int alt66=2;
            int LA66_0 = input.LA(1);

            if ( (LA66_0==81) ) {
                alt66=1;
            }
            switch (alt66) {
                case 1 :
                    // InternalModel2Blockly.g:5433:3: rule__EnumLiteral__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__EnumLiteral__Group_1__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEnumLiteralAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group__1__Impl"


    // $ANTLR start "rule__EnumLiteral__Group_1__0"
    // InternalModel2Blockly.g:5442:1: rule__EnumLiteral__Group_1__0 : rule__EnumLiteral__Group_1__0__Impl rule__EnumLiteral__Group_1__1 ;
    public final void rule__EnumLiteral__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5446:1: ( rule__EnumLiteral__Group_1__0__Impl rule__EnumLiteral__Group_1__1 )
            // InternalModel2Blockly.g:5447:2: rule__EnumLiteral__Group_1__0__Impl rule__EnumLiteral__Group_1__1
            {
            pushFollow(FOLLOW_10);
            rule__EnumLiteral__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EnumLiteral__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group_1__0"


    // $ANTLR start "rule__EnumLiteral__Group_1__0__Impl"
    // InternalModel2Blockly.g:5454:1: rule__EnumLiteral__Group_1__0__Impl : ( '=' ) ;
    public final void rule__EnumLiteral__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5458:1: ( ( '=' ) )
            // InternalModel2Blockly.g:5459:1: ( '=' )
            {
            // InternalModel2Blockly.g:5459:1: ( '=' )
            // InternalModel2Blockly.g:5460:2: '='
            {
             before(grammarAccess.getEnumLiteralAccess().getEqualsSignKeyword_1_0()); 
            match(input,81,FOLLOW_2); 
             after(grammarAccess.getEnumLiteralAccess().getEqualsSignKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group_1__0__Impl"


    // $ANTLR start "rule__EnumLiteral__Group_1__1"
    // InternalModel2Blockly.g:5469:1: rule__EnumLiteral__Group_1__1 : rule__EnumLiteral__Group_1__1__Impl ;
    public final void rule__EnumLiteral__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5473:1: ( rule__EnumLiteral__Group_1__1__Impl )
            // InternalModel2Blockly.g:5474:2: rule__EnumLiteral__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EnumLiteral__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group_1__1"


    // $ANTLR start "rule__EnumLiteral__Group_1__1__Impl"
    // InternalModel2Blockly.g:5480:1: rule__EnumLiteral__Group_1__1__Impl : ( ( rule__EnumLiteral__LabelAssignment_1_1 ) ) ;
    public final void rule__EnumLiteral__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5484:1: ( ( ( rule__EnumLiteral__LabelAssignment_1_1 ) ) )
            // InternalModel2Blockly.g:5485:1: ( ( rule__EnumLiteral__LabelAssignment_1_1 ) )
            {
            // InternalModel2Blockly.g:5485:1: ( ( rule__EnumLiteral__LabelAssignment_1_1 ) )
            // InternalModel2Blockly.g:5486:2: ( rule__EnumLiteral__LabelAssignment_1_1 )
            {
             before(grammarAccess.getEnumLiteralAccess().getLabelAssignment_1_1()); 
            // InternalModel2Blockly.g:5487:2: ( rule__EnumLiteral__LabelAssignment_1_1 )
            // InternalModel2Blockly.g:5487:3: rule__EnumLiteral__LabelAssignment_1_1
            {
            pushFollow(FOLLOW_2);
            rule__EnumLiteral__LabelAssignment_1_1();

            state._fsp--;


            }

             after(grammarAccess.getEnumLiteralAccess().getLabelAssignment_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__Group_1__1__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__0"
    // InternalModel2Blockly.g:5496:1: rule__ConstraintDef__Group__0 : rule__ConstraintDef__Group__0__Impl rule__ConstraintDef__Group__1 ;
    public final void rule__ConstraintDef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5500:1: ( rule__ConstraintDef__Group__0__Impl rule__ConstraintDef__Group__1 )
            // InternalModel2Blockly.g:5501:2: rule__ConstraintDef__Group__0__Impl rule__ConstraintDef__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__ConstraintDef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__0"


    // $ANTLR start "rule__ConstraintDef__Group__0__Impl"
    // InternalModel2Blockly.g:5508:1: rule__ConstraintDef__Group__0__Impl : ( 'constraint' ) ;
    public final void rule__ConstraintDef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5512:1: ( ( 'constraint' ) )
            // InternalModel2Blockly.g:5513:1: ( 'constraint' )
            {
            // InternalModel2Blockly.g:5513:1: ( 'constraint' )
            // InternalModel2Blockly.g:5514:2: 'constraint'
            {
             before(grammarAccess.getConstraintDefAccess().getConstraintKeyword_0()); 
            match(input,82,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getConstraintKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__0__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__1"
    // InternalModel2Blockly.g:5523:1: rule__ConstraintDef__Group__1 : rule__ConstraintDef__Group__1__Impl rule__ConstraintDef__Group__2 ;
    public final void rule__ConstraintDef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5527:1: ( rule__ConstraintDef__Group__1__Impl rule__ConstraintDef__Group__2 )
            // InternalModel2Blockly.g:5528:2: rule__ConstraintDef__Group__1__Impl rule__ConstraintDef__Group__2
            {
            pushFollow(FOLLOW_35);
            rule__ConstraintDef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__1"


    // $ANTLR start "rule__ConstraintDef__Group__1__Impl"
    // InternalModel2Blockly.g:5535:1: rule__ConstraintDef__Group__1__Impl : ( ( rule__ConstraintDef__NameAssignment_1 ) ) ;
    public final void rule__ConstraintDef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5539:1: ( ( ( rule__ConstraintDef__NameAssignment_1 ) ) )
            // InternalModel2Blockly.g:5540:1: ( ( rule__ConstraintDef__NameAssignment_1 ) )
            {
            // InternalModel2Blockly.g:5540:1: ( ( rule__ConstraintDef__NameAssignment_1 ) )
            // InternalModel2Blockly.g:5541:2: ( rule__ConstraintDef__NameAssignment_1 )
            {
             before(grammarAccess.getConstraintDefAccess().getNameAssignment_1()); 
            // InternalModel2Blockly.g:5542:2: ( rule__ConstraintDef__NameAssignment_1 )
            // InternalModel2Blockly.g:5542:3: rule__ConstraintDef__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintDef__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConstraintDefAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__1__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__2"
    // InternalModel2Blockly.g:5550:1: rule__ConstraintDef__Group__2 : rule__ConstraintDef__Group__2__Impl rule__ConstraintDef__Group__3 ;
    public final void rule__ConstraintDef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5554:1: ( rule__ConstraintDef__Group__2__Impl rule__ConstraintDef__Group__3 )
            // InternalModel2Blockly.g:5555:2: rule__ConstraintDef__Group__2__Impl rule__ConstraintDef__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__ConstraintDef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__2"


    // $ANTLR start "rule__ConstraintDef__Group__2__Impl"
    // InternalModel2Blockly.g:5562:1: rule__ConstraintDef__Group__2__Impl : ( 'on' ) ;
    public final void rule__ConstraintDef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5566:1: ( ( 'on' ) )
            // InternalModel2Blockly.g:5567:1: ( 'on' )
            {
            // InternalModel2Blockly.g:5567:1: ( 'on' )
            // InternalModel2Blockly.g:5568:2: 'on'
            {
             before(grammarAccess.getConstraintDefAccess().getOnKeyword_2()); 
            match(input,83,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getOnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__2__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__3"
    // InternalModel2Blockly.g:5577:1: rule__ConstraintDef__Group__3 : rule__ConstraintDef__Group__3__Impl rule__ConstraintDef__Group__4 ;
    public final void rule__ConstraintDef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5581:1: ( rule__ConstraintDef__Group__3__Impl rule__ConstraintDef__Group__4 )
            // InternalModel2Blockly.g:5582:2: rule__ConstraintDef__Group__3__Impl rule__ConstraintDef__Group__4
            {
            pushFollow(FOLLOW_20);
            rule__ConstraintDef__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__3"


    // $ANTLR start "rule__ConstraintDef__Group__3__Impl"
    // InternalModel2Blockly.g:5589:1: rule__ConstraintDef__Group__3__Impl : ( ( rule__ConstraintDef__TargetAssignment_3 ) ) ;
    public final void rule__ConstraintDef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5593:1: ( ( ( rule__ConstraintDef__TargetAssignment_3 ) ) )
            // InternalModel2Blockly.g:5594:1: ( ( rule__ConstraintDef__TargetAssignment_3 ) )
            {
            // InternalModel2Blockly.g:5594:1: ( ( rule__ConstraintDef__TargetAssignment_3 ) )
            // InternalModel2Blockly.g:5595:2: ( rule__ConstraintDef__TargetAssignment_3 )
            {
             before(grammarAccess.getConstraintDefAccess().getTargetAssignment_3()); 
            // InternalModel2Blockly.g:5596:2: ( rule__ConstraintDef__TargetAssignment_3 )
            // InternalModel2Blockly.g:5596:3: rule__ConstraintDef__TargetAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintDef__TargetAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getConstraintDefAccess().getTargetAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__3__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__4"
    // InternalModel2Blockly.g:5604:1: rule__ConstraintDef__Group__4 : rule__ConstraintDef__Group__4__Impl rule__ConstraintDef__Group__5 ;
    public final void rule__ConstraintDef__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5608:1: ( rule__ConstraintDef__Group__4__Impl rule__ConstraintDef__Group__5 )
            // InternalModel2Blockly.g:5609:2: rule__ConstraintDef__Group__4__Impl rule__ConstraintDef__Group__5
            {
            pushFollow(FOLLOW_36);
            rule__ConstraintDef__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__4"


    // $ANTLR start "rule__ConstraintDef__Group__4__Impl"
    // InternalModel2Blockly.g:5616:1: rule__ConstraintDef__Group__4__Impl : ( ':' ) ;
    public final void rule__ConstraintDef__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5620:1: ( ( ':' ) )
            // InternalModel2Blockly.g:5621:1: ( ':' )
            {
            // InternalModel2Blockly.g:5621:1: ( ':' )
            // InternalModel2Blockly.g:5622:2: ':'
            {
             before(grammarAccess.getConstraintDefAccess().getColonKeyword_4()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getColonKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__4__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__5"
    // InternalModel2Blockly.g:5631:1: rule__ConstraintDef__Group__5 : rule__ConstraintDef__Group__5__Impl rule__ConstraintDef__Group__6 ;
    public final void rule__ConstraintDef__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5635:1: ( rule__ConstraintDef__Group__5__Impl rule__ConstraintDef__Group__6 )
            // InternalModel2Blockly.g:5636:2: rule__ConstraintDef__Group__5__Impl rule__ConstraintDef__Group__6
            {
            pushFollow(FOLLOW_37);
            rule__ConstraintDef__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__5"


    // $ANTLR start "rule__ConstraintDef__Group__5__Impl"
    // InternalModel2Blockly.g:5643:1: rule__ConstraintDef__Group__5__Impl : ( 'must' ) ;
    public final void rule__ConstraintDef__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5647:1: ( ( 'must' ) )
            // InternalModel2Blockly.g:5648:1: ( 'must' )
            {
            // InternalModel2Blockly.g:5648:1: ( 'must' )
            // InternalModel2Blockly.g:5649:2: 'must'
            {
             before(grammarAccess.getConstraintDefAccess().getMustKeyword_5()); 
            match(input,84,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getMustKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__5__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__6"
    // InternalModel2Blockly.g:5658:1: rule__ConstraintDef__Group__6 : rule__ConstraintDef__Group__6__Impl rule__ConstraintDef__Group__7 ;
    public final void rule__ConstraintDef__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5662:1: ( rule__ConstraintDef__Group__6__Impl rule__ConstraintDef__Group__7 )
            // InternalModel2Blockly.g:5663:2: rule__ConstraintDef__Group__6__Impl rule__ConstraintDef__Group__7
            {
            pushFollow(FOLLOW_4);
            rule__ConstraintDef__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__6"


    // $ANTLR start "rule__ConstraintDef__Group__6__Impl"
    // InternalModel2Blockly.g:5670:1: rule__ConstraintDef__Group__6__Impl : ( 'follow' ) ;
    public final void rule__ConstraintDef__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5674:1: ( ( 'follow' ) )
            // InternalModel2Blockly.g:5675:1: ( 'follow' )
            {
            // InternalModel2Blockly.g:5675:1: ( 'follow' )
            // InternalModel2Blockly.g:5676:2: 'follow'
            {
             before(grammarAccess.getConstraintDefAccess().getFollowKeyword_6()); 
            match(input,85,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getFollowKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__6__Impl"


    // $ANTLR start "rule__ConstraintDef__Group__7"
    // InternalModel2Blockly.g:5685:1: rule__ConstraintDef__Group__7 : rule__ConstraintDef__Group__7__Impl ;
    public final void rule__ConstraintDef__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5689:1: ( rule__ConstraintDef__Group__7__Impl )
            // InternalModel2Blockly.g:5690:2: rule__ConstraintDef__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintDef__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__7"


    // $ANTLR start "rule__ConstraintDef__Group__7__Impl"
    // InternalModel2Blockly.g:5696:1: rule__ConstraintDef__Group__7__Impl : ( ( rule__ConstraintDef__PredecessorAssignment_7 ) ) ;
    public final void rule__ConstraintDef__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5700:1: ( ( ( rule__ConstraintDef__PredecessorAssignment_7 ) ) )
            // InternalModel2Blockly.g:5701:1: ( ( rule__ConstraintDef__PredecessorAssignment_7 ) )
            {
            // InternalModel2Blockly.g:5701:1: ( ( rule__ConstraintDef__PredecessorAssignment_7 ) )
            // InternalModel2Blockly.g:5702:2: ( rule__ConstraintDef__PredecessorAssignment_7 )
            {
             before(grammarAccess.getConstraintDefAccess().getPredecessorAssignment_7()); 
            // InternalModel2Blockly.g:5703:2: ( rule__ConstraintDef__PredecessorAssignment_7 )
            // InternalModel2Blockly.g:5703:3: rule__ConstraintDef__PredecessorAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintDef__PredecessorAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getConstraintDefAccess().getPredecessorAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__Group__7__Impl"


    // $ANTLR start "rule__ValidationDef__Group__0"
    // InternalModel2Blockly.g:5712:1: rule__ValidationDef__Group__0 : rule__ValidationDef__Group__0__Impl rule__ValidationDef__Group__1 ;
    public final void rule__ValidationDef__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5716:1: ( rule__ValidationDef__Group__0__Impl rule__ValidationDef__Group__1 )
            // InternalModel2Blockly.g:5717:2: rule__ValidationDef__Group__0__Impl rule__ValidationDef__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__ValidationDef__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__0"


    // $ANTLR start "rule__ValidationDef__Group__0__Impl"
    // InternalModel2Blockly.g:5724:1: rule__ValidationDef__Group__0__Impl : ( 'validation' ) ;
    public final void rule__ValidationDef__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5728:1: ( ( 'validation' ) )
            // InternalModel2Blockly.g:5729:1: ( 'validation' )
            {
            // InternalModel2Blockly.g:5729:1: ( 'validation' )
            // InternalModel2Blockly.g:5730:2: 'validation'
            {
             before(grammarAccess.getValidationDefAccess().getValidationKeyword_0()); 
            match(input,86,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getValidationKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__0__Impl"


    // $ANTLR start "rule__ValidationDef__Group__1"
    // InternalModel2Blockly.g:5739:1: rule__ValidationDef__Group__1 : rule__ValidationDef__Group__1__Impl rule__ValidationDef__Group__2 ;
    public final void rule__ValidationDef__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5743:1: ( rule__ValidationDef__Group__1__Impl rule__ValidationDef__Group__2 )
            // InternalModel2Blockly.g:5744:2: rule__ValidationDef__Group__1__Impl rule__ValidationDef__Group__2
            {
            pushFollow(FOLLOW_35);
            rule__ValidationDef__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__1"


    // $ANTLR start "rule__ValidationDef__Group__1__Impl"
    // InternalModel2Blockly.g:5751:1: rule__ValidationDef__Group__1__Impl : ( ( rule__ValidationDef__NameAssignment_1 ) ) ;
    public final void rule__ValidationDef__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5755:1: ( ( ( rule__ValidationDef__NameAssignment_1 ) ) )
            // InternalModel2Blockly.g:5756:1: ( ( rule__ValidationDef__NameAssignment_1 ) )
            {
            // InternalModel2Blockly.g:5756:1: ( ( rule__ValidationDef__NameAssignment_1 ) )
            // InternalModel2Blockly.g:5757:2: ( rule__ValidationDef__NameAssignment_1 )
            {
             before(grammarAccess.getValidationDefAccess().getNameAssignment_1()); 
            // InternalModel2Blockly.g:5758:2: ( rule__ValidationDef__NameAssignment_1 )
            // InternalModel2Blockly.g:5758:3: rule__ValidationDef__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__1__Impl"


    // $ANTLR start "rule__ValidationDef__Group__2"
    // InternalModel2Blockly.g:5766:1: rule__ValidationDef__Group__2 : rule__ValidationDef__Group__2__Impl rule__ValidationDef__Group__3 ;
    public final void rule__ValidationDef__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5770:1: ( rule__ValidationDef__Group__2__Impl rule__ValidationDef__Group__3 )
            // InternalModel2Blockly.g:5771:2: rule__ValidationDef__Group__2__Impl rule__ValidationDef__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__ValidationDef__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__2"


    // $ANTLR start "rule__ValidationDef__Group__2__Impl"
    // InternalModel2Blockly.g:5778:1: rule__ValidationDef__Group__2__Impl : ( 'on' ) ;
    public final void rule__ValidationDef__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5782:1: ( ( 'on' ) )
            // InternalModel2Blockly.g:5783:1: ( 'on' )
            {
            // InternalModel2Blockly.g:5783:1: ( 'on' )
            // InternalModel2Blockly.g:5784:2: 'on'
            {
             before(grammarAccess.getValidationDefAccess().getOnKeyword_2()); 
            match(input,83,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getOnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__2__Impl"


    // $ANTLR start "rule__ValidationDef__Group__3"
    // InternalModel2Blockly.g:5793:1: rule__ValidationDef__Group__3 : rule__ValidationDef__Group__3__Impl rule__ValidationDef__Group__4 ;
    public final void rule__ValidationDef__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5797:1: ( rule__ValidationDef__Group__3__Impl rule__ValidationDef__Group__4 )
            // InternalModel2Blockly.g:5798:2: rule__ValidationDef__Group__3__Impl rule__ValidationDef__Group__4
            {
            pushFollow(FOLLOW_20);
            rule__ValidationDef__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__3"


    // $ANTLR start "rule__ValidationDef__Group__3__Impl"
    // InternalModel2Blockly.g:5805:1: rule__ValidationDef__Group__3__Impl : ( ( rule__ValidationDef__TargetAssignment_3 ) ) ;
    public final void rule__ValidationDef__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5809:1: ( ( ( rule__ValidationDef__TargetAssignment_3 ) ) )
            // InternalModel2Blockly.g:5810:1: ( ( rule__ValidationDef__TargetAssignment_3 ) )
            {
            // InternalModel2Blockly.g:5810:1: ( ( rule__ValidationDef__TargetAssignment_3 ) )
            // InternalModel2Blockly.g:5811:2: ( rule__ValidationDef__TargetAssignment_3 )
            {
             before(grammarAccess.getValidationDefAccess().getTargetAssignment_3()); 
            // InternalModel2Blockly.g:5812:2: ( rule__ValidationDef__TargetAssignment_3 )
            // InternalModel2Blockly.g:5812:3: rule__ValidationDef__TargetAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__TargetAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getTargetAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__3__Impl"


    // $ANTLR start "rule__ValidationDef__Group__4"
    // InternalModel2Blockly.g:5820:1: rule__ValidationDef__Group__4 : rule__ValidationDef__Group__4__Impl rule__ValidationDef__Group__5 ;
    public final void rule__ValidationDef__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5824:1: ( rule__ValidationDef__Group__4__Impl rule__ValidationDef__Group__5 )
            // InternalModel2Blockly.g:5825:2: rule__ValidationDef__Group__4__Impl rule__ValidationDef__Group__5
            {
            pushFollow(FOLLOW_38);
            rule__ValidationDef__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__4"


    // $ANTLR start "rule__ValidationDef__Group__4__Impl"
    // InternalModel2Blockly.g:5832:1: rule__ValidationDef__Group__4__Impl : ( ':' ) ;
    public final void rule__ValidationDef__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5836:1: ( ( ':' ) )
            // InternalModel2Blockly.g:5837:1: ( ':' )
            {
            // InternalModel2Blockly.g:5837:1: ( ':' )
            // InternalModel2Blockly.g:5838:2: ':'
            {
             before(grammarAccess.getValidationDefAccess().getColonKeyword_4()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getColonKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__4__Impl"


    // $ANTLR start "rule__ValidationDef__Group__5"
    // InternalModel2Blockly.g:5847:1: rule__ValidationDef__Group__5 : rule__ValidationDef__Group__5__Impl rule__ValidationDef__Group__6 ;
    public final void rule__ValidationDef__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5851:1: ( rule__ValidationDef__Group__5__Impl rule__ValidationDef__Group__6 )
            // InternalModel2Blockly.g:5852:2: rule__ValidationDef__Group__5__Impl rule__ValidationDef__Group__6
            {
            pushFollow(FOLLOW_10);
            rule__ValidationDef__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__5"


    // $ANTLR start "rule__ValidationDef__Group__5__Impl"
    // InternalModel2Blockly.g:5859:1: rule__ValidationDef__Group__5__Impl : ( ( rule__ValidationDef__KindAssignment_5 ) ) ;
    public final void rule__ValidationDef__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5863:1: ( ( ( rule__ValidationDef__KindAssignment_5 ) ) )
            // InternalModel2Blockly.g:5864:1: ( ( rule__ValidationDef__KindAssignment_5 ) )
            {
            // InternalModel2Blockly.g:5864:1: ( ( rule__ValidationDef__KindAssignment_5 ) )
            // InternalModel2Blockly.g:5865:2: ( rule__ValidationDef__KindAssignment_5 )
            {
             before(grammarAccess.getValidationDefAccess().getKindAssignment_5()); 
            // InternalModel2Blockly.g:5866:2: ( rule__ValidationDef__KindAssignment_5 )
            // InternalModel2Blockly.g:5866:3: rule__ValidationDef__KindAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__KindAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getKindAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__5__Impl"


    // $ANTLR start "rule__ValidationDef__Group__6"
    // InternalModel2Blockly.g:5874:1: rule__ValidationDef__Group__6 : rule__ValidationDef__Group__6__Impl rule__ValidationDef__Group__7 ;
    public final void rule__ValidationDef__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5878:1: ( rule__ValidationDef__Group__6__Impl rule__ValidationDef__Group__7 )
            // InternalModel2Blockly.g:5879:2: rule__ValidationDef__Group__6__Impl rule__ValidationDef__Group__7
            {
            pushFollow(FOLLOW_39);
            rule__ValidationDef__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__6"


    // $ANTLR start "rule__ValidationDef__Group__6__Impl"
    // InternalModel2Blockly.g:5886:1: rule__ValidationDef__Group__6__Impl : ( ( rule__ValidationDef__ExpressionAssignment_6 ) ) ;
    public final void rule__ValidationDef__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5890:1: ( ( ( rule__ValidationDef__ExpressionAssignment_6 ) ) )
            // InternalModel2Blockly.g:5891:1: ( ( rule__ValidationDef__ExpressionAssignment_6 ) )
            {
            // InternalModel2Blockly.g:5891:1: ( ( rule__ValidationDef__ExpressionAssignment_6 ) )
            // InternalModel2Blockly.g:5892:2: ( rule__ValidationDef__ExpressionAssignment_6 )
            {
             before(grammarAccess.getValidationDefAccess().getExpressionAssignment_6()); 
            // InternalModel2Blockly.g:5893:2: ( rule__ValidationDef__ExpressionAssignment_6 )
            // InternalModel2Blockly.g:5893:3: rule__ValidationDef__ExpressionAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__ExpressionAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getExpressionAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__6__Impl"


    // $ANTLR start "rule__ValidationDef__Group__7"
    // InternalModel2Blockly.g:5901:1: rule__ValidationDef__Group__7 : rule__ValidationDef__Group__7__Impl ;
    public final void rule__ValidationDef__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5905:1: ( rule__ValidationDef__Group__7__Impl )
            // InternalModel2Blockly.g:5906:2: rule__ValidationDef__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__7"


    // $ANTLR start "rule__ValidationDef__Group__7__Impl"
    // InternalModel2Blockly.g:5912:1: rule__ValidationDef__Group__7__Impl : ( ( rule__ValidationDef__Group_7__0 )? ) ;
    public final void rule__ValidationDef__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5916:1: ( ( ( rule__ValidationDef__Group_7__0 )? ) )
            // InternalModel2Blockly.g:5917:1: ( ( rule__ValidationDef__Group_7__0 )? )
            {
            // InternalModel2Blockly.g:5917:1: ( ( rule__ValidationDef__Group_7__0 )? )
            // InternalModel2Blockly.g:5918:2: ( rule__ValidationDef__Group_7__0 )?
            {
             before(grammarAccess.getValidationDefAccess().getGroup_7()); 
            // InternalModel2Blockly.g:5919:2: ( rule__ValidationDef__Group_7__0 )?
            int alt67=2;
            int LA67_0 = input.LA(1);

            if ( (LA67_0==87) ) {
                alt67=1;
            }
            switch (alt67) {
                case 1 :
                    // InternalModel2Blockly.g:5919:3: rule__ValidationDef__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ValidationDef__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getValidationDefAccess().getGroup_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group__7__Impl"


    // $ANTLR start "rule__ValidationDef__Group_7__0"
    // InternalModel2Blockly.g:5928:1: rule__ValidationDef__Group_7__0 : rule__ValidationDef__Group_7__0__Impl rule__ValidationDef__Group_7__1 ;
    public final void rule__ValidationDef__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5932:1: ( rule__ValidationDef__Group_7__0__Impl rule__ValidationDef__Group_7__1 )
            // InternalModel2Blockly.g:5933:2: rule__ValidationDef__Group_7__0__Impl rule__ValidationDef__Group_7__1
            {
            pushFollow(FOLLOW_10);
            rule__ValidationDef__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group_7__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group_7__0"


    // $ANTLR start "rule__ValidationDef__Group_7__0__Impl"
    // InternalModel2Blockly.g:5940:1: rule__ValidationDef__Group_7__0__Impl : ( 'errorMessage' ) ;
    public final void rule__ValidationDef__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5944:1: ( ( 'errorMessage' ) )
            // InternalModel2Blockly.g:5945:1: ( 'errorMessage' )
            {
            // InternalModel2Blockly.g:5945:1: ( 'errorMessage' )
            // InternalModel2Blockly.g:5946:2: 'errorMessage'
            {
             before(grammarAccess.getValidationDefAccess().getErrorMessageKeyword_7_0()); 
            match(input,87,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getErrorMessageKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group_7__0__Impl"


    // $ANTLR start "rule__ValidationDef__Group_7__1"
    // InternalModel2Blockly.g:5955:1: rule__ValidationDef__Group_7__1 : rule__ValidationDef__Group_7__1__Impl ;
    public final void rule__ValidationDef__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5959:1: ( rule__ValidationDef__Group_7__1__Impl )
            // InternalModel2Blockly.g:5960:2: rule__ValidationDef__Group_7__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__Group_7__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group_7__1"


    // $ANTLR start "rule__ValidationDef__Group_7__1__Impl"
    // InternalModel2Blockly.g:5966:1: rule__ValidationDef__Group_7__1__Impl : ( ( rule__ValidationDef__MessageAssignment_7_1 ) ) ;
    public final void rule__ValidationDef__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5970:1: ( ( ( rule__ValidationDef__MessageAssignment_7_1 ) ) )
            // InternalModel2Blockly.g:5971:1: ( ( rule__ValidationDef__MessageAssignment_7_1 ) )
            {
            // InternalModel2Blockly.g:5971:1: ( ( rule__ValidationDef__MessageAssignment_7_1 ) )
            // InternalModel2Blockly.g:5972:2: ( rule__ValidationDef__MessageAssignment_7_1 )
            {
             before(grammarAccess.getValidationDefAccess().getMessageAssignment_7_1()); 
            // InternalModel2Blockly.g:5973:2: ( rule__ValidationDef__MessageAssignment_7_1 )
            // InternalModel2Blockly.g:5973:3: rule__ValidationDef__MessageAssignment_7_1
            {
            pushFollow(FOLLOW_2);
            rule__ValidationDef__MessageAssignment_7_1();

            state._fsp--;


            }

             after(grammarAccess.getValidationDefAccess().getMessageAssignment_7_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__Group_7__1__Impl"


    // $ANTLR start "rule__WorkspaceConfig__Group__0"
    // InternalModel2Blockly.g:5982:1: rule__WorkspaceConfig__Group__0 : rule__WorkspaceConfig__Group__0__Impl rule__WorkspaceConfig__Group__1 ;
    public final void rule__WorkspaceConfig__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5986:1: ( rule__WorkspaceConfig__Group__0__Impl rule__WorkspaceConfig__Group__1 )
            // InternalModel2Blockly.g:5987:2: rule__WorkspaceConfig__Group__0__Impl rule__WorkspaceConfig__Group__1
            {
            pushFollow(FOLLOW_31);
            rule__WorkspaceConfig__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkspaceConfig__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__0"


    // $ANTLR start "rule__WorkspaceConfig__Group__0__Impl"
    // InternalModel2Blockly.g:5994:1: rule__WorkspaceConfig__Group__0__Impl : ( 'workspace' ) ;
    public final void rule__WorkspaceConfig__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:5998:1: ( ( 'workspace' ) )
            // InternalModel2Blockly.g:5999:1: ( 'workspace' )
            {
            // InternalModel2Blockly.g:5999:1: ( 'workspace' )
            // InternalModel2Blockly.g:6000:2: 'workspace'
            {
             before(grammarAccess.getWorkspaceConfigAccess().getWorkspaceKeyword_0()); 
            match(input,88,FOLLOW_2); 
             after(grammarAccess.getWorkspaceConfigAccess().getWorkspaceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__0__Impl"


    // $ANTLR start "rule__WorkspaceConfig__Group__1"
    // InternalModel2Blockly.g:6009:1: rule__WorkspaceConfig__Group__1 : rule__WorkspaceConfig__Group__1__Impl rule__WorkspaceConfig__Group__2 ;
    public final void rule__WorkspaceConfig__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6013:1: ( rule__WorkspaceConfig__Group__1__Impl rule__WorkspaceConfig__Group__2 )
            // InternalModel2Blockly.g:6014:2: rule__WorkspaceConfig__Group__1__Impl rule__WorkspaceConfig__Group__2
            {
            pushFollow(FOLLOW_40);
            rule__WorkspaceConfig__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkspaceConfig__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__1"


    // $ANTLR start "rule__WorkspaceConfig__Group__1__Impl"
    // InternalModel2Blockly.g:6021:1: rule__WorkspaceConfig__Group__1__Impl : ( '{' ) ;
    public final void rule__WorkspaceConfig__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6025:1: ( ( '{' ) )
            // InternalModel2Blockly.g:6026:1: ( '{' )
            {
            // InternalModel2Blockly.g:6026:1: ( '{' )
            // InternalModel2Blockly.g:6027:2: '{'
            {
             before(grammarAccess.getWorkspaceConfigAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getWorkspaceConfigAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__1__Impl"


    // $ANTLR start "rule__WorkspaceConfig__Group__2"
    // InternalModel2Blockly.g:6036:1: rule__WorkspaceConfig__Group__2 : rule__WorkspaceConfig__Group__2__Impl rule__WorkspaceConfig__Group__3 ;
    public final void rule__WorkspaceConfig__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6040:1: ( rule__WorkspaceConfig__Group__2__Impl rule__WorkspaceConfig__Group__3 )
            // InternalModel2Blockly.g:6041:2: rule__WorkspaceConfig__Group__2__Impl rule__WorkspaceConfig__Group__3
            {
            pushFollow(FOLLOW_40);
            rule__WorkspaceConfig__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WorkspaceConfig__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__2"


    // $ANTLR start "rule__WorkspaceConfig__Group__2__Impl"
    // InternalModel2Blockly.g:6048:1: rule__WorkspaceConfig__Group__2__Impl : ( ( rule__WorkspaceConfig__OptionsAssignment_2 )* ) ;
    public final void rule__WorkspaceConfig__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6052:1: ( ( ( rule__WorkspaceConfig__OptionsAssignment_2 )* ) )
            // InternalModel2Blockly.g:6053:1: ( ( rule__WorkspaceConfig__OptionsAssignment_2 )* )
            {
            // InternalModel2Blockly.g:6053:1: ( ( rule__WorkspaceConfig__OptionsAssignment_2 )* )
            // InternalModel2Blockly.g:6054:2: ( rule__WorkspaceConfig__OptionsAssignment_2 )*
            {
             before(grammarAccess.getWorkspaceConfigAccess().getOptionsAssignment_2()); 
            // InternalModel2Blockly.g:6055:2: ( rule__WorkspaceConfig__OptionsAssignment_2 )*
            loop68:
            do {
                int alt68=2;
                int LA68_0 = input.LA(1);

                if ( (LA68_0==RULE_ID) ) {
                    alt68=1;
                }


                switch (alt68) {
            	case 1 :
            	    // InternalModel2Blockly.g:6055:3: rule__WorkspaceConfig__OptionsAssignment_2
            	    {
            	    pushFollow(FOLLOW_41);
            	    rule__WorkspaceConfig__OptionsAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop68;
                }
            } while (true);

             after(grammarAccess.getWorkspaceConfigAccess().getOptionsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__2__Impl"


    // $ANTLR start "rule__WorkspaceConfig__Group__3"
    // InternalModel2Blockly.g:6063:1: rule__WorkspaceConfig__Group__3 : rule__WorkspaceConfig__Group__3__Impl ;
    public final void rule__WorkspaceConfig__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6067:1: ( rule__WorkspaceConfig__Group__3__Impl )
            // InternalModel2Blockly.g:6068:2: rule__WorkspaceConfig__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WorkspaceConfig__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__3"


    // $ANTLR start "rule__WorkspaceConfig__Group__3__Impl"
    // InternalModel2Blockly.g:6074:1: rule__WorkspaceConfig__Group__3__Impl : ( '}' ) ;
    public final void rule__WorkspaceConfig__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6078:1: ( ( '}' ) )
            // InternalModel2Blockly.g:6079:1: ( '}' )
            {
            // InternalModel2Blockly.g:6079:1: ( '}' )
            // InternalModel2Blockly.g:6080:2: '}'
            {
             before(grammarAccess.getWorkspaceConfigAccess().getRightCurlyBracketKeyword_3()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getWorkspaceConfigAccess().getRightCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__Group__3__Impl"


    // $ANTLR start "rule__StringOption__Group__0"
    // InternalModel2Blockly.g:6090:1: rule__StringOption__Group__0 : rule__StringOption__Group__0__Impl rule__StringOption__Group__1 ;
    public final void rule__StringOption__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6094:1: ( rule__StringOption__Group__0__Impl rule__StringOption__Group__1 )
            // InternalModel2Blockly.g:6095:2: rule__StringOption__Group__0__Impl rule__StringOption__Group__1
            {
            pushFollow(FOLLOW_20);
            rule__StringOption__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StringOption__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__0"


    // $ANTLR start "rule__StringOption__Group__0__Impl"
    // InternalModel2Blockly.g:6102:1: rule__StringOption__Group__0__Impl : ( ( rule__StringOption__KeyAssignment_0 ) ) ;
    public final void rule__StringOption__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6106:1: ( ( ( rule__StringOption__KeyAssignment_0 ) ) )
            // InternalModel2Blockly.g:6107:1: ( ( rule__StringOption__KeyAssignment_0 ) )
            {
            // InternalModel2Blockly.g:6107:1: ( ( rule__StringOption__KeyAssignment_0 ) )
            // InternalModel2Blockly.g:6108:2: ( rule__StringOption__KeyAssignment_0 )
            {
             before(grammarAccess.getStringOptionAccess().getKeyAssignment_0()); 
            // InternalModel2Blockly.g:6109:2: ( rule__StringOption__KeyAssignment_0 )
            // InternalModel2Blockly.g:6109:3: rule__StringOption__KeyAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__StringOption__KeyAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getStringOptionAccess().getKeyAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__0__Impl"


    // $ANTLR start "rule__StringOption__Group__1"
    // InternalModel2Blockly.g:6117:1: rule__StringOption__Group__1 : rule__StringOption__Group__1__Impl rule__StringOption__Group__2 ;
    public final void rule__StringOption__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6121:1: ( rule__StringOption__Group__1__Impl rule__StringOption__Group__2 )
            // InternalModel2Blockly.g:6122:2: rule__StringOption__Group__1__Impl rule__StringOption__Group__2
            {
            pushFollow(FOLLOW_10);
            rule__StringOption__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StringOption__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__1"


    // $ANTLR start "rule__StringOption__Group__1__Impl"
    // InternalModel2Blockly.g:6129:1: rule__StringOption__Group__1__Impl : ( ':' ) ;
    public final void rule__StringOption__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6133:1: ( ( ':' ) )
            // InternalModel2Blockly.g:6134:1: ( ':' )
            {
            // InternalModel2Blockly.g:6134:1: ( ':' )
            // InternalModel2Blockly.g:6135:2: ':'
            {
             before(grammarAccess.getStringOptionAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getStringOptionAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__1__Impl"


    // $ANTLR start "rule__StringOption__Group__2"
    // InternalModel2Blockly.g:6144:1: rule__StringOption__Group__2 : rule__StringOption__Group__2__Impl ;
    public final void rule__StringOption__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6148:1: ( rule__StringOption__Group__2__Impl )
            // InternalModel2Blockly.g:6149:2: rule__StringOption__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__StringOption__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__2"


    // $ANTLR start "rule__StringOption__Group__2__Impl"
    // InternalModel2Blockly.g:6155:1: rule__StringOption__Group__2__Impl : ( ( rule__StringOption__ValueAssignment_2 ) ) ;
    public final void rule__StringOption__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6159:1: ( ( ( rule__StringOption__ValueAssignment_2 ) ) )
            // InternalModel2Blockly.g:6160:1: ( ( rule__StringOption__ValueAssignment_2 ) )
            {
            // InternalModel2Blockly.g:6160:1: ( ( rule__StringOption__ValueAssignment_2 ) )
            // InternalModel2Blockly.g:6161:2: ( rule__StringOption__ValueAssignment_2 )
            {
             before(grammarAccess.getStringOptionAccess().getValueAssignment_2()); 
            // InternalModel2Blockly.g:6162:2: ( rule__StringOption__ValueAssignment_2 )
            // InternalModel2Blockly.g:6162:3: rule__StringOption__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__StringOption__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getStringOptionAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__Group__2__Impl"


    // $ANTLR start "rule__IntOption__Group__0"
    // InternalModel2Blockly.g:6171:1: rule__IntOption__Group__0 : rule__IntOption__Group__0__Impl rule__IntOption__Group__1 ;
    public final void rule__IntOption__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6175:1: ( rule__IntOption__Group__0__Impl rule__IntOption__Group__1 )
            // InternalModel2Blockly.g:6176:2: rule__IntOption__Group__0__Impl rule__IntOption__Group__1
            {
            pushFollow(FOLLOW_20);
            rule__IntOption__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__IntOption__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__0"


    // $ANTLR start "rule__IntOption__Group__0__Impl"
    // InternalModel2Blockly.g:6183:1: rule__IntOption__Group__0__Impl : ( ( rule__IntOption__KeyAssignment_0 ) ) ;
    public final void rule__IntOption__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6187:1: ( ( ( rule__IntOption__KeyAssignment_0 ) ) )
            // InternalModel2Blockly.g:6188:1: ( ( rule__IntOption__KeyAssignment_0 ) )
            {
            // InternalModel2Blockly.g:6188:1: ( ( rule__IntOption__KeyAssignment_0 ) )
            // InternalModel2Blockly.g:6189:2: ( rule__IntOption__KeyAssignment_0 )
            {
             before(grammarAccess.getIntOptionAccess().getKeyAssignment_0()); 
            // InternalModel2Blockly.g:6190:2: ( rule__IntOption__KeyAssignment_0 )
            // InternalModel2Blockly.g:6190:3: rule__IntOption__KeyAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__IntOption__KeyAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getIntOptionAccess().getKeyAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__0__Impl"


    // $ANTLR start "rule__IntOption__Group__1"
    // InternalModel2Blockly.g:6198:1: rule__IntOption__Group__1 : rule__IntOption__Group__1__Impl rule__IntOption__Group__2 ;
    public final void rule__IntOption__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6202:1: ( rule__IntOption__Group__1__Impl rule__IntOption__Group__2 )
            // InternalModel2Blockly.g:6203:2: rule__IntOption__Group__1__Impl rule__IntOption__Group__2
            {
            pushFollow(FOLLOW_23);
            rule__IntOption__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__IntOption__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__1"


    // $ANTLR start "rule__IntOption__Group__1__Impl"
    // InternalModel2Blockly.g:6210:1: rule__IntOption__Group__1__Impl : ( ':' ) ;
    public final void rule__IntOption__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6214:1: ( ( ':' ) )
            // InternalModel2Blockly.g:6215:1: ( ':' )
            {
            // InternalModel2Blockly.g:6215:1: ( ':' )
            // InternalModel2Blockly.g:6216:2: ':'
            {
             before(grammarAccess.getIntOptionAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getIntOptionAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__1__Impl"


    // $ANTLR start "rule__IntOption__Group__2"
    // InternalModel2Blockly.g:6225:1: rule__IntOption__Group__2 : rule__IntOption__Group__2__Impl ;
    public final void rule__IntOption__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6229:1: ( rule__IntOption__Group__2__Impl )
            // InternalModel2Blockly.g:6230:2: rule__IntOption__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__IntOption__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__2"


    // $ANTLR start "rule__IntOption__Group__2__Impl"
    // InternalModel2Blockly.g:6236:1: rule__IntOption__Group__2__Impl : ( ( rule__IntOption__ValueAssignment_2 ) ) ;
    public final void rule__IntOption__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6240:1: ( ( ( rule__IntOption__ValueAssignment_2 ) ) )
            // InternalModel2Blockly.g:6241:1: ( ( rule__IntOption__ValueAssignment_2 ) )
            {
            // InternalModel2Blockly.g:6241:1: ( ( rule__IntOption__ValueAssignment_2 ) )
            // InternalModel2Blockly.g:6242:2: ( rule__IntOption__ValueAssignment_2 )
            {
             before(grammarAccess.getIntOptionAccess().getValueAssignment_2()); 
            // InternalModel2Blockly.g:6243:2: ( rule__IntOption__ValueAssignment_2 )
            // InternalModel2Blockly.g:6243:3: rule__IntOption__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__IntOption__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getIntOptionAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__Group__2__Impl"


    // $ANTLR start "rule__BoolOption__Group__0"
    // InternalModel2Blockly.g:6252:1: rule__BoolOption__Group__0 : rule__BoolOption__Group__0__Impl rule__BoolOption__Group__1 ;
    public final void rule__BoolOption__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6256:1: ( rule__BoolOption__Group__0__Impl rule__BoolOption__Group__1 )
            // InternalModel2Blockly.g:6257:2: rule__BoolOption__Group__0__Impl rule__BoolOption__Group__1
            {
            pushFollow(FOLLOW_20);
            rule__BoolOption__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BoolOption__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__0"


    // $ANTLR start "rule__BoolOption__Group__0__Impl"
    // InternalModel2Blockly.g:6264:1: rule__BoolOption__Group__0__Impl : ( ( rule__BoolOption__KeyAssignment_0 ) ) ;
    public final void rule__BoolOption__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6268:1: ( ( ( rule__BoolOption__KeyAssignment_0 ) ) )
            // InternalModel2Blockly.g:6269:1: ( ( rule__BoolOption__KeyAssignment_0 ) )
            {
            // InternalModel2Blockly.g:6269:1: ( ( rule__BoolOption__KeyAssignment_0 ) )
            // InternalModel2Blockly.g:6270:2: ( rule__BoolOption__KeyAssignment_0 )
            {
             before(grammarAccess.getBoolOptionAccess().getKeyAssignment_0()); 
            // InternalModel2Blockly.g:6271:2: ( rule__BoolOption__KeyAssignment_0 )
            // InternalModel2Blockly.g:6271:3: rule__BoolOption__KeyAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__BoolOption__KeyAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getBoolOptionAccess().getKeyAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__0__Impl"


    // $ANTLR start "rule__BoolOption__Group__1"
    // InternalModel2Blockly.g:6279:1: rule__BoolOption__Group__1 : rule__BoolOption__Group__1__Impl rule__BoolOption__Group__2 ;
    public final void rule__BoolOption__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6283:1: ( rule__BoolOption__Group__1__Impl rule__BoolOption__Group__2 )
            // InternalModel2Blockly.g:6284:2: rule__BoolOption__Group__1__Impl rule__BoolOption__Group__2
            {
            pushFollow(FOLLOW_19);
            rule__BoolOption__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BoolOption__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__1"


    // $ANTLR start "rule__BoolOption__Group__1__Impl"
    // InternalModel2Blockly.g:6291:1: rule__BoolOption__Group__1__Impl : ( ':' ) ;
    public final void rule__BoolOption__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6295:1: ( ( ':' ) )
            // InternalModel2Blockly.g:6296:1: ( ':' )
            {
            // InternalModel2Blockly.g:6296:1: ( ':' )
            // InternalModel2Blockly.g:6297:2: ':'
            {
             before(grammarAccess.getBoolOptionAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getBoolOptionAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__1__Impl"


    // $ANTLR start "rule__BoolOption__Group__2"
    // InternalModel2Blockly.g:6306:1: rule__BoolOption__Group__2 : rule__BoolOption__Group__2__Impl ;
    public final void rule__BoolOption__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6310:1: ( rule__BoolOption__Group__2__Impl )
            // InternalModel2Blockly.g:6311:2: rule__BoolOption__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BoolOption__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__2"


    // $ANTLR start "rule__BoolOption__Group__2__Impl"
    // InternalModel2Blockly.g:6317:1: rule__BoolOption__Group__2__Impl : ( ( rule__BoolOption__ValueAssignment_2 ) ) ;
    public final void rule__BoolOption__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6321:1: ( ( ( rule__BoolOption__ValueAssignment_2 ) ) )
            // InternalModel2Blockly.g:6322:1: ( ( rule__BoolOption__ValueAssignment_2 ) )
            {
            // InternalModel2Blockly.g:6322:1: ( ( rule__BoolOption__ValueAssignment_2 ) )
            // InternalModel2Blockly.g:6323:2: ( rule__BoolOption__ValueAssignment_2 )
            {
             before(grammarAccess.getBoolOptionAccess().getValueAssignment_2()); 
            // InternalModel2Blockly.g:6324:2: ( rule__BoolOption__ValueAssignment_2 )
            // InternalModel2Blockly.g:6324:3: rule__BoolOption__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__BoolOption__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getBoolOptionAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__Group__2__Impl"


    // $ANTLR start "rule__ObjectOption__Group__0"
    // InternalModel2Blockly.g:6333:1: rule__ObjectOption__Group__0 : rule__ObjectOption__Group__0__Impl rule__ObjectOption__Group__1 ;
    public final void rule__ObjectOption__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6337:1: ( rule__ObjectOption__Group__0__Impl rule__ObjectOption__Group__1 )
            // InternalModel2Blockly.g:6338:2: rule__ObjectOption__Group__0__Impl rule__ObjectOption__Group__1
            {
            pushFollow(FOLLOW_20);
            rule__ObjectOption__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__0"


    // $ANTLR start "rule__ObjectOption__Group__0__Impl"
    // InternalModel2Blockly.g:6345:1: rule__ObjectOption__Group__0__Impl : ( ( rule__ObjectOption__KeyAssignment_0 ) ) ;
    public final void rule__ObjectOption__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6349:1: ( ( ( rule__ObjectOption__KeyAssignment_0 ) ) )
            // InternalModel2Blockly.g:6350:1: ( ( rule__ObjectOption__KeyAssignment_0 ) )
            {
            // InternalModel2Blockly.g:6350:1: ( ( rule__ObjectOption__KeyAssignment_0 ) )
            // InternalModel2Blockly.g:6351:2: ( rule__ObjectOption__KeyAssignment_0 )
            {
             before(grammarAccess.getObjectOptionAccess().getKeyAssignment_0()); 
            // InternalModel2Blockly.g:6352:2: ( rule__ObjectOption__KeyAssignment_0 )
            // InternalModel2Blockly.g:6352:3: rule__ObjectOption__KeyAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ObjectOption__KeyAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getObjectOptionAccess().getKeyAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__0__Impl"


    // $ANTLR start "rule__ObjectOption__Group__1"
    // InternalModel2Blockly.g:6360:1: rule__ObjectOption__Group__1 : rule__ObjectOption__Group__1__Impl rule__ObjectOption__Group__2 ;
    public final void rule__ObjectOption__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6364:1: ( rule__ObjectOption__Group__1__Impl rule__ObjectOption__Group__2 )
            // InternalModel2Blockly.g:6365:2: rule__ObjectOption__Group__1__Impl rule__ObjectOption__Group__2
            {
            pushFollow(FOLLOW_31);
            rule__ObjectOption__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__1"


    // $ANTLR start "rule__ObjectOption__Group__1__Impl"
    // InternalModel2Blockly.g:6372:1: rule__ObjectOption__Group__1__Impl : ( ':' ) ;
    public final void rule__ObjectOption__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6376:1: ( ( ':' ) )
            // InternalModel2Blockly.g:6377:1: ( ':' )
            {
            // InternalModel2Blockly.g:6377:1: ( ':' )
            // InternalModel2Blockly.g:6378:2: ':'
            {
             before(grammarAccess.getObjectOptionAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getObjectOptionAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__1__Impl"


    // $ANTLR start "rule__ObjectOption__Group__2"
    // InternalModel2Blockly.g:6387:1: rule__ObjectOption__Group__2 : rule__ObjectOption__Group__2__Impl rule__ObjectOption__Group__3 ;
    public final void rule__ObjectOption__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6391:1: ( rule__ObjectOption__Group__2__Impl rule__ObjectOption__Group__3 )
            // InternalModel2Blockly.g:6392:2: rule__ObjectOption__Group__2__Impl rule__ObjectOption__Group__3
            {
            pushFollow(FOLLOW_40);
            rule__ObjectOption__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__2"


    // $ANTLR start "rule__ObjectOption__Group__2__Impl"
    // InternalModel2Blockly.g:6399:1: rule__ObjectOption__Group__2__Impl : ( '{' ) ;
    public final void rule__ObjectOption__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6403:1: ( ( '{' ) )
            // InternalModel2Blockly.g:6404:1: ( '{' )
            {
            // InternalModel2Blockly.g:6404:1: ( '{' )
            // InternalModel2Blockly.g:6405:2: '{'
            {
             before(grammarAccess.getObjectOptionAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getObjectOptionAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__2__Impl"


    // $ANTLR start "rule__ObjectOption__Group__3"
    // InternalModel2Blockly.g:6414:1: rule__ObjectOption__Group__3 : rule__ObjectOption__Group__3__Impl rule__ObjectOption__Group__4 ;
    public final void rule__ObjectOption__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6418:1: ( rule__ObjectOption__Group__3__Impl rule__ObjectOption__Group__4 )
            // InternalModel2Blockly.g:6419:2: rule__ObjectOption__Group__3__Impl rule__ObjectOption__Group__4
            {
            pushFollow(FOLLOW_40);
            rule__ObjectOption__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__3"


    // $ANTLR start "rule__ObjectOption__Group__3__Impl"
    // InternalModel2Blockly.g:6426:1: rule__ObjectOption__Group__3__Impl : ( ( rule__ObjectOption__EntriesAssignment_3 )* ) ;
    public final void rule__ObjectOption__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6430:1: ( ( ( rule__ObjectOption__EntriesAssignment_3 )* ) )
            // InternalModel2Blockly.g:6431:1: ( ( rule__ObjectOption__EntriesAssignment_3 )* )
            {
            // InternalModel2Blockly.g:6431:1: ( ( rule__ObjectOption__EntriesAssignment_3 )* )
            // InternalModel2Blockly.g:6432:2: ( rule__ObjectOption__EntriesAssignment_3 )*
            {
             before(grammarAccess.getObjectOptionAccess().getEntriesAssignment_3()); 
            // InternalModel2Blockly.g:6433:2: ( rule__ObjectOption__EntriesAssignment_3 )*
            loop69:
            do {
                int alt69=2;
                int LA69_0 = input.LA(1);

                if ( (LA69_0==RULE_ID) ) {
                    alt69=1;
                }


                switch (alt69) {
            	case 1 :
            	    // InternalModel2Blockly.g:6433:3: rule__ObjectOption__EntriesAssignment_3
            	    {
            	    pushFollow(FOLLOW_41);
            	    rule__ObjectOption__EntriesAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop69;
                }
            } while (true);

             after(grammarAccess.getObjectOptionAccess().getEntriesAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__3__Impl"


    // $ANTLR start "rule__ObjectOption__Group__4"
    // InternalModel2Blockly.g:6441:1: rule__ObjectOption__Group__4 : rule__ObjectOption__Group__4__Impl ;
    public final void rule__ObjectOption__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6445:1: ( rule__ObjectOption__Group__4__Impl )
            // InternalModel2Blockly.g:6446:2: rule__ObjectOption__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ObjectOption__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__4"


    // $ANTLR start "rule__ObjectOption__Group__4__Impl"
    // InternalModel2Blockly.g:6452:1: rule__ObjectOption__Group__4__Impl : ( '}' ) ;
    public final void rule__ObjectOption__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6456:1: ( ( '}' ) )
            // InternalModel2Blockly.g:6457:1: ( '}' )
            {
            // InternalModel2Blockly.g:6457:1: ( '}' )
            // InternalModel2Blockly.g:6458:2: '}'
            {
             before(grammarAccess.getObjectOptionAccess().getRightCurlyBracketKeyword_4()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getObjectOptionAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__Group__4__Impl"


    // $ANTLR start "rule__DomainModel__NameAssignment_1"
    // InternalModel2Blockly.g:6468:1: rule__DomainModel__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__DomainModel__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6472:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6473:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:6473:2: ( RULE_ID )
            // InternalModel2Blockly.g:6474:3: RULE_ID
            {
             before(grammarAccess.getDomainModelAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__NameAssignment_1"


    // $ANTLR start "rule__DomainModel__CodeLanguageAssignment_2_1"
    // InternalModel2Blockly.g:6483:1: rule__DomainModel__CodeLanguageAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__DomainModel__CodeLanguageAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6487:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6488:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6488:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6489:3: RULE_STRING
            {
             before(grammarAccess.getDomainModelAccess().getCodeLanguageSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getCodeLanguageSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__CodeLanguageAssignment_2_1"


    // $ANTLR start "rule__DomainModel__CodeFileExtensionAssignment_3_1"
    // InternalModel2Blockly.g:6498:1: rule__DomainModel__CodeFileExtensionAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__DomainModel__CodeFileExtensionAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6502:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6503:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6503:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6504:3: RULE_STRING
            {
             before(grammarAccess.getDomainModelAccess().getCodeFileExtensionSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getCodeFileExtensionSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__CodeFileExtensionAssignment_3_1"


    // $ANTLR start "rule__DomainModel__RuntimeKindAssignment_4_1"
    // InternalModel2Blockly.g:6513:1: rule__DomainModel__RuntimeKindAssignment_4_1 : ( RULE_STRING ) ;
    public final void rule__DomainModel__RuntimeKindAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6517:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6518:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6518:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6519:3: RULE_STRING
            {
             before(grammarAccess.getDomainModelAccess().getRuntimeKindSTRINGTerminalRuleCall_4_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDomainModelAccess().getRuntimeKindSTRINGTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__RuntimeKindAssignment_4_1"


    // $ANTLR start "rule__DomainModel__WorkspaceAssignment_5"
    // InternalModel2Blockly.g:6528:1: rule__DomainModel__WorkspaceAssignment_5 : ( ruleWorkspaceConfig ) ;
    public final void rule__DomainModel__WorkspaceAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6532:1: ( ( ruleWorkspaceConfig ) )
            // InternalModel2Blockly.g:6533:2: ( ruleWorkspaceConfig )
            {
            // InternalModel2Blockly.g:6533:2: ( ruleWorkspaceConfig )
            // InternalModel2Blockly.g:6534:3: ruleWorkspaceConfig
            {
             before(grammarAccess.getDomainModelAccess().getWorkspaceWorkspaceConfigParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleWorkspaceConfig();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getWorkspaceWorkspaceConfigParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__WorkspaceAssignment_5"


    // $ANTLR start "rule__DomainModel__CategoriesAssignment_6"
    // InternalModel2Blockly.g:6543:1: rule__DomainModel__CategoriesAssignment_6 : ( ruleCategoryDef ) ;
    public final void rule__DomainModel__CategoriesAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6547:1: ( ( ruleCategoryDef ) )
            // InternalModel2Blockly.g:6548:2: ( ruleCategoryDef )
            {
            // InternalModel2Blockly.g:6548:2: ( ruleCategoryDef )
            // InternalModel2Blockly.g:6549:3: ruleCategoryDef
            {
             before(grammarAccess.getDomainModelAccess().getCategoriesCategoryDefParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleCategoryDef();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getCategoriesCategoryDefParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__CategoriesAssignment_6"


    // $ANTLR start "rule__DomainModel__ClassesAssignment_7"
    // InternalModel2Blockly.g:6558:1: rule__DomainModel__ClassesAssignment_7 : ( ruleClassDef ) ;
    public final void rule__DomainModel__ClassesAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6562:1: ( ( ruleClassDef ) )
            // InternalModel2Blockly.g:6563:2: ( ruleClassDef )
            {
            // InternalModel2Blockly.g:6563:2: ( ruleClassDef )
            // InternalModel2Blockly.g:6564:3: ruleClassDef
            {
             before(grammarAccess.getDomainModelAccess().getClassesClassDefParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleClassDef();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getClassesClassDefParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__ClassesAssignment_7"


    // $ANTLR start "rule__DomainModel__ConstraintsAssignment_8"
    // InternalModel2Blockly.g:6573:1: rule__DomainModel__ConstraintsAssignment_8 : ( ruleConstraintDef ) ;
    public final void rule__DomainModel__ConstraintsAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6577:1: ( ( ruleConstraintDef ) )
            // InternalModel2Blockly.g:6578:2: ( ruleConstraintDef )
            {
            // InternalModel2Blockly.g:6578:2: ( ruleConstraintDef )
            // InternalModel2Blockly.g:6579:3: ruleConstraintDef
            {
             before(grammarAccess.getDomainModelAccess().getConstraintsConstraintDefParserRuleCall_8_0()); 
            pushFollow(FOLLOW_2);
            ruleConstraintDef();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getConstraintsConstraintDefParserRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__ConstraintsAssignment_8"


    // $ANTLR start "rule__DomainModel__ValidationsAssignment_9"
    // InternalModel2Blockly.g:6588:1: rule__DomainModel__ValidationsAssignment_9 : ( ruleValidationDef ) ;
    public final void rule__DomainModel__ValidationsAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6592:1: ( ( ruleValidationDef ) )
            // InternalModel2Blockly.g:6593:2: ( ruleValidationDef )
            {
            // InternalModel2Blockly.g:6593:2: ( ruleValidationDef )
            // InternalModel2Blockly.g:6594:3: ruleValidationDef
            {
             before(grammarAccess.getDomainModelAccess().getValidationsValidationDefParserRuleCall_9_0()); 
            pushFollow(FOLLOW_2);
            ruleValidationDef();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getValidationsValidationDefParserRuleCall_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__ValidationsAssignment_9"


    // $ANTLR start "rule__CategoryDef__NameAssignment_1"
    // InternalModel2Blockly.g:6603:1: rule__CategoryDef__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CategoryDef__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6607:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6608:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:6608:2: ( RULE_ID )
            // InternalModel2Blockly.g:6609:3: RULE_ID
            {
             before(grammarAccess.getCategoryDefAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__NameAssignment_1"


    // $ANTLR start "rule__CategoryDef__LabelAssignment_2_1"
    // InternalModel2Blockly.g:6618:1: rule__CategoryDef__LabelAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__CategoryDef__LabelAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6622:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6623:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6623:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6624:3: RULE_STRING
            {
             before(grammarAccess.getCategoryDefAccess().getLabelSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCategoryDefAccess().getLabelSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__LabelAssignment_2_1"


    // $ANTLR start "rule__CategoryDef__ColourAssignment_3_1"
    // InternalModel2Blockly.g:6633:1: rule__CategoryDef__ColourAssignment_3_1 : ( ruleColourValue ) ;
    public final void rule__CategoryDef__ColourAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6637:1: ( ( ruleColourValue ) )
            // InternalModel2Blockly.g:6638:2: ( ruleColourValue )
            {
            // InternalModel2Blockly.g:6638:2: ( ruleColourValue )
            // InternalModel2Blockly.g:6639:3: ruleColourValue
            {
             before(grammarAccess.getCategoryDefAccess().getColourColourValueParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleColourValue();

            state._fsp--;

             after(grammarAccess.getCategoryDefAccess().getColourColourValueParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__ColourAssignment_3_1"


    // $ANTLR start "rule__CategoryDef__SubcategoriesAssignment_4_1"
    // InternalModel2Blockly.g:6648:1: rule__CategoryDef__SubcategoriesAssignment_4_1 : ( ruleCategoryDef ) ;
    public final void rule__CategoryDef__SubcategoriesAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6652:1: ( ( ruleCategoryDef ) )
            // InternalModel2Blockly.g:6653:2: ( ruleCategoryDef )
            {
            // InternalModel2Blockly.g:6653:2: ( ruleCategoryDef )
            // InternalModel2Blockly.g:6654:3: ruleCategoryDef
            {
             before(grammarAccess.getCategoryDefAccess().getSubcategoriesCategoryDefParserRuleCall_4_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCategoryDef();

            state._fsp--;

             after(grammarAccess.getCategoryDefAccess().getSubcategoriesCategoryDefParserRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CategoryDef__SubcategoriesAssignment_4_1"


    // $ANTLR start "rule__ClassDef__AbstractAssignment_0"
    // InternalModel2Blockly.g:6663:1: rule__ClassDef__AbstractAssignment_0 : ( ( 'abstract' ) ) ;
    public final void rule__ClassDef__AbstractAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6667:1: ( ( ( 'abstract' ) ) )
            // InternalModel2Blockly.g:6668:2: ( ( 'abstract' ) )
            {
            // InternalModel2Blockly.g:6668:2: ( ( 'abstract' ) )
            // InternalModel2Blockly.g:6669:3: ( 'abstract' )
            {
             before(grammarAccess.getClassDefAccess().getAbstractAbstractKeyword_0_0()); 
            // InternalModel2Blockly.g:6670:3: ( 'abstract' )
            // InternalModel2Blockly.g:6671:4: 'abstract'
            {
             before(grammarAccess.getClassDefAccess().getAbstractAbstractKeyword_0_0()); 
            match(input,89,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getAbstractAbstractKeyword_0_0()); 

            }

             after(grammarAccess.getClassDefAccess().getAbstractAbstractKeyword_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__AbstractAssignment_0"


    // $ANTLR start "rule__ClassDef__OutputAssignment_1_0"
    // InternalModel2Blockly.g:6682:1: rule__ClassDef__OutputAssignment_1_0 : ( ( 'output' ) ) ;
    public final void rule__ClassDef__OutputAssignment_1_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6686:1: ( ( ( 'output' ) ) )
            // InternalModel2Blockly.g:6687:2: ( ( 'output' ) )
            {
            // InternalModel2Blockly.g:6687:2: ( ( 'output' ) )
            // InternalModel2Blockly.g:6688:3: ( 'output' )
            {
             before(grammarAccess.getClassDefAccess().getOutputOutputKeyword_1_0_0()); 
            // InternalModel2Blockly.g:6689:3: ( 'output' )
            // InternalModel2Blockly.g:6690:4: 'output'
            {
             before(grammarAccess.getClassDefAccess().getOutputOutputKeyword_1_0_0()); 
            match(input,90,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getOutputOutputKeyword_1_0_0()); 

            }

             after(grammarAccess.getClassDefAccess().getOutputOutputKeyword_1_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__OutputAssignment_1_0"


    // $ANTLR start "rule__ClassDef__OutputTypeAssignment_1_1_1"
    // InternalModel2Blockly.g:6701:1: rule__ClassDef__OutputTypeAssignment_1_1_1 : ( ( RULE_ID ) ) ;
    public final void rule__ClassDef__OutputTypeAssignment_1_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6705:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:6706:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:6706:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6707:3: ( RULE_ID )
            {
             before(grammarAccess.getClassDefAccess().getOutputTypeClassDefCrossReference_1_1_1_0()); 
            // InternalModel2Blockly.g:6708:3: ( RULE_ID )
            // InternalModel2Blockly.g:6709:4: RULE_ID
            {
             before(grammarAccess.getClassDefAccess().getOutputTypeClassDefIDTerminalRuleCall_1_1_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getOutputTypeClassDefIDTerminalRuleCall_1_1_1_0_1()); 

            }

             after(grammarAccess.getClassDefAccess().getOutputTypeClassDefCrossReference_1_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__OutputTypeAssignment_1_1_1"


    // $ANTLR start "rule__ClassDef__NameAssignment_3"
    // InternalModel2Blockly.g:6720:1: rule__ClassDef__NameAssignment_3 : ( RULE_ID ) ;
    public final void rule__ClassDef__NameAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6724:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6725:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:6725:2: ( RULE_ID )
            // InternalModel2Blockly.g:6726:3: RULE_ID
            {
             before(grammarAccess.getClassDefAccess().getNameIDTerminalRuleCall_3_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getNameIDTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__NameAssignment_3"


    // $ANTLR start "rule__ClassDef__SuperClassAssignment_4_1"
    // InternalModel2Blockly.g:6735:1: rule__ClassDef__SuperClassAssignment_4_1 : ( ( RULE_ID ) ) ;
    public final void rule__ClassDef__SuperClassAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6739:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:6740:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:6740:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6741:3: ( RULE_ID )
            {
             before(grammarAccess.getClassDefAccess().getSuperClassClassDefCrossReference_4_1_0()); 
            // InternalModel2Blockly.g:6742:3: ( RULE_ID )
            // InternalModel2Blockly.g:6743:4: RULE_ID
            {
             before(grammarAccess.getClassDefAccess().getSuperClassClassDefIDTerminalRuleCall_4_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getSuperClassClassDefIDTerminalRuleCall_4_1_0_1()); 

            }

             after(grammarAccess.getClassDefAccess().getSuperClassClassDefCrossReference_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__SuperClassAssignment_4_1"


    // $ANTLR start "rule__ClassDef__CategoryAssignment_5_1"
    // InternalModel2Blockly.g:6754:1: rule__ClassDef__CategoryAssignment_5_1 : ( ( RULE_ID ) ) ;
    public final void rule__ClassDef__CategoryAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6758:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:6759:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:6759:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6760:3: ( RULE_ID )
            {
             before(grammarAccess.getClassDefAccess().getCategoryCategoryDefCrossReference_5_1_0()); 
            // InternalModel2Blockly.g:6761:3: ( RULE_ID )
            // InternalModel2Blockly.g:6762:4: RULE_ID
            {
             before(grammarAccess.getClassDefAccess().getCategoryCategoryDefIDTerminalRuleCall_5_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getCategoryCategoryDefIDTerminalRuleCall_5_1_0_1()); 

            }

             after(grammarAccess.getClassDefAccess().getCategoryCategoryDefCrossReference_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__CategoryAssignment_5_1"


    // $ANTLR start "rule__ClassDef__ColourAssignment_6_1"
    // InternalModel2Blockly.g:6773:1: rule__ClassDef__ColourAssignment_6_1 : ( ruleColourValue ) ;
    public final void rule__ClassDef__ColourAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6777:1: ( ( ruleColourValue ) )
            // InternalModel2Blockly.g:6778:2: ( ruleColourValue )
            {
            // InternalModel2Blockly.g:6778:2: ( ruleColourValue )
            // InternalModel2Blockly.g:6779:3: ruleColourValue
            {
             before(grammarAccess.getClassDefAccess().getColourColourValueParserRuleCall_6_1_0()); 
            pushFollow(FOLLOW_2);
            ruleColourValue();

            state._fsp--;

             after(grammarAccess.getClassDefAccess().getColourColourValueParserRuleCall_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__ColourAssignment_6_1"


    // $ANTLR start "rule__ClassDef__LabelAssignment_7_1"
    // InternalModel2Blockly.g:6788:1: rule__ClassDef__LabelAssignment_7_1 : ( RULE_STRING ) ;
    public final void rule__ClassDef__LabelAssignment_7_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6792:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6793:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6793:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6794:3: RULE_STRING
            {
             before(grammarAccess.getClassDefAccess().getLabelSTRINGTerminalRuleCall_7_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getLabelSTRINGTerminalRuleCall_7_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__LabelAssignment_7_1"


    // $ANTLR start "rule__ClassDef__Message0Assignment_8_1"
    // InternalModel2Blockly.g:6803:1: rule__ClassDef__Message0Assignment_8_1 : ( RULE_STRING ) ;
    public final void rule__ClassDef__Message0Assignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6807:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6808:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6808:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6809:3: RULE_STRING
            {
             before(grammarAccess.getClassDefAccess().getMessage0STRINGTerminalRuleCall_8_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getMessage0STRINGTerminalRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__Message0Assignment_8_1"


    // $ANTLR start "rule__ClassDef__TooltipAssignment_9_1"
    // InternalModel2Blockly.g:6818:1: rule__ClassDef__TooltipAssignment_9_1 : ( RULE_STRING ) ;
    public final void rule__ClassDef__TooltipAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6822:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6823:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6823:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6824:3: RULE_STRING
            {
             before(grammarAccess.getClassDefAccess().getTooltipSTRINGTerminalRuleCall_9_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getTooltipSTRINGTerminalRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__TooltipAssignment_9_1"


    // $ANTLR start "rule__ClassDef__HelpUrlAssignment_10_1"
    // InternalModel2Blockly.g:6833:1: rule__ClassDef__HelpUrlAssignment_10_1 : ( RULE_STRING ) ;
    public final void rule__ClassDef__HelpUrlAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6837:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6838:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6838:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6839:3: RULE_STRING
            {
             before(grammarAccess.getClassDefAccess().getHelpUrlSTRINGTerminalRuleCall_10_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getHelpUrlSTRINGTerminalRuleCall_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__HelpUrlAssignment_10_1"


    // $ANTLR start "rule__ClassDef__InputsInlineAssignment_11_1"
    // InternalModel2Blockly.g:6848:1: rule__ClassDef__InputsInlineAssignment_11_1 : ( ruleBoolVal ) ;
    public final void rule__ClassDef__InputsInlineAssignment_11_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6852:1: ( ( ruleBoolVal ) )
            // InternalModel2Blockly.g:6853:2: ( ruleBoolVal )
            {
            // InternalModel2Blockly.g:6853:2: ( ruleBoolVal )
            // InternalModel2Blockly.g:6854:3: ruleBoolVal
            {
             before(grammarAccess.getClassDefAccess().getInputsInlineBoolValEnumRuleCall_11_1_0()); 
            pushFollow(FOLLOW_2);
            ruleBoolVal();

            state._fsp--;

             after(grammarAccess.getClassDefAccess().getInputsInlineBoolValEnumRuleCall_11_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__InputsInlineAssignment_11_1"


    // $ANTLR start "rule__ClassDef__InlineAssignment_12"
    // InternalModel2Blockly.g:6863:1: rule__ClassDef__InlineAssignment_12 : ( ( 'inline' ) ) ;
    public final void rule__ClassDef__InlineAssignment_12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6867:1: ( ( ( 'inline' ) ) )
            // InternalModel2Blockly.g:6868:2: ( ( 'inline' ) )
            {
            // InternalModel2Blockly.g:6868:2: ( ( 'inline' ) )
            // InternalModel2Blockly.g:6869:3: ( 'inline' )
            {
             before(grammarAccess.getClassDefAccess().getInlineInlineKeyword_12_0()); 
            // InternalModel2Blockly.g:6870:3: ( 'inline' )
            // InternalModel2Blockly.g:6871:4: 'inline'
            {
             before(grammarAccess.getClassDefAccess().getInlineInlineKeyword_12_0()); 
            match(input,91,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getInlineInlineKeyword_12_0()); 

            }

             after(grammarAccess.getClassDefAccess().getInlineInlineKeyword_12_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__InlineAssignment_12"


    // $ANTLR start "rule__ClassDef__CodeTemplateAssignment_13_1"
    // InternalModel2Blockly.g:6882:1: rule__ClassDef__CodeTemplateAssignment_13_1 : ( RULE_STRING ) ;
    public final void rule__ClassDef__CodeTemplateAssignment_13_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6886:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6887:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6887:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6888:3: RULE_STRING
            {
             before(grammarAccess.getClassDefAccess().getCodeTemplateSTRINGTerminalRuleCall_13_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassDefAccess().getCodeTemplateSTRINGTerminalRuleCall_13_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__CodeTemplateAssignment_13_1"


    // $ANTLR start "rule__ClassDef__FeaturesAssignment_15"
    // InternalModel2Blockly.g:6897:1: rule__ClassDef__FeaturesAssignment_15 : ( ruleFeature ) ;
    public final void rule__ClassDef__FeaturesAssignment_15() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6901:1: ( ( ruleFeature ) )
            // InternalModel2Blockly.g:6902:2: ( ruleFeature )
            {
            // InternalModel2Blockly.g:6902:2: ( ruleFeature )
            // InternalModel2Blockly.g:6903:3: ruleFeature
            {
             before(grammarAccess.getClassDefAccess().getFeaturesFeatureParserRuleCall_15_0()); 
            pushFollow(FOLLOW_2);
            ruleFeature();

            state._fsp--;

             after(grammarAccess.getClassDefAccess().getFeaturesFeatureParserRuleCall_15_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassDef__FeaturesAssignment_15"


    // $ANTLR start "rule__Attribute__NameAssignment_1"
    // InternalModel2Blockly.g:6912:1: rule__Attribute__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Attribute__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6916:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:6917:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:6917:2: ( RULE_ID )
            // InternalModel2Blockly.g:6918:3: RULE_ID
            {
             before(grammarAccess.getAttributeAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__NameAssignment_1"


    // $ANTLR start "rule__Attribute__TypeAssignment_3"
    // InternalModel2Blockly.g:6927:1: rule__Attribute__TypeAssignment_3 : ( ruleAttributeType ) ;
    public final void rule__Attribute__TypeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6931:1: ( ( ruleAttributeType ) )
            // InternalModel2Blockly.g:6932:2: ( ruleAttributeType )
            {
            // InternalModel2Blockly.g:6932:2: ( ruleAttributeType )
            // InternalModel2Blockly.g:6933:3: ruleAttributeType
            {
             before(grammarAccess.getAttributeAccess().getTypeAttributeTypeParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleAttributeType();

            state._fsp--;

             after(grammarAccess.getAttributeAccess().getTypeAttributeTypeParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__TypeAssignment_3"


    // $ANTLR start "rule__Attribute__CardinalityAssignment_4"
    // InternalModel2Blockly.g:6942:1: rule__Attribute__CardinalityAssignment_4 : ( ruleCardinality ) ;
    public final void rule__Attribute__CardinalityAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6946:1: ( ( ruleCardinality ) )
            // InternalModel2Blockly.g:6947:2: ( ruleCardinality )
            {
            // InternalModel2Blockly.g:6947:2: ( ruleCardinality )
            // InternalModel2Blockly.g:6948:3: ruleCardinality
            {
             before(grammarAccess.getAttributeAccess().getCardinalityCardinalityParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleCardinality();

            state._fsp--;

             after(grammarAccess.getAttributeAccess().getCardinalityCardinalityParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__CardinalityAssignment_4"


    // $ANTLR start "rule__Attribute__DefaultValueAssignment_5_1"
    // InternalModel2Blockly.g:6957:1: rule__Attribute__DefaultValueAssignment_5_1 : ( RULE_STRING ) ;
    public final void rule__Attribute__DefaultValueAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6961:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6962:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6962:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6963:3: RULE_STRING
            {
             before(grammarAccess.getAttributeAccess().getDefaultValueSTRINGTerminalRuleCall_5_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getDefaultValueSTRINGTerminalRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__DefaultValueAssignment_5_1"


    // $ANTLR start "rule__Attribute__MinAssignment_6_1"
    // InternalModel2Blockly.g:6972:1: rule__Attribute__MinAssignment_6_1 : ( RULE_STRING ) ;
    public final void rule__Attribute__MinAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6976:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6977:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6977:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6978:3: RULE_STRING
            {
             before(grammarAccess.getAttributeAccess().getMinSTRINGTerminalRuleCall_6_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getMinSTRINGTerminalRuleCall_6_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__MinAssignment_6_1"


    // $ANTLR start "rule__Attribute__MaxAssignment_7_1"
    // InternalModel2Blockly.g:6987:1: rule__Attribute__MaxAssignment_7_1 : ( RULE_STRING ) ;
    public final void rule__Attribute__MaxAssignment_7_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:6991:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:6992:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:6992:2: ( RULE_STRING )
            // InternalModel2Blockly.g:6993:3: RULE_STRING
            {
             before(grammarAccess.getAttributeAccess().getMaxSTRINGTerminalRuleCall_7_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getMaxSTRINGTerminalRuleCall_7_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__MaxAssignment_7_1"


    // $ANTLR start "rule__Attribute__ImageUrlAssignment_8_1"
    // InternalModel2Blockly.g:7002:1: rule__Attribute__ImageUrlAssignment_8_1 : ( RULE_STRING ) ;
    public final void rule__Attribute__ImageUrlAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7006:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7007:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7007:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7008:3: RULE_STRING
            {
             before(grammarAccess.getAttributeAccess().getImageUrlSTRINGTerminalRuleCall_8_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getImageUrlSTRINGTerminalRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__ImageUrlAssignment_8_1"


    // $ANTLR start "rule__Attribute__ImageWidthAssignment_9_1"
    // InternalModel2Blockly.g:7017:1: rule__Attribute__ImageWidthAssignment_9_1 : ( RULE_INT ) ;
    public final void rule__Attribute__ImageWidthAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7021:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7022:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7022:2: ( RULE_INT )
            // InternalModel2Blockly.g:7023:3: RULE_INT
            {
             before(grammarAccess.getAttributeAccess().getImageWidthINTTerminalRuleCall_9_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getImageWidthINTTerminalRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__ImageWidthAssignment_9_1"


    // $ANTLR start "rule__Attribute__ImageHeightAssignment_10_1"
    // InternalModel2Blockly.g:7032:1: rule__Attribute__ImageHeightAssignment_10_1 : ( RULE_INT ) ;
    public final void rule__Attribute__ImageHeightAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7036:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7037:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7037:2: ( RULE_INT )
            // InternalModel2Blockly.g:7038:3: RULE_INT
            {
             before(grammarAccess.getAttributeAccess().getImageHeightINTTerminalRuleCall_10_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getImageHeightINTTerminalRuleCall_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__ImageHeightAssignment_10_1"


    // $ANTLR start "rule__Attribute__ImageAltAssignment_11_1"
    // InternalModel2Blockly.g:7047:1: rule__Attribute__ImageAltAssignment_11_1 : ( RULE_STRING ) ;
    public final void rule__Attribute__ImageAltAssignment_11_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7051:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7052:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7052:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7053:3: RULE_STRING
            {
             before(grammarAccess.getAttributeAccess().getImageAltSTRINGTerminalRuleCall_11_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getImageAltSTRINGTerminalRuleCall_11_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__ImageAltAssignment_11_1"


    // $ANTLR start "rule__Attribute__RequiredAssignment_12"
    // InternalModel2Blockly.g:7062:1: rule__Attribute__RequiredAssignment_12 : ( ( 'required' ) ) ;
    public final void rule__Attribute__RequiredAssignment_12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7066:1: ( ( ( 'required' ) ) )
            // InternalModel2Blockly.g:7067:2: ( ( 'required' ) )
            {
            // InternalModel2Blockly.g:7067:2: ( ( 'required' ) )
            // InternalModel2Blockly.g:7068:3: ( 'required' )
            {
             before(grammarAccess.getAttributeAccess().getRequiredRequiredKeyword_12_0()); 
            // InternalModel2Blockly.g:7069:3: ( 'required' )
            // InternalModel2Blockly.g:7070:4: 'required'
            {
             before(grammarAccess.getAttributeAccess().getRequiredRequiredKeyword_12_0()); 
            match(input,92,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getRequiredRequiredKeyword_12_0()); 

            }

             after(grammarAccess.getAttributeAccess().getRequiredRequiredKeyword_12_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__RequiredAssignment_12"


    // $ANTLR start "rule__Attribute__IdAssignment_13"
    // InternalModel2Blockly.g:7081:1: rule__Attribute__IdAssignment_13 : ( ( 'modelId' ) ) ;
    public final void rule__Attribute__IdAssignment_13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7085:1: ( ( ( 'modelId' ) ) )
            // InternalModel2Blockly.g:7086:2: ( ( 'modelId' ) )
            {
            // InternalModel2Blockly.g:7086:2: ( ( 'modelId' ) )
            // InternalModel2Blockly.g:7087:3: ( 'modelId' )
            {
             before(grammarAccess.getAttributeAccess().getIdModelIdKeyword_13_0()); 
            // InternalModel2Blockly.g:7088:3: ( 'modelId' )
            // InternalModel2Blockly.g:7089:4: 'modelId'
            {
             before(grammarAccess.getAttributeAccess().getIdModelIdKeyword_13_0()); 
            match(input,93,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getIdModelIdKeyword_13_0()); 

            }

             after(grammarAccess.getAttributeAccess().getIdModelIdKeyword_13_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__IdAssignment_13"


    // $ANTLR start "rule__Attribute__UniqueAssignment_14"
    // InternalModel2Blockly.g:7100:1: rule__Attribute__UniqueAssignment_14 : ( ( 'unique' ) ) ;
    public final void rule__Attribute__UniqueAssignment_14() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7104:1: ( ( ( 'unique' ) ) )
            // InternalModel2Blockly.g:7105:2: ( ( 'unique' ) )
            {
            // InternalModel2Blockly.g:7105:2: ( ( 'unique' ) )
            // InternalModel2Blockly.g:7106:3: ( 'unique' )
            {
             before(grammarAccess.getAttributeAccess().getUniqueUniqueKeyword_14_0()); 
            // InternalModel2Blockly.g:7107:3: ( 'unique' )
            // InternalModel2Blockly.g:7108:4: 'unique'
            {
             before(grammarAccess.getAttributeAccess().getUniqueUniqueKeyword_14_0()); 
            match(input,94,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getUniqueUniqueKeyword_14_0()); 

            }

             after(grammarAccess.getAttributeAccess().getUniqueUniqueKeyword_14_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__UniqueAssignment_14"


    // $ANTLR start "rule__Attribute__NonUniqueAssignment_15"
    // InternalModel2Blockly.g:7119:1: rule__Attribute__NonUniqueAssignment_15 : ( ( 'nonUnique' ) ) ;
    public final void rule__Attribute__NonUniqueAssignment_15() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7123:1: ( ( ( 'nonUnique' ) ) )
            // InternalModel2Blockly.g:7124:2: ( ( 'nonUnique' ) )
            {
            // InternalModel2Blockly.g:7124:2: ( ( 'nonUnique' ) )
            // InternalModel2Blockly.g:7125:3: ( 'nonUnique' )
            {
             before(grammarAccess.getAttributeAccess().getNonUniqueNonUniqueKeyword_15_0()); 
            // InternalModel2Blockly.g:7126:3: ( 'nonUnique' )
            // InternalModel2Blockly.g:7127:4: 'nonUnique'
            {
             before(grammarAccess.getAttributeAccess().getNonUniqueNonUniqueKeyword_15_0()); 
            match(input,95,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getNonUniqueNonUniqueKeyword_15_0()); 

            }

             after(grammarAccess.getAttributeAccess().getNonUniqueNonUniqueKeyword_15_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__NonUniqueAssignment_15"


    // $ANTLR start "rule__Attribute__OrderedAssignment_16"
    // InternalModel2Blockly.g:7138:1: rule__Attribute__OrderedAssignment_16 : ( ( 'ordered' ) ) ;
    public final void rule__Attribute__OrderedAssignment_16() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7142:1: ( ( ( 'ordered' ) ) )
            // InternalModel2Blockly.g:7143:2: ( ( 'ordered' ) )
            {
            // InternalModel2Blockly.g:7143:2: ( ( 'ordered' ) )
            // InternalModel2Blockly.g:7144:3: ( 'ordered' )
            {
             before(grammarAccess.getAttributeAccess().getOrderedOrderedKeyword_16_0()); 
            // InternalModel2Blockly.g:7145:3: ( 'ordered' )
            // InternalModel2Blockly.g:7146:4: 'ordered'
            {
             before(grammarAccess.getAttributeAccess().getOrderedOrderedKeyword_16_0()); 
            match(input,96,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getOrderedOrderedKeyword_16_0()); 

            }

             after(grammarAccess.getAttributeAccess().getOrderedOrderedKeyword_16_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__OrderedAssignment_16"


    // $ANTLR start "rule__Attribute__UnorderedAssignment_17"
    // InternalModel2Blockly.g:7157:1: rule__Attribute__UnorderedAssignment_17 : ( ( 'unordered' ) ) ;
    public final void rule__Attribute__UnorderedAssignment_17() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7161:1: ( ( ( 'unordered' ) ) )
            // InternalModel2Blockly.g:7162:2: ( ( 'unordered' ) )
            {
            // InternalModel2Blockly.g:7162:2: ( ( 'unordered' ) )
            // InternalModel2Blockly.g:7163:3: ( 'unordered' )
            {
             before(grammarAccess.getAttributeAccess().getUnorderedUnorderedKeyword_17_0()); 
            // InternalModel2Blockly.g:7164:3: ( 'unordered' )
            // InternalModel2Blockly.g:7165:4: 'unordered'
            {
             before(grammarAccess.getAttributeAccess().getUnorderedUnorderedKeyword_17_0()); 
            match(input,97,FOLLOW_2); 
             after(grammarAccess.getAttributeAccess().getUnorderedUnorderedKeyword_17_0()); 

            }

             after(grammarAccess.getAttributeAccess().getUnorderedUnorderedKeyword_17_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__UnorderedAssignment_17"


    // $ANTLR start "rule__Attribute__UiAssignment_18"
    // InternalModel2Blockly.g:7176:1: rule__Attribute__UiAssignment_18 : ( ruleUiOptions ) ;
    public final void rule__Attribute__UiAssignment_18() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7180:1: ( ( ruleUiOptions ) )
            // InternalModel2Blockly.g:7181:2: ( ruleUiOptions )
            {
            // InternalModel2Blockly.g:7181:2: ( ruleUiOptions )
            // InternalModel2Blockly.g:7182:3: ruleUiOptions
            {
             before(grammarAccess.getAttributeAccess().getUiUiOptionsParserRuleCall_18_0()); 
            pushFollow(FOLLOW_2);
            ruleUiOptions();

            state._fsp--;

             after(grammarAccess.getAttributeAccess().getUiUiOptionsParserRuleCall_18_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Attribute__UiAssignment_18"


    // $ANTLR start "rule__Containment__TypeAssignment_1"
    // InternalModel2Blockly.g:7191:1: rule__Containment__TypeAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__Containment__TypeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7195:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7196:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7196:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7197:3: ( RULE_ID )
            {
             before(grammarAccess.getContainmentAccess().getTypeClassDefCrossReference_1_0()); 
            // InternalModel2Blockly.g:7198:3: ( RULE_ID )
            // InternalModel2Blockly.g:7199:4: RULE_ID
            {
             before(grammarAccess.getContainmentAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getContainmentAccess().getTypeClassDefCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__TypeAssignment_1"


    // $ANTLR start "rule__Containment__NameAssignment_2"
    // InternalModel2Blockly.g:7210:1: rule__Containment__NameAssignment_2 : ( RULE_ID ) ;
    public final void rule__Containment__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7214:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7215:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7215:2: ( RULE_ID )
            // InternalModel2Blockly.g:7216:3: RULE_ID
            {
             before(grammarAccess.getContainmentAccess().getNameIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getNameIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__NameAssignment_2"


    // $ANTLR start "rule__Containment__LowerAssignment_3_1"
    // InternalModel2Blockly.g:7225:1: rule__Containment__LowerAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__Containment__LowerAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7229:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7230:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7230:2: ( RULE_INT )
            // InternalModel2Blockly.g:7231:3: RULE_INT
            {
             before(grammarAccess.getContainmentAccess().getLowerINTTerminalRuleCall_3_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getLowerINTTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__LowerAssignment_3_1"


    // $ANTLR start "rule__Containment__UpperAssignment_3_3"
    // InternalModel2Blockly.g:7240:1: rule__Containment__UpperAssignment_3_3 : ( RULE_INT ) ;
    public final void rule__Containment__UpperAssignment_3_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7244:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7245:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7245:2: ( RULE_INT )
            // InternalModel2Blockly.g:7246:3: RULE_INT
            {
             before(grammarAccess.getContainmentAccess().getUpperINTTerminalRuleCall_3_3_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getContainmentAccess().getUpperINTTerminalRuleCall_3_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__UpperAssignment_3_3"


    // $ANTLR start "rule__Containment__UiAssignment_4"
    // InternalModel2Blockly.g:7255:1: rule__Containment__UiAssignment_4 : ( ruleUiOptions ) ;
    public final void rule__Containment__UiAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7259:1: ( ( ruleUiOptions ) )
            // InternalModel2Blockly.g:7260:2: ( ruleUiOptions )
            {
            // InternalModel2Blockly.g:7260:2: ( ruleUiOptions )
            // InternalModel2Blockly.g:7261:3: ruleUiOptions
            {
             before(grammarAccess.getContainmentAccess().getUiUiOptionsParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleUiOptions();

            state._fsp--;

             after(grammarAccess.getContainmentAccess().getUiUiOptionsParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Containment__UiAssignment_4"


    // $ANTLR start "rule__Reference__TypeAssignment_1"
    // InternalModel2Blockly.g:7270:1: rule__Reference__TypeAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__Reference__TypeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7274:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7275:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7275:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7276:3: ( RULE_ID )
            {
             before(grammarAccess.getReferenceAccess().getTypeClassDefCrossReference_1_0()); 
            // InternalModel2Blockly.g:7277:3: ( RULE_ID )
            // InternalModel2Blockly.g:7278:4: RULE_ID
            {
             before(grammarAccess.getReferenceAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getReferenceAccess().getTypeClassDefCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__TypeAssignment_1"


    // $ANTLR start "rule__Reference__NameAssignment_2"
    // InternalModel2Blockly.g:7289:1: rule__Reference__NameAssignment_2 : ( RULE_ID ) ;
    public final void rule__Reference__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7293:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7294:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7294:2: ( RULE_ID )
            // InternalModel2Blockly.g:7295:3: RULE_ID
            {
             before(grammarAccess.getReferenceAccess().getNameIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getNameIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__NameAssignment_2"


    // $ANTLR start "rule__Reference__CardinalityAssignment_3"
    // InternalModel2Blockly.g:7304:1: rule__Reference__CardinalityAssignment_3 : ( ruleCardinality ) ;
    public final void rule__Reference__CardinalityAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7308:1: ( ( ruleCardinality ) )
            // InternalModel2Blockly.g:7309:2: ( ruleCardinality )
            {
            // InternalModel2Blockly.g:7309:2: ( ruleCardinality )
            // InternalModel2Blockly.g:7310:3: ruleCardinality
            {
             before(grammarAccess.getReferenceAccess().getCardinalityCardinalityParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleCardinality();

            state._fsp--;

             after(grammarAccess.getReferenceAccess().getCardinalityCardinalityParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__CardinalityAssignment_3"


    // $ANTLR start "rule__Reference__OppositeNameAssignment_4_1"
    // InternalModel2Blockly.g:7319:1: rule__Reference__OppositeNameAssignment_4_1 : ( RULE_ID ) ;
    public final void rule__Reference__OppositeNameAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7323:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7324:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7324:2: ( RULE_ID )
            // InternalModel2Blockly.g:7325:3: RULE_ID
            {
             before(grammarAccess.getReferenceAccess().getOppositeNameIDTerminalRuleCall_4_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getOppositeNameIDTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__OppositeNameAssignment_4_1"


    // $ANTLR start "rule__Reference__RequiredAssignment_5"
    // InternalModel2Blockly.g:7334:1: rule__Reference__RequiredAssignment_5 : ( ( 'required' ) ) ;
    public final void rule__Reference__RequiredAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7338:1: ( ( ( 'required' ) ) )
            // InternalModel2Blockly.g:7339:2: ( ( 'required' ) )
            {
            // InternalModel2Blockly.g:7339:2: ( ( 'required' ) )
            // InternalModel2Blockly.g:7340:3: ( 'required' )
            {
             before(grammarAccess.getReferenceAccess().getRequiredRequiredKeyword_5_0()); 
            // InternalModel2Blockly.g:7341:3: ( 'required' )
            // InternalModel2Blockly.g:7342:4: 'required'
            {
             before(grammarAccess.getReferenceAccess().getRequiredRequiredKeyword_5_0()); 
            match(input,92,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getRequiredRequiredKeyword_5_0()); 

            }

             after(grammarAccess.getReferenceAccess().getRequiredRequiredKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__RequiredAssignment_5"


    // $ANTLR start "rule__Reference__UniqueAssignment_6"
    // InternalModel2Blockly.g:7353:1: rule__Reference__UniqueAssignment_6 : ( ( 'unique' ) ) ;
    public final void rule__Reference__UniqueAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7357:1: ( ( ( 'unique' ) ) )
            // InternalModel2Blockly.g:7358:2: ( ( 'unique' ) )
            {
            // InternalModel2Blockly.g:7358:2: ( ( 'unique' ) )
            // InternalModel2Blockly.g:7359:3: ( 'unique' )
            {
             before(grammarAccess.getReferenceAccess().getUniqueUniqueKeyword_6_0()); 
            // InternalModel2Blockly.g:7360:3: ( 'unique' )
            // InternalModel2Blockly.g:7361:4: 'unique'
            {
             before(grammarAccess.getReferenceAccess().getUniqueUniqueKeyword_6_0()); 
            match(input,94,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getUniqueUniqueKeyword_6_0()); 

            }

             after(grammarAccess.getReferenceAccess().getUniqueUniqueKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__UniqueAssignment_6"


    // $ANTLR start "rule__Reference__NonUniqueAssignment_7"
    // InternalModel2Blockly.g:7372:1: rule__Reference__NonUniqueAssignment_7 : ( ( 'nonUnique' ) ) ;
    public final void rule__Reference__NonUniqueAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7376:1: ( ( ( 'nonUnique' ) ) )
            // InternalModel2Blockly.g:7377:2: ( ( 'nonUnique' ) )
            {
            // InternalModel2Blockly.g:7377:2: ( ( 'nonUnique' ) )
            // InternalModel2Blockly.g:7378:3: ( 'nonUnique' )
            {
             before(grammarAccess.getReferenceAccess().getNonUniqueNonUniqueKeyword_7_0()); 
            // InternalModel2Blockly.g:7379:3: ( 'nonUnique' )
            // InternalModel2Blockly.g:7380:4: 'nonUnique'
            {
             before(grammarAccess.getReferenceAccess().getNonUniqueNonUniqueKeyword_7_0()); 
            match(input,95,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getNonUniqueNonUniqueKeyword_7_0()); 

            }

             after(grammarAccess.getReferenceAccess().getNonUniqueNonUniqueKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__NonUniqueAssignment_7"


    // $ANTLR start "rule__Reference__OrderedAssignment_8"
    // InternalModel2Blockly.g:7391:1: rule__Reference__OrderedAssignment_8 : ( ( 'ordered' ) ) ;
    public final void rule__Reference__OrderedAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7395:1: ( ( ( 'ordered' ) ) )
            // InternalModel2Blockly.g:7396:2: ( ( 'ordered' ) )
            {
            // InternalModel2Blockly.g:7396:2: ( ( 'ordered' ) )
            // InternalModel2Blockly.g:7397:3: ( 'ordered' )
            {
             before(grammarAccess.getReferenceAccess().getOrderedOrderedKeyword_8_0()); 
            // InternalModel2Blockly.g:7398:3: ( 'ordered' )
            // InternalModel2Blockly.g:7399:4: 'ordered'
            {
             before(grammarAccess.getReferenceAccess().getOrderedOrderedKeyword_8_0()); 
            match(input,96,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getOrderedOrderedKeyword_8_0()); 

            }

             after(grammarAccess.getReferenceAccess().getOrderedOrderedKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__OrderedAssignment_8"


    // $ANTLR start "rule__Reference__UnorderedAssignment_9"
    // InternalModel2Blockly.g:7410:1: rule__Reference__UnorderedAssignment_9 : ( ( 'unordered' ) ) ;
    public final void rule__Reference__UnorderedAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7414:1: ( ( ( 'unordered' ) ) )
            // InternalModel2Blockly.g:7415:2: ( ( 'unordered' ) )
            {
            // InternalModel2Blockly.g:7415:2: ( ( 'unordered' ) )
            // InternalModel2Blockly.g:7416:3: ( 'unordered' )
            {
             before(grammarAccess.getReferenceAccess().getUnorderedUnorderedKeyword_9_0()); 
            // InternalModel2Blockly.g:7417:3: ( 'unordered' )
            // InternalModel2Blockly.g:7418:4: 'unordered'
            {
             before(grammarAccess.getReferenceAccess().getUnorderedUnorderedKeyword_9_0()); 
            match(input,97,FOLLOW_2); 
             after(grammarAccess.getReferenceAccess().getUnorderedUnorderedKeyword_9_0()); 

            }

             after(grammarAccess.getReferenceAccess().getUnorderedUnorderedKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__UnorderedAssignment_9"


    // $ANTLR start "rule__Reference__UiAssignment_10"
    // InternalModel2Blockly.g:7429:1: rule__Reference__UiAssignment_10 : ( ruleUiOptions ) ;
    public final void rule__Reference__UiAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7433:1: ( ( ruleUiOptions ) )
            // InternalModel2Blockly.g:7434:2: ( ruleUiOptions )
            {
            // InternalModel2Blockly.g:7434:2: ( ruleUiOptions )
            // InternalModel2Blockly.g:7435:3: ruleUiOptions
            {
             before(grammarAccess.getReferenceAccess().getUiUiOptionsParserRuleCall_10_0()); 
            pushFollow(FOLLOW_2);
            ruleUiOptions();

            state._fsp--;

             after(grammarAccess.getReferenceAccess().getUiUiOptionsParserRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Reference__UiAssignment_10"


    // $ANTLR start "rule__ValueInput__TypeAssignment_1"
    // InternalModel2Blockly.g:7444:1: rule__ValueInput__TypeAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__ValueInput__TypeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7448:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7449:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7449:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7450:3: ( RULE_ID )
            {
             before(grammarAccess.getValueInputAccess().getTypeClassDefCrossReference_1_0()); 
            // InternalModel2Blockly.g:7451:3: ( RULE_ID )
            // InternalModel2Blockly.g:7452:4: RULE_ID
            {
             before(grammarAccess.getValueInputAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getValueInputAccess().getTypeClassDefIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getValueInputAccess().getTypeClassDefCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__TypeAssignment_1"


    // $ANTLR start "rule__ValueInput__NameAssignment_2"
    // InternalModel2Blockly.g:7463:1: rule__ValueInput__NameAssignment_2 : ( RULE_ID ) ;
    public final void rule__ValueInput__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7467:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7468:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7468:2: ( RULE_ID )
            // InternalModel2Blockly.g:7469:3: RULE_ID
            {
             before(grammarAccess.getValueInputAccess().getNameIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getValueInputAccess().getNameIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__NameAssignment_2"


    // $ANTLR start "rule__ValueInput__ShadowTypeAssignment_3_1"
    // InternalModel2Blockly.g:7478:1: rule__ValueInput__ShadowTypeAssignment_3_1 : ( ( RULE_ID ) ) ;
    public final void rule__ValueInput__ShadowTypeAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7482:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7483:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7483:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7484:3: ( RULE_ID )
            {
             before(grammarAccess.getValueInputAccess().getShadowTypeClassDefCrossReference_3_1_0()); 
            // InternalModel2Blockly.g:7485:3: ( RULE_ID )
            // InternalModel2Blockly.g:7486:4: RULE_ID
            {
             before(grammarAccess.getValueInputAccess().getShadowTypeClassDefIDTerminalRuleCall_3_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getValueInputAccess().getShadowTypeClassDefIDTerminalRuleCall_3_1_0_1()); 

            }

             after(grammarAccess.getValueInputAccess().getShadowTypeClassDefCrossReference_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__ShadowTypeAssignment_3_1"


    // $ANTLR start "rule__ValueInput__UiAssignment_4"
    // InternalModel2Blockly.g:7497:1: rule__ValueInput__UiAssignment_4 : ( ruleUiOptions ) ;
    public final void rule__ValueInput__UiAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7501:1: ( ( ruleUiOptions ) )
            // InternalModel2Blockly.g:7502:2: ( ruleUiOptions )
            {
            // InternalModel2Blockly.g:7502:2: ( ruleUiOptions )
            // InternalModel2Blockly.g:7503:3: ruleUiOptions
            {
             before(grammarAccess.getValueInputAccess().getUiUiOptionsParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleUiOptions();

            state._fsp--;

             after(grammarAccess.getValueInputAccess().getUiUiOptionsParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueInput__UiAssignment_4"


    // $ANTLR start "rule__Cardinality__LowerAssignment_1"
    // InternalModel2Blockly.g:7512:1: rule__Cardinality__LowerAssignment_1 : ( RULE_INT ) ;
    public final void rule__Cardinality__LowerAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7516:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7517:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7517:2: ( RULE_INT )
            // InternalModel2Blockly.g:7518:3: RULE_INT
            {
             before(grammarAccess.getCardinalityAccess().getLowerINTTerminalRuleCall_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCardinalityAccess().getLowerINTTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__LowerAssignment_1"


    // $ANTLR start "rule__Cardinality__UpperAssignment_3"
    // InternalModel2Blockly.g:7527:1: rule__Cardinality__UpperAssignment_3 : ( RULE_INT ) ;
    public final void rule__Cardinality__UpperAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7531:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7532:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7532:2: ( RULE_INT )
            // InternalModel2Blockly.g:7533:3: RULE_INT
            {
             before(grammarAccess.getCardinalityAccess().getUpperINTTerminalRuleCall_3_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCardinalityAccess().getUpperINTTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Cardinality__UpperAssignment_3"


    // $ANTLR start "rule__UiOptions__WidgetAssignment_0_1"
    // InternalModel2Blockly.g:7542:1: rule__UiOptions__WidgetAssignment_0_1 : ( ruleUiWidget ) ;
    public final void rule__UiOptions__WidgetAssignment_0_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7546:1: ( ( ruleUiWidget ) )
            // InternalModel2Blockly.g:7547:2: ( ruleUiWidget )
            {
            // InternalModel2Blockly.g:7547:2: ( ruleUiWidget )
            // InternalModel2Blockly.g:7548:3: ruleUiWidget
            {
             before(grammarAccess.getUiOptionsAccess().getWidgetUiWidgetEnumRuleCall_0_1_0()); 
            pushFollow(FOLLOW_2);
            ruleUiWidget();

            state._fsp--;

             after(grammarAccess.getUiOptionsAccess().getWidgetUiWidgetEnumRuleCall_0_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__WidgetAssignment_0_1"


    // $ANTLR start "rule__UiOptions__UiLabelAssignment_1_1"
    // InternalModel2Blockly.g:7557:1: rule__UiOptions__UiLabelAssignment_1_1 : ( RULE_STRING ) ;
    public final void rule__UiOptions__UiLabelAssignment_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7561:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7562:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7562:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7563:3: RULE_STRING
            {
             before(grammarAccess.getUiOptionsAccess().getUiLabelSTRINGTerminalRuleCall_1_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getUiLabelSTRINGTerminalRuleCall_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__UiLabelAssignment_1_1"


    // $ANTLR start "rule__UiOptions__HelpAssignment_2_1"
    // InternalModel2Blockly.g:7572:1: rule__UiOptions__HelpAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__UiOptions__HelpAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7576:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7577:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7577:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7578:3: RULE_STRING
            {
             before(grammarAccess.getUiOptionsAccess().getHelpSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getHelpSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__HelpAssignment_2_1"


    // $ANTLR start "rule__UiOptions__PlaceholderAssignment_3_1"
    // InternalModel2Blockly.g:7587:1: rule__UiOptions__PlaceholderAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__UiOptions__PlaceholderAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7591:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7592:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7592:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7593:3: RULE_STRING
            {
             before(grammarAccess.getUiOptionsAccess().getPlaceholderSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getPlaceholderSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__PlaceholderAssignment_3_1"


    // $ANTLR start "rule__UiOptions__GroupAssignment_4_1"
    // InternalModel2Blockly.g:7602:1: rule__UiOptions__GroupAssignment_4_1 : ( RULE_STRING ) ;
    public final void rule__UiOptions__GroupAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7606:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7607:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7607:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7608:3: RULE_STRING
            {
             before(grammarAccess.getUiOptionsAccess().getGroupSTRINGTerminalRuleCall_4_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getGroupSTRINGTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__GroupAssignment_4_1"


    // $ANTLR start "rule__UiOptions__OrderAssignment_5_1"
    // InternalModel2Blockly.g:7617:1: rule__UiOptions__OrderAssignment_5_1 : ( RULE_INT ) ;
    public final void rule__UiOptions__OrderAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7621:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7622:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7622:2: ( RULE_INT )
            // InternalModel2Blockly.g:7623:3: RULE_INT
            {
             before(grammarAccess.getUiOptionsAccess().getOrderINTTerminalRuleCall_5_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getOrderINTTerminalRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__OrderAssignment_5_1"


    // $ANTLR start "rule__UiOptions__UiReadonlyAssignment_6"
    // InternalModel2Blockly.g:7632:1: rule__UiOptions__UiReadonlyAssignment_6 : ( ( 'readonly' ) ) ;
    public final void rule__UiOptions__UiReadonlyAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7636:1: ( ( ( 'readonly' ) ) )
            // InternalModel2Blockly.g:7637:2: ( ( 'readonly' ) )
            {
            // InternalModel2Blockly.g:7637:2: ( ( 'readonly' ) )
            // InternalModel2Blockly.g:7638:3: ( 'readonly' )
            {
             before(grammarAccess.getUiOptionsAccess().getUiReadonlyReadonlyKeyword_6_0()); 
            // InternalModel2Blockly.g:7639:3: ( 'readonly' )
            // InternalModel2Blockly.g:7640:4: 'readonly'
            {
             before(grammarAccess.getUiOptionsAccess().getUiReadonlyReadonlyKeyword_6_0()); 
            match(input,98,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getUiReadonlyReadonlyKeyword_6_0()); 

            }

             after(grammarAccess.getUiOptionsAccess().getUiReadonlyReadonlyKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__UiReadonlyAssignment_6"


    // $ANTLR start "rule__UiOptions__UiHiddenAssignment_7"
    // InternalModel2Blockly.g:7651:1: rule__UiOptions__UiHiddenAssignment_7 : ( ( 'hidden' ) ) ;
    public final void rule__UiOptions__UiHiddenAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7655:1: ( ( ( 'hidden' ) ) )
            // InternalModel2Blockly.g:7656:2: ( ( 'hidden' ) )
            {
            // InternalModel2Blockly.g:7656:2: ( ( 'hidden' ) )
            // InternalModel2Blockly.g:7657:3: ( 'hidden' )
            {
             before(grammarAccess.getUiOptionsAccess().getUiHiddenHiddenKeyword_7_0()); 
            // InternalModel2Blockly.g:7658:3: ( 'hidden' )
            // InternalModel2Blockly.g:7659:4: 'hidden'
            {
             before(grammarAccess.getUiOptionsAccess().getUiHiddenHiddenKeyword_7_0()); 
            match(input,99,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getUiHiddenHiddenKeyword_7_0()); 

            }

             after(grammarAccess.getUiOptionsAccess().getUiHiddenHiddenKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__UiHiddenAssignment_7"


    // $ANTLR start "rule__UiOptions__VariantAssignment_8_1"
    // InternalModel2Blockly.g:7670:1: rule__UiOptions__VariantAssignment_8_1 : ( ruleUiVariant ) ;
    public final void rule__UiOptions__VariantAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7674:1: ( ( ruleUiVariant ) )
            // InternalModel2Blockly.g:7675:2: ( ruleUiVariant )
            {
            // InternalModel2Blockly.g:7675:2: ( ruleUiVariant )
            // InternalModel2Blockly.g:7676:3: ruleUiVariant
            {
             before(grammarAccess.getUiOptionsAccess().getVariantUiVariantEnumRuleCall_8_1_0()); 
            pushFollow(FOLLOW_2);
            ruleUiVariant();

            state._fsp--;

             after(grammarAccess.getUiOptionsAccess().getVariantUiVariantEnumRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__VariantAssignment_8_1"


    // $ANTLR start "rule__UiOptions__ReferenceLabelFieldAssignment_9_1"
    // InternalModel2Blockly.g:7685:1: rule__UiOptions__ReferenceLabelFieldAssignment_9_1 : ( RULE_ID ) ;
    public final void rule__UiOptions__ReferenceLabelFieldAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7689:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7690:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7690:2: ( RULE_ID )
            // InternalModel2Blockly.g:7691:3: RULE_ID
            {
             before(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldIDTerminalRuleCall_9_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getUiOptionsAccess().getReferenceLabelFieldIDTerminalRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UiOptions__ReferenceLabelFieldAssignment_9_1"


    // $ANTLR start "rule__SimpleType__TypeNameAssignment"
    // InternalModel2Blockly.g:7700:1: rule__SimpleType__TypeNameAssignment : ( ruleSimpleTypeName ) ;
    public final void rule__SimpleType__TypeNameAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7704:1: ( ( ruleSimpleTypeName ) )
            // InternalModel2Blockly.g:7705:2: ( ruleSimpleTypeName )
            {
            // InternalModel2Blockly.g:7705:2: ( ruleSimpleTypeName )
            // InternalModel2Blockly.g:7706:3: ruleSimpleTypeName
            {
             before(grammarAccess.getSimpleTypeAccess().getTypeNameSimpleTypeNameEnumRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleSimpleTypeName();

            state._fsp--;

             after(grammarAccess.getSimpleTypeAccess().getTypeNameSimpleTypeNameEnumRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SimpleType__TypeNameAssignment"


    // $ANTLR start "rule__EnumType__LiteralsAssignment_2"
    // InternalModel2Blockly.g:7715:1: rule__EnumType__LiteralsAssignment_2 : ( ruleEnumLiteral ) ;
    public final void rule__EnumType__LiteralsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7719:1: ( ( ruleEnumLiteral ) )
            // InternalModel2Blockly.g:7720:2: ( ruleEnumLiteral )
            {
            // InternalModel2Blockly.g:7720:2: ( ruleEnumLiteral )
            // InternalModel2Blockly.g:7721:3: ruleEnumLiteral
            {
             before(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEnumLiteral();

            state._fsp--;

             after(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__LiteralsAssignment_2"


    // $ANTLR start "rule__EnumType__LiteralsAssignment_3_1"
    // InternalModel2Blockly.g:7730:1: rule__EnumType__LiteralsAssignment_3_1 : ( ruleEnumLiteral ) ;
    public final void rule__EnumType__LiteralsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7734:1: ( ( ruleEnumLiteral ) )
            // InternalModel2Blockly.g:7735:2: ( ruleEnumLiteral )
            {
            // InternalModel2Blockly.g:7735:2: ( ruleEnumLiteral )
            // InternalModel2Blockly.g:7736:3: ruleEnumLiteral
            {
             before(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEnumLiteral();

            state._fsp--;

             after(grammarAccess.getEnumTypeAccess().getLiteralsEnumLiteralParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumType__LiteralsAssignment_3_1"


    // $ANTLR start "rule__EnumLiteral__NameAssignment_0"
    // InternalModel2Blockly.g:7745:1: rule__EnumLiteral__NameAssignment_0 : ( RULE_ID ) ;
    public final void rule__EnumLiteral__NameAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7749:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7750:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7750:2: ( RULE_ID )
            // InternalModel2Blockly.g:7751:3: RULE_ID
            {
             before(grammarAccess.getEnumLiteralAccess().getNameIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getEnumLiteralAccess().getNameIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__NameAssignment_0"


    // $ANTLR start "rule__EnumLiteral__LabelAssignment_1_1"
    // InternalModel2Blockly.g:7760:1: rule__EnumLiteral__LabelAssignment_1_1 : ( RULE_STRING ) ;
    public final void rule__EnumLiteral__LabelAssignment_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7764:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7765:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7765:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7766:3: RULE_STRING
            {
             before(grammarAccess.getEnumLiteralAccess().getLabelSTRINGTerminalRuleCall_1_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getEnumLiteralAccess().getLabelSTRINGTerminalRuleCall_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EnumLiteral__LabelAssignment_1_1"


    // $ANTLR start "rule__ConstraintDef__NameAssignment_1"
    // InternalModel2Blockly.g:7775:1: rule__ConstraintDef__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__ConstraintDef__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7779:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7780:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7780:2: ( RULE_ID )
            // InternalModel2Blockly.g:7781:3: RULE_ID
            {
             before(grammarAccess.getConstraintDefAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__NameAssignment_1"


    // $ANTLR start "rule__ConstraintDef__TargetAssignment_3"
    // InternalModel2Blockly.g:7790:1: rule__ConstraintDef__TargetAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__ConstraintDef__TargetAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7794:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7795:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7795:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7796:3: ( RULE_ID )
            {
             before(grammarAccess.getConstraintDefAccess().getTargetClassDefCrossReference_3_0()); 
            // InternalModel2Blockly.g:7797:3: ( RULE_ID )
            // InternalModel2Blockly.g:7798:4: RULE_ID
            {
             before(grammarAccess.getConstraintDefAccess().getTargetClassDefIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getTargetClassDefIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getConstraintDefAccess().getTargetClassDefCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__TargetAssignment_3"


    // $ANTLR start "rule__ConstraintDef__PredecessorAssignment_7"
    // InternalModel2Blockly.g:7809:1: rule__ConstraintDef__PredecessorAssignment_7 : ( ( RULE_ID ) ) ;
    public final void rule__ConstraintDef__PredecessorAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7813:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7814:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7814:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7815:3: ( RULE_ID )
            {
             before(grammarAccess.getConstraintDefAccess().getPredecessorClassDefCrossReference_7_0()); 
            // InternalModel2Blockly.g:7816:3: ( RULE_ID )
            // InternalModel2Blockly.g:7817:4: RULE_ID
            {
             before(grammarAccess.getConstraintDefAccess().getPredecessorClassDefIDTerminalRuleCall_7_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintDefAccess().getPredecessorClassDefIDTerminalRuleCall_7_0_1()); 

            }

             after(grammarAccess.getConstraintDefAccess().getPredecessorClassDefCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintDef__PredecessorAssignment_7"


    // $ANTLR start "rule__ValidationDef__NameAssignment_1"
    // InternalModel2Blockly.g:7828:1: rule__ValidationDef__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__ValidationDef__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7832:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7833:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7833:2: ( RULE_ID )
            // InternalModel2Blockly.g:7834:3: RULE_ID
            {
             before(grammarAccess.getValidationDefAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__NameAssignment_1"


    // $ANTLR start "rule__ValidationDef__TargetAssignment_3"
    // InternalModel2Blockly.g:7843:1: rule__ValidationDef__TargetAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__ValidationDef__TargetAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7847:1: ( ( ( RULE_ID ) ) )
            // InternalModel2Blockly.g:7848:2: ( ( RULE_ID ) )
            {
            // InternalModel2Blockly.g:7848:2: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7849:3: ( RULE_ID )
            {
             before(grammarAccess.getValidationDefAccess().getTargetClassDefCrossReference_3_0()); 
            // InternalModel2Blockly.g:7850:3: ( RULE_ID )
            // InternalModel2Blockly.g:7851:4: RULE_ID
            {
             before(grammarAccess.getValidationDefAccess().getTargetClassDefIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getTargetClassDefIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getValidationDefAccess().getTargetClassDefCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__TargetAssignment_3"


    // $ANTLR start "rule__ValidationDef__KindAssignment_5"
    // InternalModel2Blockly.g:7862:1: rule__ValidationDef__KindAssignment_5 : ( ruleValidationKind ) ;
    public final void rule__ValidationDef__KindAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7866:1: ( ( ruleValidationKind ) )
            // InternalModel2Blockly.g:7867:2: ( ruleValidationKind )
            {
            // InternalModel2Blockly.g:7867:2: ( ruleValidationKind )
            // InternalModel2Blockly.g:7868:3: ruleValidationKind
            {
             before(grammarAccess.getValidationDefAccess().getKindValidationKindEnumRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleValidationKind();

            state._fsp--;

             after(grammarAccess.getValidationDefAccess().getKindValidationKindEnumRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__KindAssignment_5"


    // $ANTLR start "rule__ValidationDef__ExpressionAssignment_6"
    // InternalModel2Blockly.g:7877:1: rule__ValidationDef__ExpressionAssignment_6 : ( RULE_STRING ) ;
    public final void rule__ValidationDef__ExpressionAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7881:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7882:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7882:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7883:3: RULE_STRING
            {
             before(grammarAccess.getValidationDefAccess().getExpressionSTRINGTerminalRuleCall_6_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getExpressionSTRINGTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__ExpressionAssignment_6"


    // $ANTLR start "rule__ValidationDef__MessageAssignment_7_1"
    // InternalModel2Blockly.g:7892:1: rule__ValidationDef__MessageAssignment_7_1 : ( RULE_STRING ) ;
    public final void rule__ValidationDef__MessageAssignment_7_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7896:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7897:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7897:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7898:3: RULE_STRING
            {
             before(grammarAccess.getValidationDefAccess().getMessageSTRINGTerminalRuleCall_7_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getValidationDefAccess().getMessageSTRINGTerminalRuleCall_7_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValidationDef__MessageAssignment_7_1"


    // $ANTLR start "rule__WorkspaceConfig__OptionsAssignment_2"
    // InternalModel2Blockly.g:7907:1: rule__WorkspaceConfig__OptionsAssignment_2 : ( ruleWorkspaceOption ) ;
    public final void rule__WorkspaceConfig__OptionsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7911:1: ( ( ruleWorkspaceOption ) )
            // InternalModel2Blockly.g:7912:2: ( ruleWorkspaceOption )
            {
            // InternalModel2Blockly.g:7912:2: ( ruleWorkspaceOption )
            // InternalModel2Blockly.g:7913:3: ruleWorkspaceOption
            {
             before(grammarAccess.getWorkspaceConfigAccess().getOptionsWorkspaceOptionParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleWorkspaceOption();

            state._fsp--;

             after(grammarAccess.getWorkspaceConfigAccess().getOptionsWorkspaceOptionParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WorkspaceConfig__OptionsAssignment_2"


    // $ANTLR start "rule__StringOption__KeyAssignment_0"
    // InternalModel2Blockly.g:7922:1: rule__StringOption__KeyAssignment_0 : ( RULE_ID ) ;
    public final void rule__StringOption__KeyAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7926:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7927:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7927:2: ( RULE_ID )
            // InternalModel2Blockly.g:7928:3: RULE_ID
            {
             before(grammarAccess.getStringOptionAccess().getKeyIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getStringOptionAccess().getKeyIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__KeyAssignment_0"


    // $ANTLR start "rule__StringOption__ValueAssignment_2"
    // InternalModel2Blockly.g:7937:1: rule__StringOption__ValueAssignment_2 : ( RULE_STRING ) ;
    public final void rule__StringOption__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7941:1: ( ( RULE_STRING ) )
            // InternalModel2Blockly.g:7942:2: ( RULE_STRING )
            {
            // InternalModel2Blockly.g:7942:2: ( RULE_STRING )
            // InternalModel2Blockly.g:7943:3: RULE_STRING
            {
             before(grammarAccess.getStringOptionAccess().getValueSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStringOptionAccess().getValueSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StringOption__ValueAssignment_2"


    // $ANTLR start "rule__IntOption__KeyAssignment_0"
    // InternalModel2Blockly.g:7952:1: rule__IntOption__KeyAssignment_0 : ( RULE_ID ) ;
    public final void rule__IntOption__KeyAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7956:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7957:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7957:2: ( RULE_ID )
            // InternalModel2Blockly.g:7958:3: RULE_ID
            {
             before(grammarAccess.getIntOptionAccess().getKeyIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getIntOptionAccess().getKeyIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__KeyAssignment_0"


    // $ANTLR start "rule__IntOption__ValueAssignment_2"
    // InternalModel2Blockly.g:7967:1: rule__IntOption__ValueAssignment_2 : ( RULE_INT ) ;
    public final void rule__IntOption__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7971:1: ( ( RULE_INT ) )
            // InternalModel2Blockly.g:7972:2: ( RULE_INT )
            {
            // InternalModel2Blockly.g:7972:2: ( RULE_INT )
            // InternalModel2Blockly.g:7973:3: RULE_INT
            {
             before(grammarAccess.getIntOptionAccess().getValueINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getIntOptionAccess().getValueINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IntOption__ValueAssignment_2"


    // $ANTLR start "rule__BoolOption__KeyAssignment_0"
    // InternalModel2Blockly.g:7982:1: rule__BoolOption__KeyAssignment_0 : ( RULE_ID ) ;
    public final void rule__BoolOption__KeyAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:7986:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:7987:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:7987:2: ( RULE_ID )
            // InternalModel2Blockly.g:7988:3: RULE_ID
            {
             before(grammarAccess.getBoolOptionAccess().getKeyIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBoolOptionAccess().getKeyIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__KeyAssignment_0"


    // $ANTLR start "rule__BoolOption__ValueAssignment_2"
    // InternalModel2Blockly.g:7997:1: rule__BoolOption__ValueAssignment_2 : ( ruleBoolVal ) ;
    public final void rule__BoolOption__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:8001:1: ( ( ruleBoolVal ) )
            // InternalModel2Blockly.g:8002:2: ( ruleBoolVal )
            {
            // InternalModel2Blockly.g:8002:2: ( ruleBoolVal )
            // InternalModel2Blockly.g:8003:3: ruleBoolVal
            {
             before(grammarAccess.getBoolOptionAccess().getValueBoolValEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleBoolVal();

            state._fsp--;

             after(grammarAccess.getBoolOptionAccess().getValueBoolValEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BoolOption__ValueAssignment_2"


    // $ANTLR start "rule__ObjectOption__KeyAssignment_0"
    // InternalModel2Blockly.g:8012:1: rule__ObjectOption__KeyAssignment_0 : ( RULE_ID ) ;
    public final void rule__ObjectOption__KeyAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:8016:1: ( ( RULE_ID ) )
            // InternalModel2Blockly.g:8017:2: ( RULE_ID )
            {
            // InternalModel2Blockly.g:8017:2: ( RULE_ID )
            // InternalModel2Blockly.g:8018:3: RULE_ID
            {
             before(grammarAccess.getObjectOptionAccess().getKeyIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getObjectOptionAccess().getKeyIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__KeyAssignment_0"


    // $ANTLR start "rule__ObjectOption__EntriesAssignment_3"
    // InternalModel2Blockly.g:8027:1: rule__ObjectOption__EntriesAssignment_3 : ( ruleWorkspaceOption ) ;
    public final void rule__ObjectOption__EntriesAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalModel2Blockly.g:8031:1: ( ( ruleWorkspaceOption ) )
            // InternalModel2Blockly.g:8032:2: ( ruleWorkspaceOption )
            {
            // InternalModel2Blockly.g:8032:2: ( ruleWorkspaceOption )
            // InternalModel2Blockly.g:8033:3: ruleWorkspaceOption
            {
             before(grammarAccess.getObjectOptionAccess().getEntriesWorkspaceOptionParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleWorkspaceOption();

            state._fsp--;

             after(grammarAccess.getObjectOptionAccess().getEntriesWorkspaceOptionParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ObjectOption__EntriesAssignment_3"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000002L,0x0000000C00007F80L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x00009E0000000000L,0x0000000007440000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000100000000002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000800000000002L,0x0000000006000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000002L,0x0000000000040000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000002L,0x0000000000400000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000200300000000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000500000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000800000000000L,0x0000000006000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x007E300300000000L,0x0000000008000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x8080400000000000L,0x0000000000000028L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x8080000000000002L,0x0000000000000028L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0001000000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x000000C000000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0100000000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x00000003F0300000L,0x0000000000008000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x7E00000002000000L,0x0000000FF0007F81L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000000000000L,0x0000000C00007F81L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000004L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000000000000L,0x0000000FD0007F91L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000000000000L,0x0000000C00007FC0L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000001FFF800L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x000000000E000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000400000000000L,0x0000000000010000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000000000000002L,0x0000000000010000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000000000L,0x0000000000020000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000000L,0x0000000000080000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000000000000000L,0x0000000000100000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000000000000000L,0x0000000000200000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000003C00000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000000000L,0x0000000000800000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000400000000020L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000022L});

}
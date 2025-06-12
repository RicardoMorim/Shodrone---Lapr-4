package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.dslplugin.application.DSLPluginController;
import eapli.shodrone.dslplugin.application.DSLPluginControllerImpl;
import eapli.shodrone.dslplugin.domain.dto.DSLPluginConfigDTO;
import eapli.shodrone.dslplugin.domain.dto.DSLPluginDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Bootstrapper for demo DSL plugins.
 */
public class DSLPluginBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(DSLPluginBootstrapper.class);
    private final DSLPluginController controller = new DSLPluginControllerImpl();

    @Override
    public boolean execute() {
        try {
            // Deploy default figure DSL plugin
            deployDefaultFigurePlugin();

            LOGGER.info("Bootstrapped DSL Plugins");
            return true;

        } catch (final IntegrityViolationException | ConcurrencyException | IllegalArgumentException e) {
            LOGGER.warn("DSL Plugin bootstrap skipped (already exists?) – {}", e.getMessage());
            return false;
        }
    }

    private void deployDefaultFigurePlugin() {
        final String grammarDefinition = getFigureGrammarDefinition();

        DSLPluginConfigDTO config = new DSLPluginConfigDTO(
                "Figure DSL",
                "1.0.0",
                grammarDefinition
        );

        try {
            DSLPluginDTO plugin = controller.deployDSLPlugin(config);

            // Activate the plugin
            controller.activatePlugin(plugin.id);

            LOGGER.debug("»»» Deployed and activated Figure DSL Plugin with ID: {}", plugin.id);

        } catch (Exception e) {
            LOGGER.warn("Failed to deploy default figure plugin: {}", e.getMessage());
            throw e;
        }
    }

    private String getFigureGrammarDefinition() {
        return """
                grammar figure;
                
                start: script EOF;
                script: version declaration+ commands;
                version: 'DSL' 'version' VERSION';';
                declaration: TYPE VARNAME (('=' value) | constructor)? ';';
                value: NUMBER | STRING | position | VARNAME | mathExpr | BOOLEAN;
                position: '(' NUMBER ',' NUMBER ',' NUMBER ')';
                mathExpr: mathTerm (('+'|'-') mathTerm)*;
                mathTerm: mathFactor (('*'|'/'|'%') mathFactor)*;
                mathFactor: NUMBER | VARNAME | CONST | '(' mathExpr ')';
                constructor: '(' args ')';
                args: arg (',' arg)*;
                arg: VARNAME | position | STRING | NUMBER | mathExpr | COLOR | BOOLEAN;
                commands: (command | block)*;
                command: ((objFunctionCall | dslFunction) ';');
                objFunctionCall: VARNAME '.' functionCall;
                dslFunction: functionCall;
                functionCall: FNAME ('(' args ')')?;
                block: ('before' commands 'endbefore') |
                       ('group' commands 'endgroup') |
                       ('after' commands 'endafter');
                
                TYPE: [A-Z][a-zA-Z]*;
                FNAME: [a-z][a-zA-Z]*;
                CONST: 'PI';
                COLOR: [A-Z]+;
                VARNAME: [a-z][a-zA-Z0-9_]*;
                STRING: '"' (~["])* '"';
                NUMBER: [0-9]+ ('.' [0-9]+)?;
                BOOLEAN: 'true' | 'false';
                VERSION: [0-9]+ '.' [0-9]+;
                
                WS: [ \\t\\r\\n]+ -> skip;
                """;
    }
}
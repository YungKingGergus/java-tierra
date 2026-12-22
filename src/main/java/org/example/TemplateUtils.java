package org.example;

import java.util.ArrayList;
import java.util.List;

public class TemplateUtils {
    //Only meant for use with noOp templates
    public static List<String> complementOfTemplate(List<String> template) {
        List<String> complement = new ArrayList<>();
        for (int i = 0; i < template.size(); i++) {
            if ("noOperationZero".equals(template.get(i))) {
                complement.add("noOperationOne");
            }
            else {
                complement.add("noOperationZero");
            }
        }

        return complement;
    }

    public static int templateContainsSubTemplate(List<String> template, List<String> subTemplate) {
        for (int i = 0; i < template.size() - (subTemplate.size() - 1); i++) {
            if (templatesMatch(subTemplate, template.subList(i, i + subTemplate.size()))) {
                return i + subTemplate.size();
            }
        }

        return -1;
    }

    private static boolean templatesMatch(List<String> templateA, List<String> templateB) {
        if (templateA.size() != templateB.size()) {
            return false;
        }
        for (int i = 0; i < templateA.size(); i++) {
            if (!templateA.equals(templateB)) {
                return false;
            }
        }

        return true;
    }

    public static List<List<InstrAndAddress>> breakInstructionListIntoTemplates(List<InstrAndAddress> instructionList) {
        List<List<InstrAndAddress>> templateList = new ArrayList<>();
        List<InstrAndAddress> templateAux = new ArrayList<>();
        for (InstrAndAddress instruction : instructionList) {
            if (!"noOperationZero".equals(instruction.getInstruction()) && !"noOperationOne".equals(instruction.getInstruction())
            ) {
                templateList.add(templateAux);
                templateAux = new ArrayList<>();
                continue;
            }

            templateAux.add(instruction);
        }

        templateList.add(templateAux);

        templateList.removeIf(List::isEmpty);

        return templateList;
    }
}

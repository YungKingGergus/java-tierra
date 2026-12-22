import org.example.InstrAndAddress;
import org.example.TemplateUtils;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.example.TemplateUtils.breakInstructionListIntoTemplates;
import static org.junit.Assert.*;

public class TemplateUtilsTest {
    @Test
    public void testTemplateContainsSubTemplate() {
        List<String> template = List.of("1", "2", "3", "4", "a", "b", "c", "d", "e");
        List<String> subTemplate = List.of("a", "b", "c", "d", "e");

        int lastIndex = TemplateUtils.templateContainsSubTemplate(template, subTemplate);

        assertTrue(lastIndex != -1);

        template = List.of("1", "2", "3", "4", "a", "b", "c", "d", "e");
        subTemplate = List.of("1", "2", "3", "4", "a", "b", "c", "d", "e");

        lastIndex = TemplateUtils.templateContainsSubTemplate(template, subTemplate);

        assertTrue(lastIndex != -1);

        template = List.of("a");
        subTemplate = List.of("a");

        lastIndex = TemplateUtils.templateContainsSubTemplate(template, subTemplate);

        assertEquals(1, lastIndex);
    }

    @Test
    public void testBreakInstructionListIntoTemplates() {
        List<InstrAndAddress> instructionList = new ArrayList<>();
        InstrAndAddress one = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress two = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress three = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress four = new InstrAndAddress("a", 0);
        InstrAndAddress five = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress six = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress seven = new InstrAndAddress("b", 0);
        InstrAndAddress eight = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress nine = new InstrAndAddress("noOperationZero", 0);
        InstrAndAddress ten = new InstrAndAddress("noOperationZero", 0);

        instructionList.add(one);
        instructionList.add(two);
        instructionList.add(three);
        instructionList.add(four);
        instructionList.add(five);
        instructionList.add(six);
        instructionList.add(seven);
        instructionList.add(eight);
        instructionList.add(nine);
        instructionList.add(ten);

        List<List<InstrAndAddress>> templateList = breakInstructionListIntoTemplates(instructionList);
        assertEquals(3, templateList.size());
    }
}

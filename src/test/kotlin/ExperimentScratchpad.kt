import com.github.javaparser.StaticJavaParser
import com.github.javaparser.ast.body.FieldDeclaration
import com.github.javaparser.printer.YamlPrinter
import io.kotest.matchers.shouldBe
import kotlin.test.Test

class ExperimentScratchpad {

    private val javaSource = """
                class X { 
                    int x, z; 
                    String y;
                }
            """.trimIndent()

    @Test
    fun `javaparser yaml printer`(){
        val source = javaSource
        val cu = StaticJavaParser.parse(source)
        println(YamlPrinter(true).output(cu))
    }

    @Test
    fun `javaparser get the field declaration`(){
        val source = javaSource
        val cu = StaticJavaParser.parse(source)
        cu.findAll(FieldDeclaration::class.java)
            .forEach { fieldDeclaration: FieldDeclaration ->
                println(fieldDeclaration.variables.joinToString { it.nameAsString })
            }
    }

    @Test
    fun `javaparser get line numbers for field declaration`(){
        val source = javaSource
        val cu = StaticJavaParser.parse(source)
        cu.findAll(FieldDeclaration::class.java)
            .forEach { fieldDeclaration: FieldDeclaration ->
                print(fieldDeclaration.variables.joinToString { it.nameAsString })
                fieldDeclaration.range.ifPresent {
                    println(" - ${it.begin.line}:${it.begin.column} to ${it.end.line}:${it.end.column}")
                }
            }
    }
}
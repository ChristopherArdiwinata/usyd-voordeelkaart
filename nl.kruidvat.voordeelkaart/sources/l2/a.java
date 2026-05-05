package l2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import org.jetbrains.kotlin.diagnostics.rendering.CommonRenderers;
import org.jetbrains.kotlin.diagnostics.rendering.DefaultErrorMessages;
import org.jetbrains.kotlin.diagnostics.rendering.DiagnosticFactoryToRendererMap;
import org.jetbrains.kotlin.diagnostics.rendering.Renderers;

/* JADX INFO: compiled from: ComposeErrorMessages.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Ll2/a;", "Lorg/jetbrains/kotlin/diagnostics/rendering/DefaultErrorMessages$Extension;", "<init>", "()V", "Lorg/jetbrains/kotlin/diagnostics/rendering/DiagnosticFactoryToRendererMap;", "a", "Lorg/jetbrains/kotlin/diagnostics/rendering/DiagnosticFactoryToRendererMap;", "MAP", "kotlin-compose-compiler-plugin"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements DefaultErrorMessages.Extension {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DiagnosticFactoryToRendererMap MAP;

    public a() {
        DiagnosticFactoryToRendererMap diagnosticFactoryToRendererMap = new DiagnosticFactoryToRendererMap("Compose");
        this.MAP = diagnosticFactoryToRendererMap;
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_INVOCATION, "@Composable invocations can only happen from the context of a @Composable function");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_EXPECTED, "Functions which invoke @Composable functions must be marked with the @Composable annotation");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_FUNCTION_REFERENCE, "Function References of @Composable functions are not currently supported");
        diagnosticFactoryToRendererMap.put(b.CAPTURED_COMPOSABLE_INVOCATION, "Composable calls are not allowed inside the {0} parameter of {1}", Renderers.NAME, Renderers.COMPACT);
        diagnosticFactoryToRendererMap.put(b.MISSING_DISALLOW_COMPOSABLE_CALLS_ANNOTATION, "Parameter {0} cannot be inlined inside of lambda argument {1} of {2} without also being annotated with @DisallowComposableCalls", Renderers.NAME, Renderers.NAME, Renderers.NAME);
        diagnosticFactoryToRendererMap.put(b.NONREADONLY_CALL_IN_READONLY_COMPOSABLE, "Composables marked with @ReadOnlyComposable can only call other @ReadOnlyComposable composables");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_PROPERTY_BACKING_FIELD, "Composable properties are not able to have backing fields");
        diagnosticFactoryToRendererMap.put(b.CONFLICTING_OVERLOADS, "@Composable annotation mismatch with overridden function: {0}", CommonRenderers.commaSeparated(Renderers.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS));
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_VAR, "Composable properties are not able to have backing fields");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_SUSPEND_FUN, "Composable function cannot be annotated as suspend");
        diagnosticFactoryToRendererMap.put(b.ABSTRACT_COMPOSABLE_DEFAULT_PARAMETER_VALUE, "Open Composable functions with default values are only supported with language version 2.0 or higher.");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_FUN_MAIN, "Composable main functions are not currently supported");
        diagnosticFactoryToRendererMap.put(b.ILLEGAL_TRY_CATCH_AROUND_COMPOSABLE, "Try catch is not supported around composable function invocations.");
        diagnosticFactoryToRendererMap.put(b.TYPE_MISMATCH, "Type inference failed. Expected type mismatch: inferred type is {1} but {0} was expected", Renderers.RENDER_TYPE_WITH_ANNOTATIONS, Renderers.RENDER_TYPE_WITH_ANNOTATIONS);
        diagnosticFactoryToRendererMap.put(b.COMPOSE_APPLIER_CALL_MISMATCH, "Calling a {1} composable function where a {0} composable was expected", Renderers.TO_STRING, Renderers.TO_STRING);
        diagnosticFactoryToRendererMap.put(b.COMPOSE_APPLIER_PARAMETER_MISMATCH, "A {1} composable parameter was provided where a {0} composable was expected", Renderers.TO_STRING, Renderers.TO_STRING);
        diagnosticFactoryToRendererMap.put(b.COMPOSE_APPLIER_DECLARATION_MISMATCH, "The composition target of an override must match the ancestor target");
        diagnosticFactoryToRendererMap.put(b.COMPOSE_INVALID_DELEGATE, "Composable setValue operator is not currently supported.");
        diagnosticFactoryToRendererMap.put(b.MISMATCHED_COMPOSABLE_IN_EXPECT_ACTUAL, "Mismatched @Composable annotation between expect and actual declaration");
        diagnosticFactoryToRendererMap.put(b.REDUNDANT_COMPOSABLE_ANNOTATION, "Invalid `@Composable` annotation on inline lambda. This will become an error in Kotlin 2.0.");
        diagnosticFactoryToRendererMap.put(b.NAMED_ARGUMENTS_NOT_ALLOWED, "Named arguments in composable function types are deprecated. This will become an error in Kotlin 2.0");
        diagnosticFactoryToRendererMap.put(b.COMPOSABLE_INAPPLICABLE_TYPE, "@Composable annotation is not applicable to {0}", Renderers.RENDER_TYPE);
    }
}

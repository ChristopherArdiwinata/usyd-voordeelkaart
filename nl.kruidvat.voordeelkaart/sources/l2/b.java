package l2;

import com.adyen.threeds2.R;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
import org.jetbrains.kotlin.descriptors.CallableDescriptor;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.descriptors.ValueParameterDescriptor;
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory0;
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory1;
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory2;
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory3;
import org.jetbrains.kotlin.diagnostics.Errors;
import org.jetbrains.kotlin.diagnostics.PositioningStrategies;
import org.jetbrains.kotlin.diagnostics.Severity;
import org.jetbrains.kotlin.psi.KtCallableReferenceExpression;
import org.jetbrains.kotlin.psi.KtExpression;
import org.jetbrains.kotlin.types.KotlinType;

/* JADX INFO: compiled from: ComposeErrors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\t\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\bR>\u0010\u001d\u001a,\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u001a0\u001a\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u001a0\u001a0\u00198\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cRL\u0010#\u001a:\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010 0 0\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010%\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\bR&\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0'0&8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010,\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\bR>\u00100\u001a,\u0012\f\u0012\n \u0006*\u0004\u0018\u00010-0-\u0012\f\u0012\n \u0006*\u0004\u0018\u00010.0.\u0012\f\u0012\n \u0006*\u0004\u0018\u00010.0.0\u00198\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001cR>\u00103\u001a,\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010101\u0012\f\u0012\n \u0006*\u0004\u0018\u000101010\u00198\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u001cR>\u00105\u001a,\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010101\u0012\f\u0012\n \u0006*\u0004\u0018\u000101010\u00198\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001cR\"\u00107\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\bR\"\u00109\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\bR\"\u0010;\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\bR\"\u0010=\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\bR\"\u0010?\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\bR0\u0010A\u001a\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010.0.0&8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010)¨\u0006B"}, d2 = {"Ll2/b;", "", "<init>", "()V", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory0;", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "kotlin.jvm.PlatformType", "b", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory0;", "COMPOSABLE_INVOCATION", "c", "COMPOSABLE_EXPECTED", "Lorg/jetbrains/kotlin/psi/KtCallableReferenceExpression;", "d", "COMPOSABLE_FUNCTION_REFERENCE", "e", "COMPOSABLE_PROPERTY_BACKING_FIELD", "f", "COMPOSABLE_VAR", "g", "COMPOSABLE_SUSPEND_FUN", "h", "ABSTRACT_COMPOSABLE_DEFAULT_PARAMETER_VALUE", "i", "COMPOSABLE_FUN_MAIN", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory2;", "Lorg/jetbrains/kotlin/descriptors/DeclarationDescriptor;", "j", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory2;", "CAPTURED_COMPOSABLE_INVOCATION", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory3;", "Lorg/jetbrains/kotlin/descriptors/ValueParameterDescriptor;", "Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "k", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory3;", "MISSING_DISALLOW_COMPOSABLE_CALLS_ANNOTATION", "l", "NONREADONLY_CALL_IN_READONLY_COMPOSABLE", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory1;", "", "m", "Lorg/jetbrains/kotlin/diagnostics/DiagnosticFactory1;", "CONFLICTING_OVERLOADS", "n", "ILLEGAL_TRY_CATCH_AROUND_COMPOSABLE", "Lorg/jetbrains/kotlin/psi/KtExpression;", "Lorg/jetbrains/kotlin/types/KotlinType;", "o", "TYPE_MISMATCH", "", "p", "COMPOSE_APPLIER_CALL_MISMATCH", "q", "COMPOSE_APPLIER_PARAMETER_MISMATCH", "r", "COMPOSE_APPLIER_DECLARATION_MISMATCH", "s", "COMPOSE_INVALID_DELEGATE", "t", "NAMED_ARGUMENTS_NOT_ALLOWED", "u", "MISMATCHED_COMPOSABLE_IN_EXPECT_ACTUAL", "v", "REDUNDANT_COMPOSABLE_ANNOTATION", "w", "COMPOSABLE_INAPPLICABLE_TYPE", "kotlin-compose-compiler-plugin"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45731a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_INVOCATION;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_EXPECTED;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<KtCallableReferenceExpression> COMPOSABLE_FUNCTION_REFERENCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_PROPERTY_BACKING_FIELD;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_VAR;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_SUSPEND_FUN;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> ABSTRACT_COMPOSABLE_DEFAULT_PARAMETER_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSABLE_FUN_MAIN;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory2<PsiElement, DeclarationDescriptor, DeclarationDescriptor> CAPTURED_COMPOSABLE_INVOCATION;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory3<PsiElement, ValueParameterDescriptor, ValueParameterDescriptor, CallableDescriptor> MISSING_DISALLOW_COMPOSABLE_CALLS_ANNOTATION;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> NONREADONLY_CALL_IN_READONLY_COMPOSABLE;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory1<PsiElement, Collection<DeclarationDescriptor>> CONFLICTING_OVERLOADS;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> ILLEGAL_TRY_CATCH_AROUND_COMPOSABLE;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory2<KtExpression, KotlinType, KotlinType> TYPE_MISMATCH;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory2<PsiElement, String, String> COMPOSE_APPLIER_CALL_MISMATCH;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory2<PsiElement, String, String> COMPOSE_APPLIER_PARAMETER_MISMATCH;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSE_APPLIER_DECLARATION_MISMATCH;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> COMPOSE_INVALID_DELEGATE;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> NAMED_ARGUMENTS_NOT_ALLOWED;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> MISMATCHED_COMPOSABLE_IN_EXPECT_ACTUAL;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory0<PsiElement> REDUNDANT_COMPOSABLE_ANNOTATION;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final DiagnosticFactory1<PsiElement, KotlinType> COMPOSABLE_INAPPLICABLE_TYPE;

    static {
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create, "create(...)");
        COMPOSABLE_INVOCATION = diagnosticFactory0Create;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create2 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create2, "create(...)");
        COMPOSABLE_EXPECTED = diagnosticFactory0Create2;
        DiagnosticFactory0<KtCallableReferenceExpression> diagnosticFactory0Create3 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create3, "create(...)");
        COMPOSABLE_FUNCTION_REFERENCE = diagnosticFactory0Create3;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create4 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create4, "create(...)");
        COMPOSABLE_PROPERTY_BACKING_FIELD = diagnosticFactory0Create4;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create5 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create5, "create(...)");
        COMPOSABLE_VAR = diagnosticFactory0Create5;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create6 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create6, "create(...)");
        COMPOSABLE_SUSPEND_FUN = diagnosticFactory0Create6;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create7 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create7, "create(...)");
        ABSTRACT_COMPOSABLE_DEFAULT_PARAMETER_VALUE = diagnosticFactory0Create7;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create8 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create8, "create(...)");
        COMPOSABLE_FUN_MAIN = diagnosticFactory0Create8;
        DiagnosticFactory2<PsiElement, DeclarationDescriptor, DeclarationDescriptor> diagnosticFactory2Create = DiagnosticFactory2.create(Severity.ERROR);
        s.h(diagnosticFactory2Create, "create(...)");
        CAPTURED_COMPOSABLE_INVOCATION = diagnosticFactory2Create;
        DiagnosticFactory3<PsiElement, ValueParameterDescriptor, ValueParameterDescriptor, CallableDescriptor> diagnosticFactory3Create = DiagnosticFactory3.create(Severity.ERROR);
        s.h(diagnosticFactory3Create, "create(...)");
        MISSING_DISALLOW_COMPOSABLE_CALLS_ANNOTATION = diagnosticFactory3Create;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create9 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create9, "create(...)");
        NONREADONLY_CALL_IN_READONLY_COMPOSABLE = diagnosticFactory0Create9;
        DiagnosticFactory1<PsiElement, Collection<DeclarationDescriptor>> diagnosticFactory1Create = DiagnosticFactory1.create(Severity.ERROR, PositioningStrategies.INSTANCE.getDECLARATION_SIGNATURE_OR_DEFAULT());
        s.h(diagnosticFactory1Create, "create(...)");
        CONFLICTING_OVERLOADS = diagnosticFactory1Create;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create10 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create10, "create(...)");
        ILLEGAL_TRY_CATCH_AROUND_COMPOSABLE = diagnosticFactory0Create10;
        DiagnosticFactory2<KtExpression, KotlinType, KotlinType> diagnosticFactory2Create2 = DiagnosticFactory2.create(Severity.ERROR);
        s.h(diagnosticFactory2Create2, "create(...)");
        TYPE_MISMATCH = diagnosticFactory2Create2;
        DiagnosticFactory2<PsiElement, String, String> diagnosticFactory2Create3 = DiagnosticFactory2.create(Severity.WARNING);
        s.h(diagnosticFactory2Create3, "create(...)");
        COMPOSE_APPLIER_CALL_MISMATCH = diagnosticFactory2Create3;
        DiagnosticFactory2<PsiElement, String, String> diagnosticFactory2Create4 = DiagnosticFactory2.create(Severity.WARNING);
        s.h(diagnosticFactory2Create4, "create(...)");
        COMPOSE_APPLIER_PARAMETER_MISMATCH = diagnosticFactory2Create4;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create11 = DiagnosticFactory0.create(Severity.WARNING);
        s.h(diagnosticFactory0Create11, "create(...)");
        COMPOSE_APPLIER_DECLARATION_MISMATCH = diagnosticFactory0Create11;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create12 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create12, "create(...)");
        COMPOSE_INVALID_DELEGATE = diagnosticFactory0Create12;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create13 = DiagnosticFactory0.create(Severity.WARNING);
        s.h(diagnosticFactory0Create13, "create(...)");
        NAMED_ARGUMENTS_NOT_ALLOWED = diagnosticFactory0Create13;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create14 = DiagnosticFactory0.create(Severity.ERROR);
        s.h(diagnosticFactory0Create14, "create(...)");
        MISMATCHED_COMPOSABLE_IN_EXPECT_ACTUAL = diagnosticFactory0Create14;
        DiagnosticFactory0<PsiElement> diagnosticFactory0Create15 = DiagnosticFactory0.create(Severity.WARNING);
        s.h(diagnosticFactory0Create15, "create(...)");
        REDUNDANT_COMPOSABLE_ANNOTATION = diagnosticFactory0Create15;
        DiagnosticFactory1<PsiElement, KotlinType> diagnosticFactory1Create2 = DiagnosticFactory1.create(Severity.ERROR);
        s.h(diagnosticFactory1Create2, "create(...)");
        COMPOSABLE_INAPPLICABLE_TYPE = diagnosticFactory1Create2;
        Errors.Initializer.initializeFactoryNamesAndDefaultErrorMessages(b.class, new a());
    }

    private b() {
    }
}

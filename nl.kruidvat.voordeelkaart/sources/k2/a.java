package k2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.kotlin.compiler.plugin.CliOption;
import org.jetbrains.kotlin.compiler.plugin.CommandLineProcessor;

/* JADX INFO: compiled from: ComposePlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lk2/a;", "Lorg/jetbrains/kotlin/compiler/plugin/CommandLineProcessor;", "<init>", "()V", "", "a", "Ljava/lang/String;", "getPluginId", "()Ljava/lang/String;", "pluginId", "", "Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "b", "Ljava/util/List;", "getPluginOptions", "()Ljava/util/List;", "pluginOptions", "c", "kotlin-compose-compiler-plugin"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements CommandLineProcessor {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42975d = "androidx.compose.compiler.plugins.kotlin";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CliOption f42976e = new CliOption("liveLiterals", "<true|false>", "Enable Live Literals code generation", false, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CliOption f42977f = new CliOption("liveLiteralsEnabled", "<true|false>", "Enable Live Literals code generation (with per-file enabled flags)", false, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CliOption f42978g = new CliOption("generateFunctionKeyMetaClasses", "<true|false>", "Generate function key meta classes with annotations indicating the functions and their group keys. Generally used for tooling. Deprecated. Use 'generateFunctionKeyMetaAnnotation' instead.", false, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CliOption f42979h = new CliOption("generateFunctionKeyMetaAnnotations", "<true|false>", "Generate function key meta annotations indicating the functions and their group keys. Generally used for tooling.", false, true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final CliOption f42980i = new CliOption("sourceInformation", "<true|false>", "Include source information in generated code", false, false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final CliOption f42981j = new CliOption("metricsDestination", "<path>", "Save compose build metrics to this folder", false, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final CliOption f42982k = new CliOption("reportsDestination", "<path>", "Save compose build reports to this folder", false, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final CliOption f42983l = new CliOption("featureFlag", "<feature name>", "The name of the feature to enable", false, true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final CliOption f42984m = new CliOption("intrinsicRemember", "<true|false>", "Include source information in generated code. Deprecated. Use " + b.b(d.IntrinsicRemember), false, false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final CliOption f42985n = new CliOption("nonSkippingGroupOptimization", "<true|false>", "Remove groups around non-skipping composable functions. Deprecated. " + b.b(d.OptimizeNonSkippingGroups), false, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final CliOption f42986o = new CliOption("suppressKotlinVersionCompatibilityCheck", "<kotlin_version>", "Deprecated. Suppress Kotlin version compatibility check", false, false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final CliOption f42987p = new CliOption("generateDecoys", "<true|false>", "Generate decoy methods in IR transform", false, false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final CliOption f42988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final CliOption f42989r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final CliOption f42990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final CliOption f42991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final CliOption f42992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final CliOption f42993v;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String pluginId = f42975d;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<CliOption> pluginOptions = u.q(f42976e, f42977f, f42978g, f42979h, f42980i, f42981j, f42982k, f42984m, f42985n, f42986o, f42987p, f42989r, f42988q, f42990s, f42991t, f42983l, f42992u, f42993v);

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ComposePlugin.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lk2/a$a;", "", "<init>", "()V", "Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "FEATURE_FLAG_OPTION", "Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "a", "()Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "kotlin-compose-compiler-plugin"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CliOption a() {
            return a.f42983l;
        }

        private Companion() {
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Enable strong skipping mode. Deprecated. ");
        d dVar = d.StrongSkipping;
        sb2.append(b.b(dVar));
        f42988q = new CliOption("strongSkipping", "<true|false>", sb2.toString(), false, false);
        f42989r = new CliOption("experimentalStrongSkipping", "<true|false>", "Deprecated. " + b.b(dVar), false, false);
        f42990s = new CliOption("stabilityConfigurationPath", "<path>", "Path to stability configuration file", false, true);
        f42991t = new CliOption("traceMarkersEnabled", "<true|false>", "Include composition trace markers in generate code", false, false);
        f42992u = new CliOption("skipIrLoweringIfRuntimeNotFound", "<true|false>", "Skip IR lowering transformation when finding Compose runtime fails", false, false);
        f42993v = new CliOption("targetRuntimeVersion", "<version>", "Override target Compose runtime version for the compiler. Normally, this is determined through the Compose runtime dependency at compile time.", false, false);
    }
}

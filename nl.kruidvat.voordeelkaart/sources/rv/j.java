package rv;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2949n;
import kotlin.C2923a;
import kotlin.C2924a0;
import kotlin.C2932e0;
import kotlin.C2934f0;
import kotlin.C2936g0;
import kotlin.C2937h;
import kotlin.C2939i;
import kotlin.C2940i0;
import kotlin.C2945l;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.z;

/* JADX INFO: compiled from: FunctionRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RY\u0010\u0010\u001aD\u0012\u0004\u0012\u00020\u0005\u0012:\u00128\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n0\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n0\u0006j\u0002`\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lrv/j;", "", "<init>", "()V", "", "", "Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "b", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "functions", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f66327a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Map<String, z30.l<List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, z30.l<pv.r, AbstractC2949n>>> functions = r0.l(z.a("and", C2924a0.q()), z.a("or", C2924a0.y()), z.a("xor", C2924a0.z()), z.a("not", C2939i.g()), z.a("round", C2923a.h()), z.a("ceil", C2923a.b()), z.a("floor", C2923a.d()), z.a("pow", C2923a.g()), z.a("sqrt", C2923a.i()), z.a("add", C2923a.a()), z.a("subtract", C2923a.j()), z.a("multiply", C2923a.f()), z.a("divide", C2923a.c()), z.a("mod", C2923a.e()), z.a("eq_any", C2937h.w()), z.a("not_eq_any", C2937h.x()), z.a("is_nan", C2924a0.s()), z.a("is_not_nan", C2924a0.t()), z.a("is_null", C2924a0.v()), z.a("is_not_null", C2924a0.u()), z.a("replace_first", C2934f0.s()), z.a("replace_all", C2934f0.r()), z.a("char_length", C2934f0.k()), z.a("byte_length", C2934f0.j()), z.a("like", C2934f0.n()), z.a("regex_contains", C2934f0.p()), z.a("regex_match", C2934f0.q()), z.a("logical_max", C2924a0.w()), z.a("logical_min", C2924a0.x()), z.a("reverse", C2934f0.t()), z.a("str_contains", C2934f0.x()), z.a("starts_with", C2934f0.v()), z.a("ends_with", C2934f0.l()), z.a("to_lowercase", C2934f0.z()), z.a("to_uppercase", C2934f0.A()), z.a("trim", C2934f0.B()), z.a("str_concat", C2934f0.w()), z.a("map", C2932e0.e()), z.a("map_get", C2932e0.f()), z.a("is_error", C2945l.f()), z.a("exists", C2945l.e()), z.a("cond", C2924a0.r()), z.a("eq", C2939i.a()), z.a("neq", C2939i.f()), z.a("gt", C2939i.b()), z.a("gte", C2939i.c()), z.a("lt", C2939i.d()), z.a("lte", C2939i.e()), z.a("array", C2937h.q()), z.a("array_contains", C2937h.r()), z.a("array_contains_any", C2937h.t()), z.a("array_contains_all", C2937h.s()), z.a("array_get", C2937h.u()), z.a("array_length", C2937h.v()), z.a("timestamp_add", C2936g0.d()), z.a("timestamp_sub", C2936g0.e()), z.a("timestamp_to_unix_micros", C2936g0.f()), z.a("timestamp_to_unix_millis", C2936g0.g()), z.a("timestamp_to_unix_seconds", C2936g0.h()), z.a("unix_micros_to_timestamp", C2936g0.i()), z.a("unix_millis_to_timestamp", C2936g0.j()), z.a("unix_seconds_to_timestamp", C2936g0.k()), z.a("bit_and", C2940i0.a()), z.a("bit_or", C2940i0.a()), z.a("bit_xor", C2940i0.a()), z.a("bit_not", C2940i0.a()), z.a("bit_left_shift", C2940i0.a()), z.a("bit_right_shift", C2940i0.a()), z.a("is_absent", C2940i0.a()), z.a("rand", C2940i0.a()), z.a("map_merge", C2940i0.a()), z.a("map_remove", C2940i0.a()), z.a("cosine_distance", C2940i0.a()), z.a("dot_product", C2940i0.a()), z.a("timestamp_trunc", C2940i0.a()), z.a("split", C2934f0.u()), z.a("substring", C2934f0.y()), z.a("ltrim", C2934f0.m()), z.a("rtrim", C2934f0.o()));

    private j() {
    }

    public final Map<String, z30.l<List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, z30.l<pv.r, AbstractC2949n>>> a() {
        return functions;
    }
}

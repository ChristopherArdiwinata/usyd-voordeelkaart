package o40;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.a1;
import m40.p;
import m50.f0;

/* JADX INFO: compiled from: JvmBuiltInsSignatures.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f56220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f56221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f56222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f56223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<String> f56224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<String> f56225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<String> f56226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f56227h;

    static {
        x xVar = new x();
        f56220a = xVar;
        f0 f0Var = f0.f49353a;
        f56221b = a1.m(f0Var.f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f56222c = a1.l(a1.l(a1.l(a1.l(a1.l(a1.l(xVar.b(), f0Var.f(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), f0Var.e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), f0Var.e(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21674h2, "isInfinite()Z", "isNaN()Z")), f0Var.e("Float", "isInfinite()Z", "isNaN()Z")), f0Var.e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), f0Var.e("CharSequence", "isEmpty()Z"));
        f56223d = f0Var.f(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f56224e = a1.l(a1.l(a1.l(a1.l(a1.l(a1.l(f0Var.e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), f0Var.f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), f0Var.e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), f0Var.e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), f0Var.f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), f0Var.f(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), f0Var.f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f56225f = a1.l(a1.l(f0Var.f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), f0Var.f(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), f0Var.f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> setA = xVar.a();
        String[] strArrB = f0Var.b(m20.a.f49006c);
        Set setL = a1.l(setA, f0Var.e("Float", (String[]) Arrays.copyOf(strArrB, strArrB.length)));
        String[] strArrB2 = f0Var.b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f56226g = a1.l(setL, f0Var.e("String", (String[]) Arrays.copyOf(strArrB2, strArrB2.length)));
        String[] strArrB3 = f0Var.b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f56227h = f0Var.e("Throwable", (String[]) Arrays.copyOf(strArrB3, strArrB3.length));
    }

    private x() {
    }

    private final Set<String> a() {
        f0 f0Var = f0.f49353a;
        b60.e eVar = b60.e.BOOLEAN;
        b60.e eVar2 = b60.e.BYTE;
        List listQ = kotlin.collections.u.q(eVar, eVar2, b60.e.DOUBLE, b60.e.FLOAT, eVar2, b60.e.INT, b60.e.LONG, b60.e.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            String strB = ((b60.e) it.next()).j().f().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            String[] strArrB = f0Var.b("Ljava/lang/String;");
            kotlin.collections.u.D(linkedHashSet, f0Var.e(strB, (String[]) Arrays.copyOf(strArrB, strArrB.length)));
        }
        return linkedHashSet;
    }

    private final Set<String> b() {
        f0 f0Var = f0.f49353a;
        List<b60.e> listQ = kotlin.collections.u.q(b60.e.BOOLEAN, b60.e.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (b60.e eVar : listQ) {
            String strB = eVar.j().f().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            kotlin.collections.u.D(linkedHashSet, f0Var.e(strB, eVar.h() + "Value()" + eVar.d()));
        }
        return linkedHashSet;
    }

    public final Set<String> c() {
        return f56223d;
    }

    public final Set<String> d() {
        return f56221b;
    }

    public final Set<String> e() {
        return f56226g;
    }

    public final Set<String> f() {
        return f56222c;
    }

    public final Set<String> g() {
        return f56225f;
    }

    public final Set<String> h() {
        return f56227h;
    }

    public final Set<String> i() {
        return f56224e;
    }

    public final boolean j(t50.d fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return kotlin.jvm.internal.s.e(fqName, p.a.f49275i) || m40.p.e(fqName);
    }

    public final boolean k(t50.d fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        if (j(fqName)) {
            return true;
        }
        t50.b bVarN = c.f56150a.n(fqName);
        if (bVarN == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(bVarN.a().a()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}

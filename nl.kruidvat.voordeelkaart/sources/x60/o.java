package x60;

import com.adyen.threeds2.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u00152\u00060\u0001j\u0002`\u0002:\u0001-B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0005\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100#¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070(2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b/\u0010,¨\u00060"}, d2 = {"Lx60/o;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "Lx60/q;", "option", "(Ljava/lang/String;Lx60/q;)V", "", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "input", "", "j", "(Ljava/lang/CharSequence;)Z", "b", "", "startIndex", "Lx60/k;", "c", "(Ljava/lang/CharSequence;I)Lx60/k;", "Lw60/h;", "e", "(Ljava/lang/CharSequence;I)Lw60/h;", "i", "(Ljava/lang/CharSequence;)Lx60/k;", "replacement", "k", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "l", "(Ljava/lang/CharSequence;Lz30/l;)Ljava/lang/String;", "limit", "", "m", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "a", "Ljava/util/regex/Pattern;", "h", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Pattern nativePattern;

    /* JADX INFO: renamed from: x60.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx60/o$a;", "", "<init>", "()V", "", "flags", "b", "(I)I", "", "literal", "c", "(Ljava/lang/String;)Ljava/lang/String;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int flags) {
            return (flags & 2) != 0 ? flags | 64 : flags;
        }

        public final String c(String literal) {
            kotlin.jvm.internal.s.i(literal, "literal");
            String strQuote = Pattern.quote(literal);
            kotlin.jvm.internal.s.h(strQuote, "quote(...)");
            return strQuote;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<k, k> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f86161b = new b();

        b() {
            super(1, k.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final k invoke(k p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return p02.next();
        }
    }

    public o(Pattern nativePattern) {
        kotlin.jvm.internal.s.i(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ k d(o oVar, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return oVar.c(charSequence, i11);
    }

    public static /* synthetic */ w60.h f(o oVar, CharSequence charSequence, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return oVar.e(charSequence, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k g(o oVar, CharSequence charSequence, int i11) {
        return oVar.c(charSequence, i11);
    }

    public final boolean b(CharSequence input) {
        kotlin.jvm.internal.s.i(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final k c(CharSequence input, int startIndex) {
        kotlin.jvm.internal.s.i(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.s.h(matcher, "matcher(...)");
        return p.f(matcher, startIndex, input);
    }

    public final w60.h<k> e(final CharSequence input, final int startIndex) {
        kotlin.jvm.internal.s.i(input, "input");
        if (startIndex >= 0 && startIndex <= input.length()) {
            return w60.k.p(new z30.a() { // from class: x60.n
                @Override // z30.a
                public final Object invoke() {
                    return o.g(this.f86156a, input, startIndex);
                }
            }, b.f86161b);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + startIndex + ", input length: " + input.length());
    }

    public final String h() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.s.h(strPattern, "pattern(...)");
        return strPattern;
    }

    public final k i(CharSequence input) {
        kotlin.jvm.internal.s.i(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.s.h(matcher, "matcher(...)");
        return p.g(matcher, input);
    }

    public final boolean j(CharSequence input) {
        kotlin.jvm.internal.s.i(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final String k(CharSequence input, String replacement) {
        kotlin.jvm.internal.s.i(input, "input");
        kotlin.jvm.internal.s.i(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.s.h(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String l(CharSequence input, z30.l<? super k, ? extends CharSequence> transform) {
        kotlin.jvm.internal.s.i(input, "input");
        kotlin.jvm.internal.s.i(transform, "transform");
        int iIntValue = 0;
        k kVarD = d(this, input, 0, 2, null);
        if (kVarD == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(input, iIntValue, kVarD.c().getStart().intValue());
            sb2.append(transform.invoke(kVarD));
            iIntValue = kVarD.c().d().intValue() + 1;
            kVarD = kVarD.next();
            if (iIntValue >= length) {
                break;
            }
        } while (kVarD != null);
        if (iIntValue < length) {
            sb2.append(input, iIntValue, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public final List<String> m(CharSequence input, int limit) {
        kotlin.jvm.internal.s.i(input, "input");
        g0.K0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return kotlin.collections.u.e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? f40.k.j(limit, 10) : 10);
        int i11 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i11 >= 0 && arrayList.size() == i11) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern) {
        kotlin.jvm.internal.s.i(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.s.h(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern, q option) {
        kotlin.jvm.internal.s.i(pattern, "pattern");
        kotlin.jvm.internal.s.i(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.b(option.getValue()));
        kotlin.jvm.internal.s.h(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern, Set<? extends q> options) {
        kotlin.jvm.internal.s.i(pattern, "pattern");
        kotlin.jvm.internal.s.i(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.b(p.j(options)));
        kotlin.jvm.internal.s.h(patternCompile, "compile(...)");
        this(patternCompile);
    }
}

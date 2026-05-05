package d90;

import com.adyen.threeds2.R;
import jd0.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import lb0.KVOrderUiModel;

/* JADX INFO: compiled from: AnalyticsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:3\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*\u0004+,-./0123456B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u00012789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefgh¨\u0006i"}, d2 = {"Ld90/b;", "", "<init>", "()V", "a", "x0", "j0", "m0", "d", "e", "k0", "v", "e0", "d0", "y", "i", "a0", "t", "q", "h0", "f0", "i0", "b", "h", "l0", "s0", "k", "o", "l", "n", "m", "j", "p", "n0", "v0", "f", "w0", "c0", "b0", "p0", "o0", "r", "r0", "c", "z", "x", "q0", "g", "u0", "t0", "y0", "g0", "u", "w", "s", "Ld90/b$a;", "Ld90/b$b;", "Ld90/b$c;", "Ld90/b$d;", "Ld90/b$e;", "Ld90/b$f;", "Ld90/b$g;", "Ld90/b$h;", "Ld90/b$i;", "Ld90/b$j;", "Ld90/b$k;", "Ld90/b$l;", "Ld90/b$m;", "Ld90/b$n;", "Ld90/b$o;", "Ld90/b$p;", "Ld90/b$q;", "Ld90/b$r;", "Ld90/b$t;", "Ld90/b$u;", "Ld90/b$v;", "Ld90/b$w;", "Ld90/b$x;", "Ld90/b$y;", "Ld90/b$z;", "Ld90/b$a0;", "Ld90/b$b0;", "Ld90/b$c0;", "Ld90/b$d0;", "Ld90/b$e0;", "Ld90/b$f0;", "Ld90/b$g0;", "Ld90/b$h0;", "Ld90/b$i0;", "Ld90/b$j0;", "Ld90/b$k0;", "Ld90/b$l0;", "Ld90/b$m0;", "Ld90/b$n0;", "Ld90/b$o0;", "Ld90/b$p0;", "Ld90/b$q0;", "Ld90/b$r0;", "Ld90/b$s0;", "Ld90/b$t0;", "Ld90/b$u0;", "Ld90/b$v0;", "Ld90/b$w0;", "Ld90/b$x0;", "Ld90/b$y0;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld90/b$h0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/a;", "a", "()Ld90/a;", "Ld90/c;", "pageSection", "Ld90/c;", "c", "()Ld90/c;", "", "language", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class h0 extends b {
        public final a a() {
            throw null;
        }

        public final String b() {
            throw null;
        }

        public final c c() {
            throw null;
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }

    /* JADX INFO: renamed from: d90.b$a0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$a0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class InvalidLinkPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidLinkPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvalidLinkPage)) {
                return false;
            }
            InvalidLinkPage invalidLinkPage = (InvalidLinkPage) other;
            return this.contentGroup == invalidLinkPage.contentGroup && this.pageSection == invalidLinkPage.pageSection && s.e(this.language, invalidLinkPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "InvalidLinkPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ InvalidLinkPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$b;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AccountCreationErrorPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountCreationErrorPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountCreationErrorPage)) {
                return false;
            }
            AccountCreationErrorPage accountCreationErrorPage = (AccountCreationErrorPage) other;
            return this.contentGroup == accountCreationErrorPage.contentGroup && this.pageSection == accountCreationErrorPage.pageSection && s.e(this.language, accountCreationErrorPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AccountCreationErrorPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AccountCreationErrorPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$b0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$b0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class KVCardPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KVCardPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KVCardPage)) {
                return false;
            }
            KVCardPage kVCardPage = (KVCardPage) other;
            return this.contentGroup == kVCardPage.contentGroup && this.pageSection == kVCardPage.pageSection && s.e(this.language, kVCardPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "KVCardPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ KVCardPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$c, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$c;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AccountProfilePage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountProfilePage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountProfilePage)) {
                return false;
            }
            AccountProfilePage accountProfilePage = (AccountProfilePage) other;
            return this.contentGroup == accountProfilePage.contentGroup && this.pageSection == accountProfilePage.pageSection && s.e(this.language, accountProfilePage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AccountProfilePage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AccountProfilePage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$c0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$c0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class KVClubBenefits extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KVClubBenefits(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KVClubBenefits)) {
                return false;
            }
            KVClubBenefits kVClubBenefits = (KVClubBenefits) other;
            return this.contentGroup == kVClubBenefits.contentGroup && this.pageSection == kVClubBenefits.pageSection && s.e(this.language, kVClubBenefits.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "KVClubBenefits(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ KVClubBenefits(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$d, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$d;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AddCardByCameraPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddCardByCameraPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddCardByCameraPage)) {
                return false;
            }
            AddCardByCameraPage addCardByCameraPage = (AddCardByCameraPage) other;
            return this.contentGroup == addCardByCameraPage.contentGroup && this.pageSection == addCardByCameraPage.pageSection && s.e(this.language, addCardByCameraPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AddCardByCameraPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AddCardByCameraPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$d0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$d0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class LoginErrorPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginErrorPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginErrorPage)) {
                return false;
            }
            LoginErrorPage loginErrorPage = (LoginErrorPage) other;
            return this.contentGroup == loginErrorPage.contentGroup && this.pageSection == loginErrorPage.pageSection && s.e(this.language, loginErrorPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "LoginErrorPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ LoginErrorPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$e, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$e;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AddCardManuallyPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddCardManuallyPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddCardManuallyPage)) {
                return false;
            }
            AddCardManuallyPage addCardManuallyPage = (AddCardManuallyPage) other;
            return this.contentGroup == addCardManuallyPage.contentGroup && this.pageSection == addCardManuallyPage.pageSection && s.e(this.language, addCardManuallyPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AddCardManuallyPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AddCardManuallyPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$e0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$e0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class LoginPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginPage)) {
                return false;
            }
            LoginPage loginPage = (LoginPage) other;
            return this.contentGroup == loginPage.contentGroup && this.pageSection == loginPage.pageSection && s.e(this.language, loginPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "LoginPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ LoginPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$f, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$f;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AppSettingsScreen extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppSettingsScreen(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppSettingsScreen)) {
                return false;
            }
            AppSettingsScreen appSettingsScreen = (AppSettingsScreen) other;
            return this.contentGroup == appSettingsScreen.contentGroup && this.pageSection == appSettingsScreen.pageSection && s.e(this.language, appSettingsScreen.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AppSettingsScreen(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AppSettingsScreen(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$f0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$f0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class MemberCreateAccountPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MemberCreateAccountPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberCreateAccountPage)) {
                return false;
            }
            MemberCreateAccountPage memberCreateAccountPage = (MemberCreateAccountPage) other;
            return this.contentGroup == memberCreateAccountPage.contentGroup && this.pageSection == memberCreateAccountPage.pageSection && s.e(this.language, memberCreateAccountPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "MemberCreateAccountPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ MemberCreateAccountPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$g0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$g0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class MyKruidvatPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyKruidvatPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyKruidvatPage)) {
                return false;
            }
            MyKruidvatPage myKruidvatPage = (MyKruidvatPage) other;
            return this.contentGroup == myKruidvatPage.contentGroup && this.pageSection == myKruidvatPage.pageSection && s.e(this.language, myKruidvatPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "MyKruidvatPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ MyKruidvatPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.LOYALTY : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$i, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$i;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ChangePasswordPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangePasswordPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangePasswordPage)) {
                return false;
            }
            ChangePasswordPage changePasswordPage = (ChangePasswordPage) other;
            return this.contentGroup == changePasswordPage.contentGroup && this.pageSection == changePasswordPage.pageSection && s.e(this.language, changePasswordPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "ChangePasswordPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ ChangePasswordPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$i0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$i0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class NotMemberCreateAccountPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotMemberCreateAccountPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotMemberCreateAccountPage)) {
                return false;
            }
            NotMemberCreateAccountPage notMemberCreateAccountPage = (NotMemberCreateAccountPage) other;
            return this.contentGroup == notMemberCreateAccountPage.contentGroup && this.pageSection == notMemberCreateAccountPage.pageSection && s.e(this.language, notMemberCreateAccountPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "NotMemberCreateAccountPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ NotMemberCreateAccountPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$j, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$j;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutDeliveryMethodPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutDeliveryMethodPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutDeliveryMethodPage)) {
                return false;
            }
            CheckoutDeliveryMethodPage checkoutDeliveryMethodPage = (CheckoutDeliveryMethodPage) other;
            return this.contentGroup == checkoutDeliveryMethodPage.contentGroup && this.pageSection == checkoutDeliveryMethodPage.pageSection && s.e(this.language, checkoutDeliveryMethodPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutDeliveryMethodPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutDeliveryMethodPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$j0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$j0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class NotMemberLoginPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotMemberLoginPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotMemberLoginPage)) {
                return false;
            }
            NotMemberLoginPage notMemberLoginPage = (NotMemberLoginPage) other;
            return this.contentGroup == notMemberLoginPage.contentGroup && this.pageSection == notMemberLoginPage.pageSection && s.e(this.language, notMemberLoginPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "NotMemberLoginPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ NotMemberLoginPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$k, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$k;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutEnterEmailPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutEnterEmailPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutEnterEmailPage)) {
                return false;
            }
            CheckoutEnterEmailPage checkoutEnterEmailPage = (CheckoutEnterEmailPage) other;
            return this.contentGroup == checkoutEnterEmailPage.contentGroup && this.pageSection == checkoutEnterEmailPage.pageSection && s.e(this.language, checkoutEnterEmailPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutEnterEmailPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutEnterEmailPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$k0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$k0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class NotMemberRegistrationPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotMemberRegistrationPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotMemberRegistrationPage)) {
                return false;
            }
            NotMemberRegistrationPage notMemberRegistrationPage = (NotMemberRegistrationPage) other;
            return this.contentGroup == notMemberRegistrationPage.contentGroup && this.pageSection == notMemberRegistrationPage.pageSection && s.e(this.language, notMemberRegistrationPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "NotMemberRegistrationPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ NotMemberRegistrationPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$l, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$l;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutGuestRegistrationPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutGuestRegistrationPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutGuestRegistrationPage)) {
                return false;
            }
            CheckoutGuestRegistrationPage checkoutGuestRegistrationPage = (CheckoutGuestRegistrationPage) other;
            return this.contentGroup == checkoutGuestRegistrationPage.contentGroup && this.pageSection == checkoutGuestRegistrationPage.pageSection && s.e(this.language, checkoutGuestRegistrationPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutGuestRegistrationPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutGuestRegistrationPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$m, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$m;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutIncompleteProfilePage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutIncompleteProfilePage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutIncompleteProfilePage)) {
                return false;
            }
            CheckoutIncompleteProfilePage checkoutIncompleteProfilePage = (CheckoutIncompleteProfilePage) other;
            return this.contentGroup == checkoutIncompleteProfilePage.contentGroup && this.pageSection == checkoutIncompleteProfilePage.pageSection && s.e(this.language, checkoutIncompleteProfilePage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutIncompleteProfilePage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutIncompleteProfilePage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$m0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$m0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OptInPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptInPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OptInPage)) {
                return false;
            }
            OptInPage optInPage = (OptInPage) other;
            return this.contentGroup == optInPage.contentGroup && this.pageSection == optInPage.pageSection && s.e(this.language, optInPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "OptInPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ OptInPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$n, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$n;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutLoggedInSixteenPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutLoggedInSixteenPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutLoggedInSixteenPage)) {
                return false;
            }
            CheckoutLoggedInSixteenPage checkoutLoggedInSixteenPage = (CheckoutLoggedInSixteenPage) other;
            return this.contentGroup == checkoutLoggedInSixteenPage.contentGroup && this.pageSection == checkoutLoggedInSixteenPage.pageSection && s.e(this.language, checkoutLoggedInSixteenPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutLoggedInSixteenPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutLoggedInSixteenPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$o, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$o;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutMemberLoginPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutMemberLoginPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutMemberLoginPage)) {
                return false;
            }
            CheckoutMemberLoginPage checkoutMemberLoginPage = (CheckoutMemberLoginPage) other;
            return this.contentGroup == checkoutMemberLoginPage.contentGroup && this.pageSection == checkoutMemberLoginPage.pageSection && s.e(this.language, checkoutMemberLoginPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutMemberLoginPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutMemberLoginPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$o0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$o0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OrderDetailsPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderDetailsPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderDetailsPage)) {
                return false;
            }
            OrderDetailsPage orderDetailsPage = (OrderDetailsPage) other;
            return this.contentGroup == orderDetailsPage.contentGroup && this.pageSection == orderDetailsPage.pageSection && s.e(this.language, orderDetailsPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "OrderDetailsPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ OrderDetailsPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$p, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$p;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CheckoutPaymentPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutPaymentPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutPaymentPage)) {
                return false;
            }
            CheckoutPaymentPage checkoutPaymentPage = (CheckoutPaymentPage) other;
            return this.contentGroup == checkoutPaymentPage.contentGroup && this.pageSection == checkoutPaymentPage.pageSection && s.e(this.language, checkoutPaymentPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CheckoutPaymentPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CheckoutPaymentPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$p0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$p0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OrderHistoryPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderHistoryPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderHistoryPage)) {
                return false;
            }
            OrderHistoryPage orderHistoryPage = (OrderHistoryPage) other;
            return this.contentGroup == orderHistoryPage.contentGroup && this.pageSection == orderHistoryPage.pageSection && s.e(this.language, orderHistoryPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "OrderHistoryPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ OrderHistoryPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$q, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$q;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ClubMemberRegistrationPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClubMemberRegistrationPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClubMemberRegistrationPage)) {
                return false;
            }
            ClubMemberRegistrationPage clubMemberRegistrationPage = (ClubMemberRegistrationPage) other;
            return this.contentGroup == clubMemberRegistrationPage.contentGroup && this.pageSection == clubMemberRegistrationPage.pageSection && s.e(this.language, clubMemberRegistrationPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "ClubMemberRegistrationPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ ClubMemberRegistrationPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$q0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$q0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PTLPPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PTLPPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PTLPPage)) {
                return false;
            }
            PTLPPage pTLPPage = (PTLPPage) other;
            return this.contentGroup == pTLPPage.contentGroup && this.pageSection == pTLPPage.pageSection && s.e(this.language, pTLPPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "PTLPPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ PTLPPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PTLP : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$r, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$r;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CommunicationPreferencesPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CommunicationPreferencesPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommunicationPreferencesPage)) {
                return false;
            }
            CommunicationPreferencesPage communicationPreferencesPage = (CommunicationPreferencesPage) other;
            return this.contentGroup == communicationPreferencesPage.contentGroup && this.pageSection == communicationPreferencesPage.pageSection && s.e(this.language, communicationPreferencesPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CommunicationPreferencesPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CommunicationPreferencesPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$r0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$r0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PersonalDetailsPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalDetailsPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PersonalDetailsPage)) {
                return false;
            }
            PersonalDetailsPage personalDetailsPage = (PersonalDetailsPage) other;
            return this.contentGroup == personalDetailsPage.contentGroup && this.pageSection == personalDetailsPage.pageSection && s.e(this.language, personalDetailsPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "PersonalDetailsPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ PersonalDetailsPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$t, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$t;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CreatePasswordPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePasswordPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreatePasswordPage)) {
                return false;
            }
            CreatePasswordPage createPasswordPage = (CreatePasswordPage) other;
            return this.contentGroup == createPasswordPage.contentGroup && this.pageSection == createPasswordPage.pageSection && s.e(this.language, createPasswordPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CreatePasswordPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ CreatePasswordPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$v, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$v;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class EmailAutodetectPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmailAutodetectPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmailAutodetectPage)) {
                return false;
            }
            EmailAutodetectPage emailAutodetectPage = (EmailAutodetectPage) other;
            return this.contentGroup == emailAutodetectPage.contentGroup && this.pageSection == emailAutodetectPage.pageSection && s.e(this.language, emailAutodetectPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "EmailAutodetectPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ EmailAutodetectPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$v0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$v0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class StoreFinderScreen extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreFinderScreen(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreFinderScreen)) {
                return false;
            }
            StoreFinderScreen storeFinderScreen = (StoreFinderScreen) other;
            return this.contentGroup == storeFinderScreen.contentGroup && this.pageSection == storeFinderScreen.pageSection && s.e(this.language, storeFinderScreen.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "StoreFinderScreen(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ StoreFinderScreen(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$w, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$w;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ErrorPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorPage)) {
                return false;
            }
            ErrorPage errorPage = (ErrorPage) other;
            return this.contentGroup == errorPage.contentGroup && this.pageSection == errorPage.pageSection && s.e(this.language, errorPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "ErrorPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ ErrorPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ERRORS : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$w0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$w0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TermsAndConditionsPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TermsAndConditionsPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermsAndConditionsPage)) {
                return false;
            }
            TermsAndConditionsPage termsAndConditionsPage = (TermsAndConditionsPage) other;
            return this.contentGroup == termsAndConditionsPage.contentGroup && this.pageSection == termsAndConditionsPage.pageSection && s.e(this.language, termsAndConditionsPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "TermsAndConditionsPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ TermsAndConditionsPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PROFILE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$x, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$x;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class FoldersPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FoldersPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FoldersPage)) {
                return false;
            }
            FoldersPage foldersPage = (FoldersPage) other;
            return this.contentGroup == foldersPage.contentGroup && this.pageSection == foldersPage.pageSection && s.e(this.language, foldersPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "FoldersPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ FoldersPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.FOLDERS : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$x0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$x0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class WelcomePage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WelcomePage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WelcomePage)) {
                return false;
            }
            WelcomePage welcomePage = (WelcomePage) other;
            return this.contentGroup == welcomePage.contentGroup && this.pageSection == welcomePage.pageSection && s.e(this.language, welcomePage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "WelcomePage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ WelcomePage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$y, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Ld90/b$y;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ForgotPasswordPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ForgotPasswordPage(a contentGroup, c pageSection, String language) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ForgotPasswordPage)) {
                return false;
            }
            ForgotPasswordPage forgotPasswordPage = (ForgotPasswordPage) other;
            return this.contentGroup == forgotPasswordPage.contentGroup && this.pageSection == forgotPasswordPage.pageSection && s.e(this.language, forgotPasswordPage.language);
        }

        public int hashCode() {
            return (((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "ForgotPasswordPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ ForgotPasswordPage(a aVar, c cVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.ONBOARDING : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str);
        }
    }

    /* JADX INFO: renamed from: d90.b$a, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, d2 = {"Ld90/b$a;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "<init>", "(Ljava/lang/String;Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ld90/c;", "()Ld90/c;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AccountAddPointsPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountAddPointsPage(String pageName, a contentGroup, c pageSection, String language) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountAddPointsPage)) {
                return false;
            }
            AccountAddPointsPage accountAddPointsPage = (AccountAddPointsPage) other;
            return s.e(this.pageName, accountAddPointsPage.pageName) && this.contentGroup == accountAddPointsPage.contentGroup && this.pageSection == accountAddPointsPage.pageSection && s.e(this.language, accountAddPointsPage.language);
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "AccountAddPointsPage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ AccountAddPointsPage(String str, a aVar, c cVar, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? a.PROFILE : aVar, (i11 & 4) != 0 ? c.SHOPPING : cVar, (i11 & 8) != 0 ? nl.kruidvat.customer.app.core.b.c() : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$g, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, d2 = {"Ld90/b$g;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "<init>", "(Ljava/lang/String;Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ld90/c;", "()Ld90/c;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class BabyClubPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BabyClubPage(String pageName, a contentGroup, c pageSection, String language) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BabyClubPage)) {
                return false;
            }
            BabyClubPage babyClubPage = (BabyClubPage) other;
            return s.e(this.pageName, babyClubPage.pageName) && this.contentGroup == babyClubPage.contentGroup && this.pageSection == babyClubPage.pageSection && s.e(this.language, babyClubPage.language);
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "BabyClubPage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ BabyClubPage(String str, a aVar, c cVar, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? a.LOYALTY : aVar, (i11 & 4) != 0 ? c.SHOPPING : cVar, (i11 & 8) != 0 ? nl.kruidvat.customer.app.core.b.c() : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$h, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Ld90/b$h;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "eventContext", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "e", "getEventContext", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class CartPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String eventContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CartPage(a contentGroup, c pageSection, String language, String eventContext) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            s.i(eventContext, "eventContext");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
            this.eventContext = eventContext;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CartPage)) {
                return false;
            }
            CartPage cartPage = (CartPage) other;
            return this.contentGroup == cartPage.contentGroup && this.pageSection == cartPage.pageSection && s.e(this.language, cartPage.language) && s.e(this.eventContext, cartPage.eventContext);
        }

        public int hashCode() {
            return (((((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31) + this.eventContext.hashCode();
        }

        public String toString() {
            return "CartPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ", eventContext=" + this.eventContext + ")";
        }

        public /* synthetic */ CartPage(a aVar, c cVar, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CART_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str, (i11 & 8) != 0 ? "online" : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$l0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Ld90/b$l0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "eventContext", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "e", "getEventContext", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OfflineShoppingList extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String eventContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfflineShoppingList(a contentGroup, c pageSection, String language, String eventContext) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            s.i(eventContext, "eventContext");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
            this.eventContext = eventContext;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfflineShoppingList)) {
                return false;
            }
            OfflineShoppingList offlineShoppingList = (OfflineShoppingList) other;
            return this.contentGroup == offlineShoppingList.contentGroup && this.pageSection == offlineShoppingList.pageSection && s.e(this.language, offlineShoppingList.language) && s.e(this.eventContext, offlineShoppingList.eventContext);
        }

        public int hashCode() {
            return (((((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31) + this.eventContext.hashCode();
        }

        public String toString() {
            return "OfflineShoppingList(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ", eventContext=" + this.eventContext + ")";
        }

        public /* synthetic */ OfflineShoppingList(a aVar, c cVar, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CART_PAGE : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str, (i11 & 8) != 0 ? "offline" : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$n0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, d2 = {"Ld90/b$n0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "Llb0/i;", "order", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;Llb0/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "d", "()Ld90/c;", "Ljava/lang/String;", "e", "Llb0/i;", "()Llb0/i;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class OrderConfirmationPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final KVOrderUiModel order;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderConfirmationPage(a contentGroup, c pageSection, String language, KVOrderUiModel kVOrderUiModel) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
            this.order = kVOrderUiModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final KVOrderUiModel getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderConfirmationPage)) {
                return false;
            }
            OrderConfirmationPage orderConfirmationPage = (OrderConfirmationPage) other;
            return this.contentGroup == orderConfirmationPage.contentGroup && this.pageSection == orderConfirmationPage.pageSection && s.e(this.language, orderConfirmationPage.language) && s.e(this.order, orderConfirmationPage.order);
        }

        public int hashCode() {
            int iHashCode = ((((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31;
            KVOrderUiModel kVOrderUiModel = this.order;
            return iHashCode + (kVOrderUiModel == null ? 0 : kVOrderUiModel.hashCode());
        }

        public String toString() {
            return "OrderConfirmationPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ", order=" + this.order + ")";
        }

        public /* synthetic */ OrderConfirmationPage(a aVar, c cVar, String str, KVOrderUiModel kVOrderUiModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.CHECKOUT : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str, (i11 & 8) != 0 ? null : kVOrderUiModel);
        }
    }

    /* JADX INFO: renamed from: d90.b$u0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, d2 = {"Ld90/b$u0;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "<init>", "(Ljava/lang/String;Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ld90/c;", "()Ld90/c;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SearchPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchPage(String pageName, a contentGroup, c pageSection, String language) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchPage)) {
                return false;
            }
            SearchPage searchPage = (SearchPage) other;
            return s.e(this.pageName, searchPage.pageName) && this.contentGroup == searchPage.contentGroup && this.pageSection == searchPage.pageSection && s.e(this.language, searchPage.language);
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "SearchPage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ SearchPage(String str, a aVar, c cVar, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? a.SEARCH : aVar, (i11 & 4) != 0 ? c.SHOPPING : cVar, (i11 & 8) != 0 ? nl.kruidvat.customer.app.core.b.c() : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$y0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, d2 = {"Ld90/b$y0;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "<init>", "(Ljava/lang/String;Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ld90/c;", "()Ld90/c;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class WishListPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WishListPage(String pageName, a contentGroup, c pageSection, String language) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WishListPage)) {
                return false;
            }
            WishListPage wishListPage = (WishListPage) other;
            return s.e(this.pageName, wishListPage.pageName) && this.contentGroup == wishListPage.contentGroup && this.pageSection == wishListPage.pageSection && s.e(this.language, wishListPage.language);
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "WishListPage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ WishListPage(String str, a aVar, c cVar, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "Wishlist" : str, (i11 & 2) != 0 ? a.WISHLIST : aVar, (i11 & 4) != 0 ? c.SHOPPING : cVar, (i11 & 8) != 0 ? nl.kruidvat.customer.app.core.b.c() : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$z, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, d2 = {"Ld90/b$z;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "language", "<init>", "(Ljava/lang/String;Ld90/a;Ld90/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ld90/c;", "()Ld90/c;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class HomePage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HomePage(String pageName, a contentGroup, c pageSection, String language) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HomePage)) {
                return false;
            }
            HomePage homePage = (HomePage) other;
            return s.e(this.pageName, homePage.pageName) && this.contentGroup == homePage.contentGroup && this.pageSection == homePage.pageSection && s.e(this.language, homePage.language);
        }

        public int hashCode() {
            return (((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "HomePage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ")";
        }

        public /* synthetic */ HomePage(String str, a aVar, c cVar, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "Homepage" : str, (i11 & 2) != 0 ? a.HOMEPAGE : aVar, (i11 & 4) != 0 ? c.SHOPPING : cVar, (i11 & 8) != 0 ? nl.kruidvat.customer.app.core.b.c() : str2);
        }
    }

    /* JADX INFO: renamed from: d90.b$u, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001e\u0010\r¨\u0006!"}, d2 = {"Ld90/b$u;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "campaignName", "promotionNumber", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "()Ld90/a;", "c", "Ld90/c;", "d", "()Ld90/c;", "Ljava/lang/String;", "e", "a", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class DigitalSavingsCampaignPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String campaignName;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final String promotionNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DigitalSavingsCampaignPage(a contentGroup, c pageSection, String language, String campaignName, String promotionNumber) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            s.i(campaignName, "campaignName");
            s.i(promotionNumber, "promotionNumber");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
            this.campaignName = campaignName;
            this.promotionNumber = promotionNumber;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCampaignName() {
            return this.campaignName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPromotionNumber() {
            return this.promotionNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DigitalSavingsCampaignPage)) {
                return false;
            }
            DigitalSavingsCampaignPage digitalSavingsCampaignPage = (DigitalSavingsCampaignPage) other;
            return this.contentGroup == digitalSavingsCampaignPage.contentGroup && this.pageSection == digitalSavingsCampaignPage.pageSection && s.e(this.language, digitalSavingsCampaignPage.language) && s.e(this.campaignName, digitalSavingsCampaignPage.campaignName) && s.e(this.promotionNumber, digitalSavingsCampaignPage.promotionNumber);
        }

        public int hashCode() {
            return (((((((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31) + this.campaignName.hashCode()) * 31) + this.promotionNumber.hashCode();
        }

        public String toString() {
            return "DigitalSavingsCampaignPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ", campaignName=" + this.campaignName + ", promotionNumber=" + this.promotionNumber + ")";
        }

        public /* synthetic */ DigitalSavingsCampaignPage(a aVar, c cVar, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.LOYALTY : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: d90.b$s0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b \u0010\u000e¨\u0006#"}, d2 = {"Ld90/b$s0;", "Ld90/b;", "Ld90/a;", "contentGroup", "Ld90/c;", "pageSection", "", "language", "prodId", "sku", "productName", "<init>", "(Ld90/a;Ld90/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ld90/a;", "a", "()Ld90/a;", "c", "Ld90/c;", "()Ld90/c;", "d", "Ljava/lang/String;", "e", "f", "g", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductDetailPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String prodId;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sku;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final String productName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDetailPage(a contentGroup, c pageSection, String language, String prodId, String sku, String productName) {
            super(null);
            s.i(contentGroup, "contentGroup");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            s.i(prodId, "prodId");
            s.i(sku, "sku");
            s.i(productName, "productName");
            this.contentGroup = contentGroup;
            this.pageSection = pageSection;
            this.language = language;
            this.prodId = prodId;
            this.sku = sku;
            this.productName = productName;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getProdId() {
            return this.prodId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductDetailPage)) {
                return false;
            }
            ProductDetailPage productDetailPage = (ProductDetailPage) other;
            return this.contentGroup == productDetailPage.contentGroup && this.pageSection == productDetailPage.pageSection && s.e(this.language, productDetailPage.language) && s.e(this.prodId, productDetailPage.prodId) && s.e(this.sku, productDetailPage.sku) && s.e(this.productName, productDetailPage.productName);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSku() {
            return this.sku;
        }

        public int hashCode() {
            return (((((((((this.contentGroup.hashCode() * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31) + this.prodId.hashCode()) * 31) + this.sku.hashCode()) * 31) + this.productName.hashCode();
        }

        public String toString() {
            return "ProductDetailPage(contentGroup=" + this.contentGroup + ", pageSection=" + this.pageSection + ", language=" + this.language + ", prodId=" + this.prodId + ", sku=" + this.sku + ", productName=" + this.productName + ")";
        }

        public /* synthetic */ ProductDetailPage(a aVar, c cVar, String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? a.PDP : aVar, (i11 & 2) != 0 ? c.SHOPPING : cVar, (i11 & 4) != 0 ? nl.kruidvat.customer.app.core.b.c() : str, str2, str3, (i11 & 32) != 0 ? "" : str4);
        }
    }

    /* JADX INFO: renamed from: d90.b$t0, reason: from toString */
    /* JADX INFO: compiled from: AnalyticsScreen.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b!\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b(\u0010\u0011¨\u0006*"}, d2 = {"Ld90/b$t0;", "Ld90/b;", "", "pageName", "Ld90/a;", "contentGroup", "Ljd0/g;", "viewType", "Ld90/c;", "pageSection", "language", "pageCategoryName", "pageCategoryId", "searchTerms", "<init>", "(Ljava/lang/String;Ld90/a;Ljd0/g;Ld90/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "e", "c", "Ld90/a;", "a", "()Ld90/a;", "d", "Ljd0/g;", "h", "()Ljd0/g;", "Ld90/c;", "f", "()Ld90/c;", "g", "i", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ProductListPage extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageName;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final a contentGroup;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final g viewType;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final c pageSection;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final String language;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageCategoryName;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final String pageCategoryId;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final String searchTerms;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductListPage(String pageName, a contentGroup, g viewType, c pageSection, String language, String str, String str2, String str3) {
            super(null);
            s.i(pageName, "pageName");
            s.i(contentGroup, "contentGroup");
            s.i(viewType, "viewType");
            s.i(pageSection, "pageSection");
            s.i(language, "language");
            this.pageName = pageName;
            this.contentGroup = contentGroup;
            this.viewType = viewType;
            this.pageSection = pageSection;
            this.language = language;
            this.pageCategoryName = str;
            this.pageCategoryId = str2;
            this.searchTerms = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentGroup() {
            return this.contentGroup;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageCategoryId() {
            return this.pageCategoryId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPageCategoryName() {
            return this.pageCategoryName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductListPage)) {
                return false;
            }
            ProductListPage productListPage = (ProductListPage) other;
            return s.e(this.pageName, productListPage.pageName) && this.contentGroup == productListPage.contentGroup && this.viewType == productListPage.viewType && this.pageSection == productListPage.pageSection && s.e(this.language, productListPage.language) && s.e(this.pageCategoryName, productListPage.pageCategoryName) && s.e(this.pageCategoryId, productListPage.pageCategoryId) && s.e(this.searchTerms, productListPage.searchTerms);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final c getPageSection() {
            return this.pageSection;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getSearchTerms() {
            return this.searchTerms;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final g getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.pageName.hashCode() * 31) + this.contentGroup.hashCode()) * 31) + this.viewType.hashCode()) * 31) + this.pageSection.hashCode()) * 31) + this.language.hashCode()) * 31;
            String str = this.pageCategoryName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.pageCategoryId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.searchTerms;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "ProductListPage(pageName=" + this.pageName + ", contentGroup=" + this.contentGroup + ", viewType=" + this.viewType + ", pageSection=" + this.pageSection + ", language=" + this.language + ", pageCategoryName=" + this.pageCategoryName + ", pageCategoryId=" + this.pageCategoryId + ", searchTerms=" + this.searchTerms + ")";
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ ProductListPage(java.lang.String r10, d90.a r11, jd0.g r12, d90.c r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            /*
                r9 = this;
                r0 = r18
                r1 = r0 & 8
                if (r1 == 0) goto L8
                d90.c r13 = d90.c.SHOPPING
            L8:
                r4 = r13
                r13 = r0 & 16
                if (r13 == 0) goto L13
                java.lang.String r13 = nl.kruidvat.customer.app.core.b.c()
                r5 = r13
                goto L14
            L13:
                r5 = r14
            L14:
                r13 = r0 & 32
                r1 = 0
                if (r13 == 0) goto L1b
                r6 = r1
                goto L1c
            L1b:
                r6 = r15
            L1c:
                r13 = r0 & 64
                if (r13 == 0) goto L22
                r7 = r1
                goto L24
            L22:
                r7 = r16
            L24:
                r13 = r0 & 128(0x80, float:1.8E-43)
                if (r13 == 0) goto L2e
                r8 = r1
                r0 = r9
                r2 = r11
                r3 = r12
                r1 = r10
                goto L34
            L2e:
                r8 = r17
                r0 = r9
                r1 = r10
                r2 = r11
                r3 = r12
            L34:
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: d90.b.ProductListPage.<init>(java.lang.String, d90.a, jd0.g, d90.c, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }
}

package da0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: APDItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0011\u000b\rB-\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lda0/b;", "", "", "sectionTitle", "Lkotlin/Function0;", "Ll30/j0;", "sectionContent", "", "showArrow", "<init>", "(Ljava/lang/String;Lz30/p;Z)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lz30/p;", "()Lz30/p;", "c", "Z", "()Z", "Lda0/b$a;", "Lda0/b$b;", "Lda0/b$c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String sectionTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.p<InterfaceC3901q, Integer, j0> sectionContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean showArrow;

    /* JADX INFO: renamed from: da0.b$a, reason: from toString */
    /* JADX INFO: compiled from: APDItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\u0016\u0010\u001c¨\u0006#"}, d2 = {"Lda0/b$a;", "Lda0/b;", "", "sectionTitle", "Lkotlin/Function0;", "Ll30/j0;", "sectionContent", "", "showArrow", "sheetTitle", "sheetContent", "<init>", "(Ljava/lang/String;Lz30/p;ZLjava/lang/String;Lz30/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lz30/p;", "a", "()Lz30/p;", "f", "Z", "c", "()Z", "g", "h", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class BottomSheetItem extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sectionTitle;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.p<InterfaceC3901q, Integer, j0> sectionContent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showArrow;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sheetTitle;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.p<InterfaceC3901q, Integer, j0> sheetContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BottomSheetItem(String sectionTitle, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11, String str, z30.p<? super InterfaceC3901q, ? super Integer, j0> sheetContent) {
            super(sectionTitle, pVar, z11, null);
            kotlin.jvm.internal.s.i(sectionTitle, "sectionTitle");
            kotlin.jvm.internal.s.i(sheetContent, "sheetContent");
            this.sectionTitle = sectionTitle;
            this.sectionContent = pVar;
            this.showArrow = z11;
            this.sheetTitle = str;
            this.sheetContent = sheetContent;
        }

        @Override // da0.b
        public z30.p<InterfaceC3901q, Integer, j0> a() {
            return this.sectionContent;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getSectionTitle() {
            return this.sectionTitle;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getShowArrow() {
            return this.showArrow;
        }

        public final z30.p<InterfaceC3901q, Integer, j0> d() {
            return this.sheetContent;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSheetTitle() {
            return this.sheetTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheetItem)) {
                return false;
            }
            BottomSheetItem bottomSheetItem = (BottomSheetItem) other;
            return kotlin.jvm.internal.s.e(this.sectionTitle, bottomSheetItem.sectionTitle) && kotlin.jvm.internal.s.e(this.sectionContent, bottomSheetItem.sectionContent) && this.showArrow == bottomSheetItem.showArrow && kotlin.jvm.internal.s.e(this.sheetTitle, bottomSheetItem.sheetTitle) && kotlin.jvm.internal.s.e(this.sheetContent, bottomSheetItem.sheetContent);
        }

        public int hashCode() {
            int iHashCode = this.sectionTitle.hashCode() * 31;
            z30.p<InterfaceC3901q, Integer, j0> pVar = this.sectionContent;
            int iHashCode2 = (((iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31) + Boolean.hashCode(this.showArrow)) * 31;
            String str = this.sheetTitle;
            return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.sheetContent.hashCode();
        }

        public String toString() {
            return "BottomSheetItem(sectionTitle=" + this.sectionTitle + ", sectionContent=" + this.sectionContent + ", showArrow=" + this.showArrow + ", sheetTitle=" + this.sheetTitle + ", sheetContent=" + this.sheetContent + ")";
        }
    }

    /* JADX INFO: renamed from: da0.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: APDItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\r\u0010\u0016¨\u0006\u001f"}, d2 = {"Lda0/b$b;", "Lda0/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "sectionTitle", "Lkotlin/Function0;", "Ll30/j0;", "e", "Lz30/p;", "a", "()Lz30/p;", "sectionContent", "f", "Z", "c", "()Z", "showArrow", "g", "content", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ComposableItem extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sectionTitle;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.p<InterfaceC3901q, Integer, j0> sectionContent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showArrow;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.p<InterfaceC3901q, Integer, j0> content;

        @Override // da0.b
        public z30.p<InterfaceC3901q, Integer, j0> a() {
            return this.sectionContent;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getSectionTitle() {
            return this.sectionTitle;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getShowArrow() {
            return this.showArrow;
        }

        public final z30.p<InterfaceC3901q, Integer, j0> d() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComposableItem)) {
                return false;
            }
            ComposableItem composableItem = (ComposableItem) other;
            return kotlin.jvm.internal.s.e(this.sectionTitle, composableItem.sectionTitle) && kotlin.jvm.internal.s.e(this.sectionContent, composableItem.sectionContent) && this.showArrow == composableItem.showArrow && kotlin.jvm.internal.s.e(this.content, composableItem.content);
        }

        public int hashCode() {
            int iHashCode = this.sectionTitle.hashCode() * 31;
            z30.p<InterfaceC3901q, Integer, j0> pVar = this.sectionContent;
            return ((((iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31) + Boolean.hashCode(this.showArrow)) * 31) + this.content.hashCode();
        }

        public String toString() {
            return "ComposableItem(sectionTitle=" + this.sectionTitle + ", sectionContent=" + this.sectionContent + ", showArrow=" + this.showArrow + ", content=" + this.content + ")";
        }
    }

    public /* synthetic */ b(String str, z30.p pVar, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, pVar, z11);
    }

    public z30.p<InterfaceC3901q, Integer, j0> a() {
        return this.sectionContent;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getSectionTitle() {
        return this.sectionTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getShowArrow() {
        return this.showArrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b(String str, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11) {
        this.sectionTitle = str;
        this.sectionContent = pVar;
        this.showArrow = z11;
    }

    /* JADX INFO: renamed from: da0.b$c, reason: from toString */
    /* JADX INFO: compiled from: APDItem.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b \u0010\u0011¨\u0006)"}, d2 = {"Lda0/b$c;", "Lda0/b;", "", "sectionTitle", "Lkotlin/Function0;", "Ll30/j0;", "sectionContent", "", "showArrow", "sheetTitle", "", "Lda0/a;", "sheetGroups", "sheetVideoUrl", "<init>", "(Ljava/lang/String;Lz30/p;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lz30/p;", "a", "()Lz30/p;", "f", "Z", "c", "()Z", "g", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TextBottomSheetItem extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sectionTitle;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.p<InterfaceC3901q, Integer, j0> sectionContent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showArrow;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sheetTitle;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<APDGroup> sheetGroups;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final String sheetVideoUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TextBottomSheetItem(String sectionTitle, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11, String str, List<APDGroup> sheetGroups, String str2) {
            super(sectionTitle, pVar, z11, null);
            kotlin.jvm.internal.s.i(sectionTitle, "sectionTitle");
            kotlin.jvm.internal.s.i(sheetGroups, "sheetGroups");
            this.sectionTitle = sectionTitle;
            this.sectionContent = pVar;
            this.showArrow = z11;
            this.sheetTitle = str;
            this.sheetGroups = sheetGroups;
            this.sheetVideoUrl = str2;
        }

        @Override // da0.b
        public z30.p<InterfaceC3901q, Integer, j0> a() {
            return this.sectionContent;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getSectionTitle() {
            return this.sectionTitle;
        }

        @Override // da0.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getShowArrow() {
            return this.showArrow;
        }

        public final List<APDGroup> d() {
            return this.sheetGroups;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSheetTitle() {
            return this.sheetTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextBottomSheetItem)) {
                return false;
            }
            TextBottomSheetItem textBottomSheetItem = (TextBottomSheetItem) other;
            return kotlin.jvm.internal.s.e(this.sectionTitle, textBottomSheetItem.sectionTitle) && kotlin.jvm.internal.s.e(this.sectionContent, textBottomSheetItem.sectionContent) && this.showArrow == textBottomSheetItem.showArrow && kotlin.jvm.internal.s.e(this.sheetTitle, textBottomSheetItem.sheetTitle) && kotlin.jvm.internal.s.e(this.sheetGroups, textBottomSheetItem.sheetGroups) && kotlin.jvm.internal.s.e(this.sheetVideoUrl, textBottomSheetItem.sheetVideoUrl);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSheetVideoUrl() {
            return this.sheetVideoUrl;
        }

        public int hashCode() {
            int iHashCode = this.sectionTitle.hashCode() * 31;
            z30.p<InterfaceC3901q, Integer, j0> pVar = this.sectionContent;
            int iHashCode2 = (((iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31) + Boolean.hashCode(this.showArrow)) * 31;
            String str = this.sheetTitle;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.sheetGroups.hashCode()) * 31;
            String str2 = this.sheetVideoUrl;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "TextBottomSheetItem(sectionTitle=" + this.sectionTitle + ", sectionContent=" + this.sectionContent + ", showArrow=" + this.showArrow + ", sheetTitle=" + this.sheetTitle + ", sheetGroups=" + this.sheetGroups + ", sheetVideoUrl=" + this.sheetVideoUrl + ")";
        }

        public /* synthetic */ TextBottomSheetItem(String str, z30.p pVar, boolean z11, String str2, List list, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? null : pVar, (i11 & 4) != 0 ? true : z11, str2, (i11 & 16) != 0 ? u.n() : list, (i11 & 32) != 0 ? null : str3);
        }
    }
}

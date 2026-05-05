package nl.kruidvat.customer.app.ui.home;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import id0.ProductListParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: HomeNavigation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b;", "", "<init>", "()V", "m", "p", "c", "l", "d", "g", "h", "i", "e", "k", "j", "a", "f", "n", "o", "b", "Lnl/kruidvat/customer/app/ui/home/b$a;", "Lnl/kruidvat/customer/app/ui/home/b$b;", "Lnl/kruidvat/customer/app/ui/home/b$c;", "Lnl/kruidvat/customer/app/ui/home/b$d;", "Lnl/kruidvat/customer/app/ui/home/b$e;", "Lnl/kruidvat/customer/app/ui/home/b$f;", "Lnl/kruidvat/customer/app/ui/home/b$g;", "Lnl/kruidvat/customer/app/ui/home/b$h;", "Lnl/kruidvat/customer/app/ui/home/b$i;", "Lnl/kruidvat/customer/app/ui/home/b$j;", "Lnl/kruidvat/customer/app/ui/home/b$k;", "Lnl/kruidvat/customer/app/ui/home/b$l;", "Lnl/kruidvat/customer/app/ui/home/b$m;", "Lnl/kruidvat/customer/app/ui/home/b$n;", "Lnl/kruidvat/customer/app/ui/home/b$o;", "Lnl/kruidvat/customer/app/ui/home/b$p;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$a;", "Lnl/kruidvat/customer/app/ui/home/b;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Product product;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Product product) {
            super(null);
            s.i(product, "product");
            this.product = product;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Product getProduct() {
            return this.product;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$b;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "cmsId", "", "isClub", "<init>", "(Ljava/lang/String;Z)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0834b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String cmsId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isClub;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0834b(String cmsId, boolean z11) {
            super(null);
            s.i(cmsId, "cmsId");
            this.cmsId = cmsId;
            this.isClub = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCmsId() {
            return this.cmsId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsClub() {
            return this.isClub;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$c;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f54087a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$d;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "name", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String name, String str) {
            super(null);
            s.i(name, "name");
            this.name = name;
            this.url = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$e;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "number", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String number) {
            super(null);
            s.i(number, "number");
            this.number = number;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getNumber() {
            return this.number;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$f;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "pageUrlOrAccountId", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String pageUrlOrAccountId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String pageUrlOrAccountId) {
            super(null);
            s.i(pageUrlOrAccountId, "pageUrlOrAccountId");
            this.pageUrlOrAccountId = pageUrlOrAccountId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPageUrlOrAccountId() {
            return this.pageUrlOrAccountId;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$g;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f54092a = new g();

        private g() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$h;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String url) {
            super(null);
            s.i(url, "url");
            this.url = url;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$i;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f54094a = new i();

        private i() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$j;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f54095a = new j();

        private j() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$k;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "address", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String address;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String address) {
            super(null);
            s.i(address, "address");
            this.address = address;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAddress() {
            return this.address;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$l;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "orderCode", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String orderCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String orderCode) {
            super(null);
            s.i(orderCode, "orderCode");
            this.orderCode = orderCode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOrderCode() {
            return this.orderCode;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$m;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f54098a = new m();

        private m() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$n;", "Lnl/kruidvat/customer/app/ui/home/b;", "", "offerNumber", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String offerNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String offerNumber) {
            super(null);
            s.i(offerNumber, "offerNumber");
            this.offerNumber = offerNumber;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOfferNumber() {
            return this.offerNumber;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$o;", "Lnl/kruidvat/customer/app/ui/home/b;", "Lid0/r0;", "params", "<init>", "(Lid0/r0;)V", "a", "Lid0/r0;", "()Lid0/r0;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ProductListParams params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ProductListParams params) {
            super(null);
            s.i(params, "params");
            this.params = params;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ProductListParams getParams() {
            return this.params;
        }
    }

    /* JADX INFO: compiled from: HomeNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/b$p;", "Lnl/kruidvat/customer/app/ui/home/b;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f54101a = new p();

        private p() {
            super(null);
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}

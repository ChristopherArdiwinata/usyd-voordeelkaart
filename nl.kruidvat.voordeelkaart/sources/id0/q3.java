package id0;

import android.content.Context;
import android.text.Spanned;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import bz.GandalfUICMessage;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import com.ovolab.criteo.model.CriteoPlacementRendering;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import f70.b2;
import i6.j;
import id0.e4;
import ie0.ProductUiState;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kd0.CriteoBeacon;
import kotlin.C2192b1;
import kotlin.C2199e;
import kotlin.C2220l;
import kotlin.C3007e2;
import kotlin.C3047i2;
import kotlin.C3082l7;
import kotlin.C3156t4;
import kotlin.C3158t6;
import kotlin.C3270d9;
import kotlin.C3285e9;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3537v8;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2257z0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ToolbarItem;
import kotlin.Tooltip;
import kotlin.cb;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.fe;
import kotlin.lf;
import kotlin.pd;
import kotlin.qc;
import kotlin.rg;
import kotlin.yb;
import l9.w;
import ld0.ProductFiltersUiState;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.g5;
import nl.kruidvat.customer.model.PLPType;
import nl.kruidvat.customer.utils.m0;
import o4.e;
import o4.m;
import pa0.c;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductListScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aá\u0005\u0010I\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001b2\u001e\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0013\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u001a\u0010\"\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001d2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\u001b2,\u0010)\u001a(\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u00190%2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0014\u0010;\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0004\u0012\u00020\u00190\u001b2\u0018\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190\u001b2\u0014\u0010A\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0014\u0010B\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001bH\u0007¢\u0006\u0004\bI\u0010J\u001a\u001b\u0010L\u001a\u00020\u0019*\u00020K2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u0010M\u001a³\u0004\u0010W\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\f0N2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001b2\u001e\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0013\u0012\u0004\u0012\u00020\u00190\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u00112\u001a\u0010\"\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001d2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00190\u001b2,\u0010)\u001a(\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u00190%2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\u0010;\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0004\u0012\u00020\u00190\u001b2\u0018\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190\u001b2\u0014\u0010V\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0014\u0010B\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001dH\u0003¢\u0006\u0004\bW\u0010X\u001aÓ\u0001\u0010b\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020\f2\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020(2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010]2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u00190\u001b2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001bH\u0003¢\u0006\u0004\bb\u0010c\u001a£\u0001\u0010f\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010P\u001a\u0004\u0018\u00010\u00112\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010d\u001a\u00020\u00152\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003¢\u0006\u0004\bf\u0010g\u001a\u007f\u0010i\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010d\u001a\u00020\u00152\b\u0010P\u001a\u0004\u0018\u00010\u00112\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003¢\u0006\u0004\bi\u0010j\u001a\u000f\u0010k\u001a\u00020\u0019H\u0003¢\u0006\u0004\bk\u0010l¨\u0006z²\u0006\u0010\u0010m\u001a\u0004\u0018\u00010Q8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010n\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010o\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010p\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010q\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010r\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010s\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010t\u001a\u0004\u0018\u00010!8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010u\u001a\u0004\u0018\u00010&8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010v\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\u000e\u0010w\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010w\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010y\u001a\u00020x8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lid0/e4$k;", "productListUiState", "Lid0/e4$j;", "headerUiState", "Lid0/e4$h;", "actionsUiState", "Lpa0/c$b;", "eventsUiState", "Li70/g;", "Ll9/n0;", "Lie0/e0;", "pagingDataFlow", "", "", "recentSearchTerms", "Lid0/e4$m;", "offlineNoteState", "", "highlightedProductsUiState", "", "isQuicklinksEnabled", "isOffline", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "Lkotlin/Function1;", "onTogglePromoQuickFilter", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "onToggleKvBrandQuickFilter", "onToggleVisualization", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductSelected", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "onSortingSelected", "Lkotlin/Function5;", "", "Lg80/c;", "Ljd0/g;", "onToggleWishlist", "Lda0/f;", "onProductQuantityUpdated", "Lld0/b;", "filtersUiState", "onSubmitFilters", "Lpa0/c$a;", "onProcessedUiEvent", "onSearchQuery", "onSaveRecent", "onDeleteRecentTerms", "onSearchByScan", "onOpenPurchasedProducts", "onOpenWishlist", "onOpenCatalog", "onUpdateOfflineNoteText", "onToggleOfflineNoteState", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "onSelectFilter", "onToggleFilterValue", "onResetFilters", "onResetFilter", "onMedGuideClick", "onAddNote", "onManagerUrl", "onTrackBeacon", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "onViewBeacon", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", "V0", "(Lo4/m;Lid0/e4$k;Lid0/e4$j;Lid0/e4$h;Lpa0/c$b;Li70/g;Ljava/util/Set;Lid0/e4$m;Ljava/util/List;ZZLz30/a;Lz30/l;Lz30/p;Lz30/a;Lz30/p;Lz30/l;Lz30/s;Lz30/l;Lld0/b;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/p;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/p;La70/c;Lz30/l;Lz3/q;IIIIIII)V", "Lv2/r0;", "N0", "(Lv2/r0;Lid0/e4$j;)V", "Lm9/a;", "pagingItems", "offlineNote", "Lda0/k;", "onOrderWarning", "onScrolledPage", "onCloseKeyboard", "onFastlaneInfoClick", "onManageUrl", "C1", "(Lo4/m;Lm9/a;Lid0/e4$h;Lld0/b;Lid0/e4$j;Ljava/util/List;Lz30/a;Lz30/l;Lz30/p;Lid0/e4$k;Lid0/e4$m;Lz30/p;Lz30/l;Lz30/s;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/p;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/p;Lz3/q;IIII)V", "productUiState", "hasMultiplePromos", "isScrolling", "visualization", "Lkd0/h;", "criteoBeacon", "onOpenProduct", "Lda0/p;", "onClickUrl", "E0", "(Lo4/m;Lie0/e0;ZZLjd0/g;Lkd0/h;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/p;Lz30/a;Lz30/a;Lz30/l;Lz3/q;III)V", "isQuickLinksEnabled", "onOpenPreviousOrders", "o2", "(Lo4/m;ZLjava/util/Set;Lid0/e4$m;Lz30/a;Lz30/l;ZLz30/a;Lz30/a;Lz30/l;Lz30/a;Lz3/q;III)V", "onOpenProducts", "y0", "(Lo4/m;Lid0/e4$j;ZLid0/e4$m;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "m2", "(Lz3/q;I)V", "orderWarning", "collapseToolbarTitle", "showNoteConfirmationToast", "expandPromoDescription", "showSortSheet", "showFilterSheet", "showMedicalInfoSheet", "lastMedicalProduct", "lastMedicalProductIndex", "firstVisibleItemIndex", "isVisible", "Lf70/a0;", "job", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q3 {

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListEntry$1$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductUiState f37795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.o0 f37796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f37797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<f70.a0> f37798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CriteoBeacon f37799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.p<CriteoPlacementDetail, String, l30.j0> f37800g;

        /* JADX INFO: renamed from: id0.q3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductListScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListEntry$1$1$1", f = "ProductListScreen.kt", l = {1215}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0532a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37801a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CriteoBeacon f37802b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<CriteoPlacementDetail, String, l30.j0> f37803c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0532a(CriteoBeacon criteoBeacon, z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar, Continuation<? super C0532a> continuation) {
                super(2, continuation);
                this.f37802b = criteoBeacon;
                this.f37803c = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0532a(this.f37802b, this.f37803c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0532a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f37801a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f37801a = 1;
                    if (f70.y0.b(1000L, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                CriteoBeacon criteoBeacon = this.f37802b;
                CriteoPlacementDetail placementDetail = criteoBeacon != null ? criteoBeacon.getPlacementDetail() : null;
                CriteoBeacon criteoBeacon2 = this.f37802b;
                String onViewBeacon = criteoBeacon2 != null ? criteoBeacon2.getOnViewBeacon() : null;
                z30.p<CriteoPlacementDetail, String, l30.j0> pVar = this.f37803c;
                if (placementDetail != null && onViewBeacon != null) {
                    pVar.invoke(placementDetail, onViewBeacon);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(ProductUiState productUiState, f70.o0 o0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<f70.a0> interfaceC3848i22, CriteoBeacon criteoBeacon, z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37795b = productUiState;
            this.f37796c = o0Var;
            this.f37797d = interfaceC3848i2;
            this.f37798e = interfaceC3848i22;
            this.f37799f = criteoBeacon;
            this.f37800g = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37795b, this.f37796c, this.f37797d, this.f37798e, this.f37799f, this.f37800g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37794a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f37795b.getIsSponsored()) {
                if (q3.F0(this.f37797d)) {
                    f70.k.d(this.f37796c, q3.I0(this.f37798e), null, new C0532a(this.f37799f, this.f37800g, null), 2, null);
                } else {
                    b2.a.a(q3.I0(this.f37798e), null, 1, null);
                    q3.J0(this.f37798e, f70.w2.b(null, 1, null));
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListScreen$1$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f37805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.o0 f37806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3285e9 f37807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f37808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f37809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<c.a, l30.j0> f37810g;

        /* JADX INFO: compiled from: ProductListScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListScreen$1$1$1$1", f = "ProductListScreen.kt", l = {224}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37811a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3285e9 f37812b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f37813c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f37814d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ z30.l<c.a, l30.j0> f37815e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c.a f37816f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(C3285e9 c3285e9, String str, String str2, z30.l<? super c.a, l30.j0> lVar, c.a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f37812b = c3285e9;
                this.f37813c = str;
                this.f37814d = str2;
                this.f37815e = lVar;
                this.f37816f = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f37812b, this.f37813c, this.f37814d, this.f37815e, this.f37816f, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                a aVar;
                Object objF = q30.b.f();
                int i11 = this.f37811a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    C3285e9 c3285e9 = this.f37812b;
                    m0.Companion companion = nl.kruidvat.customer.utils.m0.INSTANCE;
                    kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.f45130a;
                    String str = String.format("<b>%s</b><br>%s", Arrays.copyOf(new Object[]{this.f37813c, this.f37814d}, 2));
                    kotlin.jvm.internal.s.h(str, "format(...)");
                    Spanned spannedC = companion.c(str);
                    String string = spannedC != null ? spannedC.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    EnumC3537v8 enumC3537v8 = EnumC3537v8.Short;
                    this.f37811a = 1;
                    aVar = this;
                    if (C3285e9.f(c3285e9, string, null, false, enumC3537v8, aVar, 6, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    aVar = this;
                }
                aVar.f37815e.invoke(aVar.f37816f);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(c.a aVar, f70.o0 o0Var, C3285e9 c3285e9, String str, String str2, z30.l<? super c.a, l30.j0> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f37805b = aVar;
            this.f37806c = o0Var;
            this.f37807d = c3285e9;
            this.f37808e = str;
            this.f37809f = str2;
            this.f37810g = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f37805b, this.f37806c, this.f37807d, this.f37808e, this.f37809f, this.f37810g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37804a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            c.a aVar = this.f37805b;
            if (aVar != null) {
                f70.k.d(this.f37806c, null, null, new a(this.f37807d, this.f37808e, this.f37809f, this.f37810g, aVar, null), 3, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListScreen$6$5$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37818b;

        /* JADX INFO: compiled from: ProductListScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37819a;

            static {
                int[] iArr = new int[PLPType.values().length];
                try {
                    iArr[PLPType.BRAND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PLPType.CATEGORY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PLPType.PROMOTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PLPType.SEARCH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f37819a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e4.ProductListHeaderUiState productListHeaderUiState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f37818b = productListHeaderUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f37818b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            l30.s sVarA;
            q30.b.f();
            if (this.f37817a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            PLPType plpType = this.f37818b.getPlpType();
            if (plpType == null) {
                return l30.j0.f45804a;
            }
            switch (a.f37819a[plpType.ordinal()]) {
                case 1:
                    String title = this.f37818b.getTitle();
                    if (title == null) {
                        return l30.j0.f45804a;
                    }
                    sVarA = l30.z.a("Brand page - " + title, d90.a.BRAND_PLP);
                    break;
                case 2:
                    String title2 = this.f37818b.getTitle();
                    if (title2 == null) {
                        return l30.j0.f45804a;
                    }
                    sVarA = l30.z.a("Category page - " + title2, d90.a.CATEGORY_PLP);
                    break;
                case 3:
                    String title3 = this.f37818b.getTitle();
                    if (title3 == null) {
                        return l30.j0.f45804a;
                    }
                    sVarA = l30.z.a("Promo lister page - " + title3, d90.a.PROMO_PLP);
                    break;
                case 4:
                    sVarA = l30.z.a("Search results page", d90.a.SEARCH);
                    break;
                case 5:
                    sVarA = l30.z.a("Previously Bought Products", d90.a.PURCHASED);
                    break;
                case 6:
                    sVarA = l30.z.a("Previously Bought Products", d90.a.PURCHASED);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            d80.a.f23479a.e(new b.ProductListPage((String) sVarA.a(), (d90.a) sVarA.b(), this.f37818b.getCurrentVisualization(), null, null, this.f37818b.getCategoryName(), this.f37818b.getCategoryId(), this.f37818b.getSearchedText(), 24, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductListScreen$6$6$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37821b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e4.ProductListHeaderUiState productListHeaderUiState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f37821b = productListHeaderUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f37821b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37820a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f37821b.getPlpType() == PLPType.SEARCH) {
                d80.a.f23479a.n(this.f37821b);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductsList$2$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f37823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Integer> f37824c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(z30.l<? super Boolean, l30.j0> lVar, InterfaceC3928t5<Integer> interfaceC3928t5, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f37823b = lVar;
            this.f37824c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f37823b, this.f37824c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37822a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f37823b.invoke(kotlin.coroutines.jvm.internal.b.a(q3.K1(this.f37824c) > 0));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f37825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37826b;

        /* JADX WARN: Multi-variable type inference failed */
        f(z30.l<? super String, l30.j0> lVar, String str) {
            this.f37825a = lVar;
            this.f37826b = str;
        }

        public final void a() {
            this.f37825a.invoke(this.f37826b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f37827a = new g();

        g() {
        }

        public final void a(u5.i0 semantics) {
            kotlin.jvm.internal.s.i(semantics, "$this$semantics");
            u5.g0.E0(semantics, true);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f37828a;

        h(int i11) {
            this.f37828a = i11;
        }

        public final void a(u5.i0 semantics) {
            kotlin.jvm.internal.s.i(semantics, "$this$semantics");
            u5.g0.F0(semantics, this.f37828a);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f37829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37830b;

        /* JADX WARN: Multi-variable type inference failed */
        i(z30.l<? super String, l30.j0> lVar, String str) {
            this.f37829a = lVar;
            this.f37830b = str;
        }

        public final void a() {
            this.f37829a.invoke(this.f37830b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$ProductsList$3$1$6$2$4$1$3$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ProductUiState f37833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f37834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37835e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(e4.ProductListHeaderUiState productListHeaderUiState, ProductUiState productUiState, Product product, int i11, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f37832b = productListHeaderUiState;
            this.f37833c = productUiState;
            this.f37834d = product;
            this.f37835e = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f37832b, this.f37833c, this.f37834d, this.f37835e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37831a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e90.a.f25306a.a(new v80.d(this.f37834d, kotlin.coroutines.jvm.internal.b.d(this.f37835e), d80.a.f23479a.g(this.f37832b.getPlpType()), kotlin.coroutines.jvm.internal.b.a(this.f37833c.getIsSponsored()), this.f37832b.getCurrentVisualization()));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f37836a;

        k(int i11) {
            this.f37836a = i11;
        }

        public final void a(u5.i0 semantics) {
            kotlin.jvm.internal.s.i(semantics, "$this$semantics");
            u5.g0.F0(semantics, this.f37836a);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.l<Boolean, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f37837a;

        l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f37837a = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            q3.b2(this.f37837a, z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProductUiState f37838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f37839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Product f37842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.p<Product, Boolean, l30.j0> f37843f;

        /* JADX WARN: Multi-variable type inference failed */
        m(ProductUiState productUiState, z30.l<? super String, l30.j0> lVar, e4.ProductListHeaderUiState productListHeaderUiState, int i11, Product product, z30.p<? super Product, ? super Boolean, l30.j0> pVar) {
            this.f37838a = productUiState;
            this.f37839b = lVar;
            this.f37840c = productListHeaderUiState;
            this.f37841d = i11;
            this.f37842e = product;
            this.f37843f = pVar;
        }

        public final void a() {
            if (this.f37838a.getIsSponsored()) {
                z30.l<String, l30.j0> lVar = this.f37839b;
                CriteoBeacon criteoBeacon = this.f37838a.getCriteoBeacon();
                lVar.invoke(criteoBeacon != null ? criteoBeacon.getOnClickBeacon() : null);
            }
            if (this.f37840c.getPlpType() == PLPType.SEARCH) {
                e90.a.f25306a.a(new z80.c(this.f37840c.getSearchedText(), Integer.valueOf(this.f37840c.getProductsCount()), "result_page", Integer.valueOf(this.f37841d + 1)));
            }
            d80.a aVar = d80.a.f23479a;
            aVar.d(new v80.c(this.f37842e, Integer.valueOf(this.f37841d), aVar.g(this.f37840c.getPlpType()), this.f37840c.getSearchedText(), this.f37840c.getCurrentVisualization(), Boolean.valueOf(this.f37838a.getIsSponsored())));
            this.f37843f.invoke(this.f37842e, Boolean.FALSE);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements z30.l<QuantityUpdate, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProductUiState f37844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f37845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<CartUpdate, l30.j0> f37846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f37847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37849f;

        /* JADX WARN: Multi-variable type inference failed */
        n(ProductUiState productUiState, z30.l<? super String, l30.j0> lVar, z30.l<? super CartUpdate, l30.j0> lVar2, Product product, int i11, e4.ProductListHeaderUiState productListHeaderUiState) {
            this.f37844a = productUiState;
            this.f37845b = lVar;
            this.f37846c = lVar2;
            this.f37847d = product;
            this.f37848e = i11;
            this.f37849f = productListHeaderUiState;
        }

        public final void a(QuantityUpdate it) {
            kotlin.jvm.internal.s.i(it, "it");
            if (this.f37844a.getIsSponsored()) {
                z30.l<String, l30.j0> lVar = this.f37845b;
                CriteoBeacon criteoBeacon = this.f37844a.getCriteoBeacon();
                lVar.invoke(criteoBeacon != null ? criteoBeacon.getOnBasketChangeBeacon() : null);
            }
            this.f37846c.invoke(new CartUpdate(this.f37847d, Integer.valueOf(this.f37848e), d80.a.f23479a.g(this.f37849f.getPlpType()), it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(QuantityUpdate quantityUpdate) {
            a(quantityUpdate);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class o implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProductUiState f37850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f37851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.s<Product, Integer, g80.c, Boolean, jd0.g, l30.j0> f37852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f37853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37854e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37855f;

        /* JADX WARN: Multi-variable type inference failed */
        o(ProductUiState productUiState, z30.l<? super String, l30.j0> lVar, z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, l30.j0> sVar, Product product, int i11, e4.ProductListHeaderUiState productListHeaderUiState) {
            this.f37850a = productUiState;
            this.f37851b = lVar;
            this.f37852c = sVar;
            this.f37853d = product;
            this.f37854e = i11;
            this.f37855f = productListHeaderUiState;
        }

        public final void a() {
            if (!this.f37850a.getInWishlist() && this.f37850a.getIsSponsored()) {
                z30.l<String, l30.j0> lVar = this.f37851b;
                CriteoBeacon criteoBeacon = this.f37850a.getCriteoBeacon();
                lVar.invoke(criteoBeacon != null ? criteoBeacon.getOnWishlistBeacon() : null);
            }
            this.f37852c.y(this.f37853d, Integer.valueOf(this.f37854e), d80.a.f23479a.g(this.f37855f.getPlpType()), Boolean.valueOf(this.f37850a.getIsSponsored()), this.f37855f.getCurrentVisualization());
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class p implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Product, l30.j0> f37856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f37857b;

        /* JADX WARN: Multi-variable type inference failed */
        p(z30.l<? super Product, l30.j0> lVar, Product product) {
            this.f37856a = lVar;
            this.f37857b = product;
        }

        public final void a() {
            this.f37856a.invoke(this.f37857b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"id0/q3$q", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f37858a;

        public q(List list) {
            this.f37858a = list;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f37858a.clear();
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f37859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f37860b;

        public r(z30.p pVar, List list) {
            this.f37859a = pVar;
            this.f37860b = list;
        }

        public final Object a(int i11) {
            return this.f37859a.invoke(Integer.valueOf(i11), this.f37860b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class s implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f37861a;

        public s(List list) {
            this.f37861a = list;
        }

        public final Object a(int i11) {
            this.f37861a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class t implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f37862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m9.a f37863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l f37864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f37865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p f37866e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e4.ProductListHeaderUiState f37867f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e4.ProductListUiState f37868g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ v2.z0 f37869h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.p f37870i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.l f37871j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.l f37872k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.s f37873l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.a f37874m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.l f37875n;

        public t(List list, m9.a aVar, z30.l lVar, z30.l lVar2, z30.p pVar, e4.ProductListHeaderUiState productListHeaderUiState, e4.ProductListUiState productListUiState, v2.z0 z0Var, z30.p pVar2, z30.l lVar3, z30.l lVar4, z30.s sVar, z30.a aVar2, z30.l lVar5) {
            this.f37862a = list;
            this.f37863b = aVar;
            this.f37864c = lVar;
            this.f37865d = lVar2;
            this.f37866e = pVar;
            this.f37867f = productListHeaderUiState;
            this.f37868g = productListUiState;
            this.f37869h = z0Var;
            this.f37870i = pVar2;
            this.f37871j = lVar3;
            this.f37872k = lVar4;
            this.f37873l = sVar;
            this.f37874m = aVar2;
            this.f37875n = lVar5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:185:0x05d7 A[LOOP:2: B:184:0x05d5->B:185:0x05d7, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x015a A[PHI: r6
          0x015a: PHI (r6v13 java.lang.String) = (r6v8 java.lang.String), (r6v14 java.lang.String) binds: [B:70:0x0169, B:62:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01e1  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01f8  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0240  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0291  */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, z3.f5] */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r14v21 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v30 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(v2.f r36, int r37, kotlin.InterfaceC3901q r38, int r39) {
            /*
                Method dump skipped, instruction units count: 1542
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: id0.q3.t.a(v2.f, int, z3.q, int):void");
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListScreenKt$SearchScreen$1$1", f = "ProductListScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class u extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37876a;

        u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new u(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((u) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37876a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.SearchPage("Search page", null, null, null, 14, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f37878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f37879c;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f37877a = iArr;
            int[] iArr2 = new int[jd0.g.values().length];
            try {
                iArr2[jd0.g.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[jd0.g.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f37878b = iArr2;
            int[] iArr3 = new int[id0.q.values().length];
            try {
                iArr3[id0.q.PRODUCT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[id0.q.TOP_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[id0.q.MID_BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f37879c = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A0(z30.a aVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-561237753, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListEmptyScreen.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:1506)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = t2.x3.h(companion, 0.0f, 1, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            C3047i2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_empty_purchased_products_action, interfaceC3901q, 6), t2.y.f70889a.j(companion, companion2.e()), null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901q, 0, 0, 1020);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean A1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A2(z30.a aVar, z30.a aVar2, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2041942881, i11, -1, "nl.kruidvat.customer.app.ui.plp.SearchScreen.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:1417)");
            }
            qc.f(null, aVar, aVar2, interfaceC3901q, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(z30.l lVar, String str, z30.a aVar) {
        lVar.invoke(str);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    private static final void B1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B2(o4.m mVar, boolean z11, Set set, e4.SearchOfflineNoteState searchOfflineNoteState, z30.a aVar, z30.l lVar, boolean z12, z30.a aVar2, z30.a aVar3, z30.l lVar2, z30.a aVar4, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        o2(mVar, z11, set, searchOfflineNoteState, aVar, lVar, z12, aVar2, aVar3, lVar2, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C0(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    private static final void C1(o4.m mVar, final m9.a<ProductUiState> aVar, final e4.ProductListActionsUiState productListActionsUiState, final ProductFiltersUiState productFiltersUiState, final e4.ProductListHeaderUiState productListHeaderUiState, final List<ProductUiState> list, final z30.a<l30.j0> aVar2, final z30.l<? super Boolean, l30.j0> lVar, final z30.p<? super Boolean, ? super List<Value>, l30.j0> pVar, final e4.ProductListUiState productListUiState, final e4.SearchOfflineNoteState searchOfflineNoteState, final z30.p<? super Product, ? super Boolean, l30.j0> pVar2, final z30.l<? super CartUpdate, l30.j0> lVar2, final z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, l30.j0> sVar, final z30.l<? super OrderWarning, l30.j0> lVar3, z30.l<? super SortType, l30.j0> lVar4, final z30.a<l30.j0> aVar3, final z30.l<? super Boolean, l30.j0> lVar5, final z30.l<? super String, l30.j0> lVar6, final z30.a<l30.j0> aVar4, final z30.l<? super Facet, l30.j0> lVar7, final z30.p<? super Value, ? super Facet, l30.j0> pVar3, final z30.a<l30.j0> aVar5, final z30.l<? super Facet, l30.j0> lVar8, final z30.a<l30.j0> aVar6, final z30.a<l30.j0> aVar7, final z30.l<? super Product, l30.j0> lVar9, final z30.l<? super String, l30.j0> lVar10, final z30.l<? super String, l30.j0> lVar11, final z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar4, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13, final int i14) {
        o4.m mVar2;
        int i15;
        z30.a<l30.j0> aVar8;
        int i16;
        int i17;
        final e4.ProductListHeaderUiState productListHeaderUiState2;
        final z30.p<? super Product, ? super Boolean, l30.j0> pVar5;
        InterfaceC3901q interfaceC3901q2;
        final z30.l<? super CartUpdate, l30.j0> lVar12;
        z30.l<? super SortType, l30.j0> lVar13;
        final o4.m mVar3;
        int i18;
        InterfaceC3848i2 interfaceC3848i2;
        int i19;
        Object obj;
        int i21;
        int i22;
        int i23;
        InterfaceC3848i2 interfaceC3848i22;
        boolean z11;
        int i24;
        int i25;
        ProductFiltersUiState productFiltersUiState2;
        final InterfaceC3848i2 interfaceC3848i23;
        final InterfaceC3848i2 interfaceC3848i24;
        v2.z0 z0Var;
        final InterfaceC3848i2 interfaceC3848i25;
        final InterfaceC3848i2 interfaceC3848i26;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1208345378);
        int i26 = i14 & 1;
        if (i26 != 0) {
            i15 = i11 | 6;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i11 & 6) == 0) {
                i15 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
            } else {
                i15 = i11;
            }
        }
        if ((i11 & 48) == 0) {
            i15 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(aVar) : interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i15 |= interfaceC3901qJ.G(productListActionsUiState) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i15 |= interfaceC3901qJ.G(productFiltersUiState) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i15 |= interfaceC3901qJ.X(productListHeaderUiState) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i15 |= interfaceC3901qJ.G(list) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            aVar8 = aVar2;
            i15 |= interfaceC3901qJ.G(aVar8) ? 1048576 : 524288;
        } else {
            aVar8 = aVar2;
        }
        if ((i11 & 12582912) == 0) {
            i15 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i15 |= interfaceC3901qJ.G(pVar) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= interfaceC3901qJ.X(productListUiState) ? 536870912 : 268435456;
        }
        int i27 = i15;
        if ((i12 & 6) == 0) {
            i16 = i12 | (interfaceC3901qJ.X(searchOfflineNoteState) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i16 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i16 |= interfaceC3901qJ.G(lVar2) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i16 |= interfaceC3901qJ.G(sVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i16 |= interfaceC3901qJ.G(lVar3) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i16 |= interfaceC3901qJ.G(lVar4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i12 & 1572864) == 0) {
            i16 |= interfaceC3901qJ.G(aVar3) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i16 |= interfaceC3901qJ.G(lVar5) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i16 |= interfaceC3901qJ.G(lVar6) ? 67108864 : 33554432;
        }
        if ((i12 & 805306368) == 0) {
            i16 |= interfaceC3901qJ.G(aVar4) ? 536870912 : 268435456;
        }
        int i28 = i16;
        if ((i13 & 6) == 0) {
            i17 = i13 | (interfaceC3901qJ.G(lVar7) ? 4 : 2);
        } else {
            i17 = i13;
        }
        if ((i13 & 48) == 0) {
            i17 |= interfaceC3901qJ.G(pVar3) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i17 |= interfaceC3901qJ.G(aVar5) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i17 |= interfaceC3901qJ.G(lVar8) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i13 & 24576) == 0) {
            i17 |= interfaceC3901qJ.G(aVar6) ? 16384 : 8192;
        }
        if ((i13 & 196608) == 0) {
            i17 |= interfaceC3901qJ.G(aVar7) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i13 & 1572864) == 0) {
            i17 |= interfaceC3901qJ.G(lVar9) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i17 |= interfaceC3901qJ.G(lVar10) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i17 |= interfaceC3901qJ.G(lVar11) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i17 |= interfaceC3901qJ.G(pVar4) ? 536870912 : 268435456;
        }
        int i29 = i17;
        if (interfaceC3901qJ.q(((i27 & 306783379) == 306783378 && (306783379 & i28) == 306783378 && (i29 & 306783379) == 306783378) ? false : true, i27 & 1)) {
            o4.m mVar4 = i26 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1208345378, i27, i28, "nl.kruidvat.customer.app.ui.plp.ProductsList (ProductListScreen.kt:722)");
            }
            final v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901qJ, 0, 3);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                InterfaceC3848i2 interfaceC3848i2E = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(interfaceC3848i2E);
                objE = interfaceC3848i2E;
            }
            final InterfaceC3848i2 interfaceC3848i27 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                i18 = i27;
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            } else {
                i18 = i27;
            }
            InterfaceC3848i2 interfaceC3848i28 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i28;
                i19 = 2;
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            } else {
                interfaceC3848i2 = interfaceC3848i28;
                i19 = 2;
            }
            InterfaceC3848i2 interfaceC3848i29 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = C3886n5.e(null, null, i19, null);
                interfaceC3901qJ.w(objE4);
            }
            InterfaceC3848i2 interfaceC3848i210 = (InterfaceC3848i2) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3886n5.e(null, null, i19, null);
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i211 = (InterfaceC3848i2) objE5;
            final List<List<ProductUiState>> listA = nd0.l.a(kotlin.collections.u.p0(kotlin.collections.u.k1(aVar.h())), productListHeaderUiState.getCurrentVisualization().getItemRowCount());
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new ArrayList();
                interfaceC3901qJ.w(objE6);
            }
            final List list2 = (List) objE6;
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(list2);
            Object objE7 = interfaceC3901qJ.E();
            if (zG || objE7 == companion.a()) {
                objE7 = new z30.l() { // from class: id0.s1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return q3.I1(list2, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE7);
            }
            C3833g1.c(j0Var, (z30.l) objE7, interfaceC3901qJ, 6);
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion.a()) {
                objE8 = C3837g5.e(new z30.a() { // from class: id0.t1
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(q3.J1(z0VarC));
                    }
                });
                interfaceC3901qJ.w(objE8);
            }
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE8;
            Integer numValueOf = Integer.valueOf(K1(interfaceC3928t5));
            boolean z12 = (29360128 & i28) == 8388608;
            Object objE9 = interfaceC3901qJ.E();
            if (z12 || objE9 == companion.a()) {
                objE9 = new e(lVar5, interfaceC3928t5, null);
                interfaceC3901qJ.w(objE9);
            }
            C3833g1.f(numValueOf, (z30.p) objE9, interfaceC3901qJ, 0);
            int i31 = i18 & 57344;
            int i32 = i28 & 896;
            boolean zG2 = ((i28 & 7168) == 2048) | (i31 == 16384) | interfaceC3901qJ.G(list) | (i32 == 256);
            int i33 = i28 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean zG3 = ((i29 & 3670016) == 1048576) | ((i29 & 57344) == 16384) | zG2 | (i33 == 32) | ((i28 & 57344) == 16384) | interfaceC3901qJ.G(productListActionsUiState) | interfaceC3901qJ.G(productFiltersUiState) | ((i18 & 29360128) == 8388608) | ((i18 & 234881024) == 67108864) | ((i18 & 3670016) == 1048576) | ((i28 & 14) == 4) | ((i28 & 234881024) == 67108864) | ((i28 & 1879048192) == 536870912) | ((i29 & 458752) == 131072) | ((i18 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 || ((i18 & 64) != 0 && interfaceC3901qJ.G(aVar))) | interfaceC3901qJ.G(listA) | ((i29 & 29360128) == 8388608) | ((i29 & 234881024) == 67108864) | ((i29 & 1879048192) == 536870912) | ((i18 & 1879048192) == 536870912) | interfaceC3901qJ.X(z0VarC);
            Object objE10 = interfaceC3901qJ.E();
            if (zG3 || objE10 == companion.a()) {
                i21 = i31;
                i22 = i32;
                final z30.a<l30.j0> aVar9 = aVar8;
                i23 = i33;
                final InterfaceC3848i2 interfaceC3848i212 = interfaceC3848i2;
                interfaceC3848i22 = interfaceC3848i29;
                z11 = false;
                i24 = i18;
                i25 = i28;
                obj = new z30.l() { // from class: id0.u1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return q3.M1(productListHeaderUiState, list, aVar, listA, lVar2, sVar, pVar2, lVar3, aVar6, lVar9, productListActionsUiState, productFiltersUiState, lVar, pVar, interfaceC3848i27, interfaceC3848i212, aVar9, searchOfflineNoteState, lVar6, aVar4, aVar7, lVar10, lVar11, pVar4, productListUiState, z0VarC, (v2.r0) obj2);
                    }
                };
                productListHeaderUiState2 = productListHeaderUiState;
                lVar12 = lVar2;
                pVar5 = pVar2;
                productFiltersUiState2 = productFiltersUiState;
                interfaceC3848i23 = interfaceC3848i27;
                interfaceC3848i24 = interfaceC3848i212;
                z0Var = z0VarC;
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.w(obj);
            } else {
                productFiltersUiState2 = productFiltersUiState;
                obj = objE10;
                pVar5 = pVar2;
                i21 = i31;
                interfaceC3901q2 = interfaceC3901qJ;
                i22 = i32;
                lVar12 = lVar2;
                interfaceC3848i23 = interfaceC3848i27;
                i23 = i33;
                interfaceC3848i24 = interfaceC3848i2;
                interfaceC3848i22 = interfaceC3848i29;
                z11 = false;
                productListHeaderUiState2 = productListHeaderUiState;
                z0Var = z0VarC;
                i24 = i18;
                i25 = i28;
            }
            o4.m mVar5 = mVar4;
            v2.e.d(mVar5, z0Var, null, false, null, null, null, false, null, (z30.l) obj, interfaceC3901q2, i24 & 14, 508);
            if (D1(interfaceC3848i23)) {
                interfaceC3901q2.Y(-1673432065);
                Object objE11 = interfaceC3901q2.E();
                if (objE11 == companion.a()) {
                    objE11 = new z30.a() { // from class: id0.v1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.c2(interfaceC3848i23);
                        }
                    };
                    interfaceC3901q2.w(objE11);
                }
                lVar13 = lVar4;
                md0.e.e(productFiltersUiState2, lVar13, (z30.a) objE11, interfaceC3901q2, ((i24 >> 9) & 14) | 384 | ((i25 >> 12) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            } else {
                lVar13 = lVar4;
                interfaceC3901q2.Y(-1728009084);
            }
            interfaceC3901q2.R();
            if (i2(interfaceC3848i24)) {
                interfaceC3901q2.Y(-1673204122);
                Object objE12 = interfaceC3901q2.E();
                if (objE12 == companion.a()) {
                    objE12 = new z30.a() { // from class: id0.w1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.d2(interfaceC3848i24);
                        }
                    };
                    interfaceC3901q2.w(objE12);
                }
                int i34 = i29 << 3;
                se0.i0.a0(productFiltersUiState2, lVar7, lVar8, aVar5, pVar3, aVar3, (z30.a) objE12, interfaceC3901q2, ((i24 >> 9) & 14) | 1572864 | (i34 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i29 >> 3) & 896) | (i34 & 7168) | ((i29 << 9) & 57344) | (458752 & (i25 >> 3)));
            } else {
                interfaceC3901q2.Y(-1728009084);
            }
            interfaceC3901q2.R();
            if (!k2(interfaceC3848i22) || E1(interfaceC3848i210) == null || G1(interfaceC3848i211) == null) {
                interfaceC3901q2.Y(-1728009084);
            } else {
                interfaceC3901q2.Y(-1672709052);
                Product productE1 = E1(interfaceC3848i210);
                kotlin.jvm.internal.s.f(productE1);
                boolean z13 = i23 == 32 ? true : z11;
                Object objE13 = interfaceC3901q2.E();
                if (z13 || objE13 == companion.a()) {
                    interfaceC3848i25 = interfaceC3848i210;
                    interfaceC3848i26 = interfaceC3848i211;
                    objE13 = new z30.a() { // from class: id0.x1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.e2(pVar5, interfaceC3848i25, interfaceC3848i26);
                        }
                    };
                    interfaceC3901q2.w(objE13);
                } else {
                    interfaceC3848i25 = interfaceC3848i210;
                    interfaceC3848i26 = interfaceC3848i211;
                }
                z30.a aVar10 = (z30.a) objE13;
                boolean z14 = (i22 == 256 ? true : z11) | (i21 != 16384 ? z11 : true);
                Object objE14 = interfaceC3901q2.E();
                if (z14 || objE14 == companion.a()) {
                    objE14 = new z30.a() { // from class: id0.y1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.f2(lVar12, productListHeaderUiState2, interfaceC3848i25, interfaceC3848i26);
                        }
                    };
                    interfaceC3901q2.w(objE14);
                }
                z30.a aVar11 = (z30.a) objE14;
                Object objE15 = interfaceC3901q2.E();
                if (objE15 == companion.a()) {
                    final InterfaceC3848i2 interfaceC3848i213 = interfaceC3848i22;
                    objE15 = new z30.a() { // from class: id0.a2
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.g2(interfaceC3848i213, interfaceC3848i25, interfaceC3848i26);
                        }
                    };
                    interfaceC3901q2.w(objE15);
                }
                nd0.k.h(productE1, aVar10, aVar11, (z30.a) objE15, interfaceC3901q2, 3072);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            productListHeaderUiState2 = productListHeaderUiState;
            pVar5 = pVar2;
            interfaceC3901q2 = interfaceC3901qJ;
            lVar12 = lVar2;
            lVar13 = lVar4;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final e4.ProductListHeaderUiState productListHeaderUiState3 = productListHeaderUiState2;
            final z30.p<? super Product, ? super Boolean, l30.j0> pVar6 = pVar5;
            final z30.l<? super SortType, l30.j0> lVar14 = lVar13;
            final z30.l<? super CartUpdate, l30.j0> lVar15 = lVar12;
            interfaceC3878m4M.a(new z30.p() { // from class: id0.b2
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q3.h2(mVar3, aVar, productListActionsUiState, productFiltersUiState, productListHeaderUiState3, list, aVar2, lVar, pVar, productListUiState, searchOfflineNoteState, pVar6, lVar15, sVar, lVar3, lVar14, aVar3, lVar5, lVar6, aVar4, lVar7, pVar3, aVar5, lVar8, aVar6, aVar7, lVar9, lVar10, lVar11, pVar4, i11, i12, i13, i14, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D0(o4.m mVar, e4.ProductListHeaderUiState productListHeaderUiState, boolean z11, e4.SearchOfflineNoteState searchOfflineNoteState, z30.a aVar, z30.a aVar2, z30.l lVar, z30.a aVar3, z30.a aVar4, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        y0(mVar, productListHeaderUiState, z11, searchOfflineNoteState, aVar, aVar2, lVar, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final boolean D1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(o4.m mVar, final ProductUiState productUiState, final boolean z11, final boolean z12, final jd0.g gVar, CriteoBeacon criteoBeacon, final z30.a<l30.j0> aVar, final z30.l<? super QuantityUpdate, l30.j0> lVar, final z30.l<? super OrderWarning, l30.j0> lVar2, final z30.a<l30.j0> aVar2, final z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> pVar, final z30.a<l30.j0> aVar3, final z30.a<l30.j0> aVar4, final z30.l<? super String, l30.j0> lVar3, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        CriteoBeacon criteoBeacon2;
        int i15;
        final o4.m mVar3;
        final CriteoBeacon criteoBeacon3;
        int i16;
        Boolean bool;
        int i17;
        int i18;
        final InterfaceC3848i2 interfaceC3848i2;
        o4.m mVar4;
        CriteoBeacon criteoBeacon4;
        o4.m mVar5;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(30120506);
        int i19 = i13 & 1;
        if (i19 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(productUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        int i21 = i11 & 3072;
        int i22 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i21 == 0) {
            i14 |= interfaceC3901qJ.b(z12) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.d(gVar.ordinal()) ? 16384 : 8192;
        }
        int i23 = i13 & 32;
        if (i23 != 0) {
            i14 |= 196608;
            criteoBeacon2 = criteoBeacon;
        } else {
            criteoBeacon2 = criteoBeacon;
            if ((i11 & 196608) == 0) {
                i14 |= interfaceC3901qJ.G(criteoBeacon2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
            }
        }
        if ((i11 & 1572864) == 0) {
            i14 |= interfaceC3901qJ.G(aVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= interfaceC3901qJ.G(lVar2) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= interfaceC3901qJ.G(aVar2) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (interfaceC3901qJ.G(pVar) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= interfaceC3901qJ.G(aVar3) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i15 |= interfaceC3901qJ.G(aVar4) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (interfaceC3901qJ.G(lVar3)) {
                i22 = 2048;
            }
            i15 |= i22;
        }
        int i24 = i15;
        if (interfaceC3901qJ.q(((i14 & 306783379) == 306783378 && (i24 & 1171) == 1170) ? false : true, i14 & 1)) {
            o4.m mVar6 = i19 != 0 ? o4.m.INSTANCE : mVar2;
            CriteoBeacon criteoBeacon5 = i23 != 0 ? null : criteoBeacon2;
            if (C3804c0.m()) {
                C3804c0.q(30120506, i14, i24, "nl.kruidvat.customer.app.ui.plp.ProductListEntry (ProductListScreen.kt:1198)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                InterfaceC3848i2 interfaceC3848i2E = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(interfaceC3848i2E);
                objE = interfaceC3848i2E;
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            o4.m mVar7 = mVar6;
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(f70.w2.b(null, 1, null), null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE3);
            }
            f70.o0 o0Var = (f70.o0) objE3;
            Boolean boolValueOf = Boolean.valueOf(F0(interfaceC3848i22));
            boolean zG = interfaceC3901qJ.G(productUiState) | interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.G(criteoBeacon5) | ((i24 & 14) == 4);
            Object objE4 = interfaceC3901qJ.E();
            if (zG || objE4 == companion.a()) {
                i16 = i24;
                bool = boolValueOf;
                i17 = 8388608;
                i18 = i14;
                interfaceC3848i2 = interfaceC3848i22;
                mVar4 = mVar7;
                a aVar5 = new a(productUiState, o0Var, interfaceC3848i2, interfaceC3848i23, criteoBeacon5, pVar, null);
                criteoBeacon4 = criteoBeacon5;
                interfaceC3901qJ.w(aVar5);
                objE4 = aVar5;
            } else {
                bool = boolValueOf;
                criteoBeacon4 = criteoBeacon5;
                i18 = i14;
                i16 = i24;
                interfaceC3848i2 = interfaceC3848i22;
                i17 = 8388608;
                mVar4 = mVar7;
            }
            C3833g1.f(bool, (z30.p) objE4, interfaceC3901qJ, 0);
            if (gVar.getItemRowCount() == 1) {
                interfaceC3901qJ.Y(-326763557);
                float f11 = 1;
                o4.m mVarG = C3158t6.G(C3158t6.J(mVar4, l6.i.j(f11), v4.t1.d(4292598747L)), l6.i.j(f11), v4.t1.d(4292598747L), 0.0f, 4, null);
                Object objE5 = interfaceC3901qJ.E();
                if (objE5 == companion.a()) {
                    objE5 = new z30.l() { // from class: id0.f3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.K0(interfaceC3848i2, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3901qJ.w(objE5);
                }
                o4.m mVarV = ee0.l0.v(mVarG, 50, null, (z30.l) objE5, 2, null);
                boolean z13 = (i18 & 29360128) == i17;
                Object objE6 = interfaceC3901qJ.E();
                if (z13 || objE6 == companion.a()) {
                    objE6 = new z30.l() { // from class: id0.h3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.L0(lVar, (QuantityUpdate) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE6);
                }
                int i25 = i16 << 21;
                yb.E(mVarV, productUiState, false, z12, aVar, (z30.l) objE6, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901qJ, (i18 & 7280) | ((i18 >> 6) & 57344) | ((i18 >> 9) & 3670016) | (29360128 & (i18 >> 3)) | (234881024 & i25) | (i25 & 1879048192), (i16 >> 9) & 14, 4);
                interfaceC3901qJ.R();
                mVar5 = mVar4;
            } else {
                o4.m mVar8 = mVar4;
                interfaceC3901qJ.Y(-325899835);
                float f12 = 1;
                o4.m mVarR = t2.e3.r(C3158t6.G(C3158t6.J(mVar8, l6.i.j(f12), v4.t1.d(4292598747L)), l6.i.j(f12), v4.t1.d(4292598747L), 0.0f, 4, null), 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null);
                Object objE7 = interfaceC3901qJ.E();
                if (objE7 == companion.a()) {
                    objE7 = new z30.l() { // from class: id0.i3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.M0(interfaceC3848i2, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3901qJ.w(objE7);
                }
                int i26 = i18 >> 3;
                mVar5 = mVar8;
                cb.k(ee0.l0.v(mVarR, 50, null, (z30.l) objE7, 2, null), productUiState, z11, z12, true, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901qJ, (i18 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 24576 | (i18 & 896) | (i18 & 7168) | (458752 & i26) | (i26 & 3670016) | (29360128 & (i18 >> 6)) | (234881024 & i18) | ((i16 << 24) & 1879048192), (i16 >> 6) & R.styleable.AppCompatTheme_windowNoTitle, 0);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
            criteoBeacon3 = criteoBeacon4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
            criteoBeacon3 = criteoBeacon2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: id0.j3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.G0(mVar3, productUiState, z11, z12, gVar, criteoBeacon3, aVar, lVar, lVar2, aVar2, pVar, aVar3, aVar4, lVar3, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Product E1(InterfaceC3848i2<Product> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void F1(InterfaceC3848i2<Product> interfaceC3848i2, Product product) {
        interfaceC3848i2.setValue(product);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(o4.m mVar, ProductUiState productUiState, boolean z11, boolean z12, jd0.g gVar, CriteoBeacon criteoBeacon, z30.a aVar, z30.l lVar, z30.l lVar2, z30.a aVar2, z30.p pVar, z30.a aVar3, z30.a aVar4, z30.l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        E0(mVar, productUiState, z11, z12, gVar, criteoBeacon, aVar, lVar, lVar2, aVar2, pVar, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    private static final Integer G1(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void H0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final void H1(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f70.a0 I0(InterfaceC3848i2<f70.a0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 I1(List list, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new q(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(InterfaceC3848i2<f70.a0> interfaceC3848i2, f70.a0 a0Var) {
        interfaceC3848i2.setValue(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J1(v2.z0 z0Var) {
        return z0Var.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K0(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        H0(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int K1(InterfaceC3928t5<Integer> interfaceC3928t5) {
        return interfaceC3928t5.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(z30.l lVar, QuantityUpdate it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final void L1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M0(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        H0(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M1(final e4.ProductListHeaderUiState productListHeaderUiState, final List list, m9.a aVar, List list2, final z30.l lVar, final z30.s sVar, final z30.p pVar, final z30.l lVar2, final z30.a aVar2, final z30.l lVar3, final e4.ProductListActionsUiState productListActionsUiState, final ProductFiltersUiState productFiltersUiState, final z30.l lVar4, final z30.p pVar2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final z30.a aVar3, final e4.SearchOfflineNoteState searchOfflineNoteState, final z30.l lVar5, final z30.a aVar4, final z30.a aVar5, z30.l lVar6, z30.l lVar7, z30.p pVar3, e4.ProductListUiState productListUiState, v2.z0 z0Var, v2.r0 LazyColumn) {
        final v2.r0 r0Var;
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        N0(LazyColumn, productListHeaderUiState);
        if (!list.isEmpty()) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(-1499046482, true, new z30.q() { // from class: id0.c2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.N1(productListHeaderUiState, list, lVar, sVar, pVar, lVar2, aVar2, lVar3, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        v2.r0.e(LazyColumn, "ActionsItemKey", null, h4.m.c(843971677, true, new z30.r() { // from class: id0.d2
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return q3.R1(productListActionsUiState, productFiltersUiState, lVar4, pVar2, interfaceC3848i2, interfaceC3848i22, productListHeaderUiState, aVar3, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 2, null);
        v2.r0.g(LazyColumn, null, null, h4.m.c(-969240599, true, new z30.q() { // from class: id0.e2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q3.V1(searchOfflineNoteState, lVar5, aVar4, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        if (productListHeaderUiState.getShowMedGuide()) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(1214693079, true, new z30.q() { // from class: id0.f2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.Y1(aVar5, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            r0Var = LazyColumn;
        } else {
            r0Var = LazyColumn;
        }
        l9.w refresh = aVar.i().getRefresh();
        if (!(refresh instanceof w.Error) && !(refresh instanceof w.Loading)) {
            LazyColumn.c(list2.size(), new r(new z30.p() { // from class: id0.g2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.Z1(r0Var, ((Integer) obj).intValue(), (List) obj2);
                }
            }, list2), new s(list2), h4.m.c(2039820996, true, new t(list2, aVar, lVar6, lVar7, pVar3, productListHeaderUiState, productListUiState, z0Var, pVar, lVar, lVar2, sVar, aVar2, lVar3)));
        }
        return l30.j0.f45804a;
    }

    private static final void N0(v2.r0 r0Var, e4.ProductListHeaderUiState productListHeaderUiState) {
        final String description;
        final String dueDate;
        final String subtitle = productListHeaderUiState.getSubtitle();
        if (subtitle != null) {
            v2.r0.g(r0Var, null, null, h4.m.c(-595573652, true, new z30.q() { // from class: id0.c3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.O0(subtitle, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        e4.PromoDetails promoDetails = productListHeaderUiState.getPromoDetails();
        if (promoDetails != null && (dueDate = promoDetails.getDueDate()) != null) {
            v2.r0.g(r0Var, null, null, h4.m.c(-449759325, true, new z30.q() { // from class: id0.d3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.P0(dueDate, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        e4.PromoDetails promoDetails2 = productListHeaderUiState.getPromoDetails();
        if (promoDetails2 != null && (description = promoDetails2.getDescription()) != null) {
            v2.r0.g(r0Var, null, null, h4.m.c(-923785308, true, new z30.q() { // from class: id0.e3
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.Q0(description, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        v2.r0.g(r0Var, null, null, id0.l.f37683a.n(), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N1(e4.ProductListHeaderUiState productListHeaderUiState, List list, z30.l lVar, final z30.s sVar, final z30.p pVar, z30.l lVar2, z30.a aVar, z30.l lVar3, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1499046482, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductsList.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:775)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_promo_highlighted_products, interfaceC3901q, 6);
            g80.c cVarG = d80.a.f23479a.g(productListHeaderUiState.getPlpType());
            boolean zX = interfaceC3901q.X(sVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.q() { // from class: id0.k3
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q3.O1(sVar, (Product) obj, ((Integer) obj2).intValue(), (g80.c) obj3);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.q qVar = (z30.q) objE;
            boolean zX2 = interfaceC3901q.X(pVar);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: id0.l3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.P1(pVar, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.l lVar4 = (z30.l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: id0.m3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.Q1((String) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            g5.n(null, list, strB, null, false, false, 0.0f, cVarG, lVar, qVar, lVar4, lVar2, aVar, lVar3, (z30.l) objE3, null, null, interfaceC3901q, 24576, 24576, 98409);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O0(String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-595573652, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListHeader.<anonymous>.<anonymous> (ProductListScreen.kt:600)");
            }
            float f11 = 16;
            C3423nc.o(str, t2.e3.r(t2.e3.p(o4.m.INSTANCE, l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O1(z30.s sVar, Product product, int i11, g80.c listId) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(listId, "listId");
        sVar.y(product, Integer.valueOf(i11), listId, Boolean.FALSE, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P0(String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-449759325, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListHeader.<anonymous>.<anonymous> (ProductListScreen.kt:618)");
            }
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.plp_promo_due_date, new Object[]{str}, interfaceC3901q, 6), t2.e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P1(z30.p pVar, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        pVar.invoke(product, Boolean.valueOf(kotlin.jvm.internal.s.e(product.getPharmacy(), Boolean.TRUE)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q0(final String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-923785308, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListHeader.<anonymous>.<anonymous> (ProductListScreen.kt:634)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            o4.m mVarP = t2.e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_promo_description_action, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null);
            long jI = ce0.a.i();
            long jY = ce0.a.Y();
            float fG = k00.a.g(28, interfaceC3901q, 6);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(R0(interfaceC3848i2) ? nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_up : nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_down, v4.r1.j(ce0.a.E()), null, Integer.valueOf(R0(interfaceC3848i2) ? nl.kruidvat.voordeelkaart.R.string.accessibility_icon_chevron_up : nl.kruidvat.voordeelkaart.R.string.accessibility_icon_chevron_down), 4, null);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: id0.s0
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.T0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3007e2.h(strB, textStyle, null, jY, 0L, jI, 0.0f, null, false, accessibleIconParams, null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 199680, 0, 3072, 8379860);
            C2220l.d(j0Var, R0(interfaceC3848i2), null, null, null, null, h4.m.e(-1313799402, true, new z30.q() { // from class: id0.d1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.U0(str, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572870, 30);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q1(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    private static final boolean R0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R1(e4.ProductListActionsUiState productListActionsUiState, ProductFiltersUiState productFiltersUiState, z30.l lVar, z30.p pVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final e4.ProductListHeaderUiState productListHeaderUiState, z30.a aVar, v2.f stickyHeader, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(843971677, i12, -1, "nl.kruidvat.customer.app.ui.plp.ProductsList.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:802)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = t2.e3.r(n2.j.d(companion, ce0.a.c(), null, 2, null), 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE == companion4.a()) {
                objE = new z30.a() { // from class: id0.u2
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.S1(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion4.a()) {
                objE2 = new z30.a() { // from class: id0.w2
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.T1(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            jd0.f.f(null, productListActionsUiState, productFiltersUiState, aVar2, (z30.a) objE2, lVar, pVar, interfaceC3901q, 27648, 1);
            e.c cVarI = companion2.i();
            j.f fVarH = jVar.h();
            o4.m mVarP = t2.e3.p(t2.x3.h(companion, 0.0f, 1, null), l6.i.j(16), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarH, cVarI, interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarP);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.u3 u3Var = t2.u3.f70811a;
            C3423nc.o(s5.f.a(nl.kruidvat.voordeelkaart.R.plurals.plp_products_counter_header, productListHeaderUiState.getProductsCount(), new Object[]{Integer.valueOf(productListHeaderUiState.getProductsCount())}, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            C3503t2.c(aVar, null, false, null, null, null, h4.m.e(-313000747, true, new z30.p() { // from class: id0.x2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.U1(productListHeaderUiState, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572864, 62);
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final void S0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S1(InterfaceC3848i2 interfaceC3848i2) {
        L1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T0(InterfaceC3848i2 interfaceC3848i2) {
        S0(interfaceC3848i2, !R0(interfaceC3848i2));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T1(InterfaceC3848i2 interfaceC3848i2) {
        j2(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U0(String str, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-1313799402, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:665)");
        }
        long jG = l6.x.g(13);
        long jG2 = l6.x.g(16);
        b6.m mVarB = ce0.c.b();
        lf.h(str, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q, 0, 10);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U1(e4.ProductListHeaderUiState productListHeaderUiState, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        int i13;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-313000747, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:843)");
            }
            jd0.g currentVisualization = productListHeaderUiState.getCurrentVisualization();
            int[] iArr = v.f37878b;
            int i14 = iArr[currentVisualization.ordinal()];
            if (i14 == 1) {
                i12 = nl.kruidvat.voordeelkaart.R.drawable.icon_grid;
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = nl.kruidvat.voordeelkaart.R.drawable.icon_list;
            }
            z4.c cVarC = s5.d.c(i12, interfaceC3901q, 0);
            int i15 = iArr[productListHeaderUiState.getCurrentVisualization().ordinal()];
            if (i15 == 1) {
                i13 = nl.kruidvat.voordeelkaart.R.string.accessibility_plp_list_visualization;
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i13 = nl.kruidvat.voordeelkaart.R.string.accessibility_plp_grid_visualization;
            }
            C3559x2.e(cVarC, s5.f.b(i13, interfaceC3901q, 0), t2.x3.r(o4.m.INSTANCE, k00.a.g(24, interfaceC3901q, 6)), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public static final void V0(o4.m mVar, final e4.ProductListUiState productListUiState, final e4.ProductListHeaderUiState headerUiState, final e4.ProductListActionsUiState actionsUiState, final c.EventUiState eventsUiState, final i70.g<l9.n0<ProductUiState>> pagingDataFlow, final Set<String> recentSearchTerms, final e4.SearchOfflineNoteState searchOfflineNoteState, final List<ProductUiState> highlightedProductsUiState, final boolean z11, final boolean z12, final z30.a<l30.j0> onBack, final z30.l<? super Boolean, l30.j0> onTogglePromoQuickFilter, final z30.p<? super Boolean, ? super List<Value>, l30.j0> onToggleKvBrandQuickFilter, final z30.a<l30.j0> onToggleVisualization, final z30.p<? super Product, ? super Boolean, l30.j0> onProductSelected, final z30.l<? super SortType, l30.j0> onSortingSelected, final z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, l30.j0> onToggleWishlist, final z30.l<? super CartUpdate, l30.j0> onProductQuantityUpdated, final ProductFiltersUiState filtersUiState, final z30.a<l30.j0> onSubmitFilters, final z30.l<? super c.a, l30.j0> onProcessedUiEvent, final z30.l<? super String, l30.j0> onSearchQuery, final z30.l<? super String, l30.j0> onSaveRecent, final z30.a<l30.j0> onDeleteRecentTerms, final z30.a<l30.j0> onSearchByScan, final z30.a<l30.j0> onOpenPurchasedProducts, final z30.a<l30.j0> onOpenWishlist, final z30.a<l30.j0> onOpenCatalog, final z30.l<? super String, l30.j0> onUpdateOfflineNoteText, final z30.l<? super String, l30.j0> onToggleOfflineNoteState, final z30.l<? super Facet, l30.j0> onSelectFilter, final z30.p<? super Value, ? super Facet, l30.j0> onToggleFilterValue, final z30.a<l30.j0> onResetFilters, final z30.l<? super Facet, l30.j0> onResetFilter, final z30.a<l30.j0> onMedGuideClick, final z30.l<? super Product, l30.j0> onAddNote, final z30.l<? super String, l30.j0> onManagerUrl, final z30.l<? super String, l30.j0> onTrackBeacon, final z30.p<? super CriteoPlacementDetail, ? super String, l30.j0> onViewBeacon, final a70.c<GandalfUICMessage> communicationMessages, final z30.l<? super String, l30.j0> onPromoBannerLinkClicked, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13, final int i14, final int i15, final int i16, final int i17) {
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar2;
        c.a next;
        c.a aVar;
        final z30.l<? super c.a, l30.j0> lVar;
        int i25;
        InterfaceC3830f5 interfaceC3830f5;
        kotlin.jvm.internal.s.i(productListUiState, "productListUiState");
        kotlin.jvm.internal.s.i(headerUiState, "headerUiState");
        kotlin.jvm.internal.s.i(actionsUiState, "actionsUiState");
        kotlin.jvm.internal.s.i(eventsUiState, "eventsUiState");
        kotlin.jvm.internal.s.i(pagingDataFlow, "pagingDataFlow");
        kotlin.jvm.internal.s.i(recentSearchTerms, "recentSearchTerms");
        kotlin.jvm.internal.s.i(highlightedProductsUiState, "highlightedProductsUiState");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onTogglePromoQuickFilter, "onTogglePromoQuickFilter");
        kotlin.jvm.internal.s.i(onToggleKvBrandQuickFilter, "onToggleKvBrandQuickFilter");
        kotlin.jvm.internal.s.i(onToggleVisualization, "onToggleVisualization");
        kotlin.jvm.internal.s.i(onProductSelected, "onProductSelected");
        kotlin.jvm.internal.s.i(onSortingSelected, "onSortingSelected");
        kotlin.jvm.internal.s.i(onToggleWishlist, "onToggleWishlist");
        kotlin.jvm.internal.s.i(onProductQuantityUpdated, "onProductQuantityUpdated");
        kotlin.jvm.internal.s.i(filtersUiState, "filtersUiState");
        kotlin.jvm.internal.s.i(onSubmitFilters, "onSubmitFilters");
        kotlin.jvm.internal.s.i(onProcessedUiEvent, "onProcessedUiEvent");
        kotlin.jvm.internal.s.i(onSearchQuery, "onSearchQuery");
        kotlin.jvm.internal.s.i(onSaveRecent, "onSaveRecent");
        kotlin.jvm.internal.s.i(onDeleteRecentTerms, "onDeleteRecentTerms");
        kotlin.jvm.internal.s.i(onSearchByScan, "onSearchByScan");
        kotlin.jvm.internal.s.i(onOpenPurchasedProducts, "onOpenPurchasedProducts");
        kotlin.jvm.internal.s.i(onOpenWishlist, "onOpenWishlist");
        kotlin.jvm.internal.s.i(onOpenCatalog, "onOpenCatalog");
        kotlin.jvm.internal.s.i(onUpdateOfflineNoteText, "onUpdateOfflineNoteText");
        kotlin.jvm.internal.s.i(onToggleOfflineNoteState, "onToggleOfflineNoteState");
        kotlin.jvm.internal.s.i(onSelectFilter, "onSelectFilter");
        kotlin.jvm.internal.s.i(onToggleFilterValue, "onToggleFilterValue");
        kotlin.jvm.internal.s.i(onResetFilters, "onResetFilters");
        kotlin.jvm.internal.s.i(onResetFilter, "onResetFilter");
        kotlin.jvm.internal.s.i(onMedGuideClick, "onMedGuideClick");
        kotlin.jvm.internal.s.i(onAddNote, "onAddNote");
        kotlin.jvm.internal.s.i(onManagerUrl, "onManagerUrl");
        kotlin.jvm.internal.s.i(onTrackBeacon, "onTrackBeacon");
        kotlin.jvm.internal.s.i(onViewBeacon, "onViewBeacon");
        kotlin.jvm.internal.s.i(communicationMessages, "communicationMessages");
        kotlin.jvm.internal.s.i(onPromoBannerLinkClicked, "onPromoBannerLinkClicked");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-872271125);
        int i26 = i16 & 1;
        if (i26 != 0) {
            i18 = i11;
            i19 = i18 | 6;
        } else {
            i18 = i11;
            if ((i18 & 6) == 0) {
                i19 = i18 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
            } else {
                i19 = i18;
            }
        }
        if ((i18 & 48) == 0) {
            i19 |= interfaceC3901qJ.X(productListUiState) ? 32 : 16;
        }
        if ((i18 & 384) == 0) {
            i19 |= interfaceC3901qJ.X(headerUiState) ? 256 : 128;
        }
        int i27 = i18 & 3072;
        int i28 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i27 == 0) {
            i19 |= interfaceC3901qJ.G(actionsUiState) ? 2048 : 1024;
        }
        if ((i18 & 24576) == 0) {
            i19 |= interfaceC3901qJ.X(eventsUiState) ? 16384 : 8192;
        }
        int i29 = i18 & 196608;
        int i31 = WXMediaMessage.THUMB_LENGTH_LIMIT;
        if (i29 == 0) {
            i19 |= interfaceC3901qJ.G(pagingDataFlow) ? 131072 : 65536;
        }
        if ((i18 & 1572864) == 0) {
            i19 |= interfaceC3901qJ.G(recentSearchTerms) ? 1048576 : 524288;
        }
        if ((i18 & 12582912) == 0) {
            i19 |= interfaceC3901qJ.X(searchOfflineNoteState) ? 8388608 : 4194304;
        }
        if ((i18 & 100663296) == 0) {
            i19 |= interfaceC3901qJ.G(highlightedProductsUiState) ? 67108864 : 33554432;
        }
        if ((i18 & 805306368) == 0) {
            i19 |= interfaceC3901qJ.b(z11) ? 536870912 : 268435456;
        }
        int i32 = i19;
        if ((i12 & 6) == 0) {
            i21 = i12 | (interfaceC3901qJ.b(z12) ? 4 : 2);
        } else {
            i21 = i12;
        }
        if ((i12 & 48) == 0) {
            i21 |= interfaceC3901qJ.G(onBack) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i21 |= interfaceC3901qJ.G(onTogglePromoQuickFilter) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i21 |= interfaceC3901qJ.G(onToggleKvBrandQuickFilter) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i21 |= interfaceC3901qJ.G(onToggleVisualization) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i21 |= interfaceC3901qJ.G(onProductSelected) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i21 |= interfaceC3901qJ.G(onSortingSelected) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i21 |= interfaceC3901qJ.G(onToggleWishlist) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i21 |= interfaceC3901qJ.G(onProductQuantityUpdated) ? 67108864 : 33554432;
        }
        if ((i12 & 805306368) == 0) {
            i21 |= interfaceC3901qJ.G(filtersUiState) ? 536870912 : 268435456;
        }
        int i33 = i21;
        if ((i13 & 6) == 0) {
            i22 = i13 | (interfaceC3901qJ.G(onSubmitFilters) ? 4 : 2);
        } else {
            i22 = i13;
        }
        if ((i13 & 48) == 0) {
            i22 |= interfaceC3901qJ.G(onProcessedUiEvent) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i22 |= interfaceC3901qJ.G(onSearchQuery) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i22 |= interfaceC3901qJ.G(onSaveRecent) ? 2048 : 1024;
        }
        if ((i13 & 24576) == 0) {
            i22 |= interfaceC3901qJ.G(onDeleteRecentTerms) ? 16384 : 8192;
        }
        if ((i13 & 196608) == 0) {
            i22 |= interfaceC3901qJ.G(onSearchByScan) ? 131072 : 65536;
        }
        if ((i13 & 1572864) == 0) {
            i22 |= interfaceC3901qJ.G(onOpenPurchasedProducts) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i22 |= interfaceC3901qJ.G(onOpenWishlist) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i22 |= interfaceC3901qJ.G(onOpenCatalog) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i22 |= interfaceC3901qJ.G(onUpdateOfflineNoteText) ? 536870912 : 268435456;
        }
        if ((i14 & 6) == 0) {
            i23 = i14 | (interfaceC3901qJ.G(onToggleOfflineNoteState) ? 4 : 2);
        } else {
            i23 = i14;
        }
        if ((i14 & 48) == 0) {
            i23 |= interfaceC3901qJ.G(onSelectFilter) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i23 |= interfaceC3901qJ.G(onToggleFilterValue) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            if (interfaceC3901qJ.G(onResetFilters)) {
                i28 = 2048;
            }
            i23 |= i28;
        }
        if ((i14 & 24576) == 0) {
            i23 |= interfaceC3901qJ.G(onResetFilter) ? 16384 : 8192;
        }
        if ((i14 & 196608) == 0) {
            if (interfaceC3901qJ.G(onMedGuideClick)) {
                i31 = 131072;
            }
            i23 |= i31;
        }
        if ((i14 & 1572864) == 0) {
            i23 |= interfaceC3901qJ.G(onAddNote) ? 1048576 : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i23 |= interfaceC3901qJ.G(onManagerUrl) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i23 |= interfaceC3901qJ.G(onTrackBeacon) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i23 |= interfaceC3901qJ.G(onViewBeacon) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i24 = i15 | ((i15 & 8) == 0 ? interfaceC3901qJ.X(communicationMessages) : interfaceC3901qJ.G(communicationMessages) ? 4 : 2);
        } else {
            i24 = i15;
        }
        if ((i15 & 48) == 0) {
            i24 |= interfaceC3901qJ.G(onPromoBannerLinkClicked) ? 32 : 16;
        }
        if (interfaceC3901qJ.q(((i32 & 306783379) == 306783378 && (306783379 & i33) == 306783378 && (i22 & 306783379) == 306783378 && (i23 & 306783379) == 306783378 && (i24 & 19) == 18) ? false : true, i32 & 1)) {
            o4.m mVar3 = i26 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(-872271125, i32, i33, "nl.kruidvat.customer.app.ui.plp.ProductListScreen (ProductListScreen.kt:206)");
            }
            final m9.a aVarB = m9.b.b(pagingDataFlow, null, interfaceC3901qJ, (i32 >> 15) & 14, 1);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            f70.o0 o0Var = (f70.o0) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new C3285e9();
                interfaceC3901qJ.w(objE2);
            }
            final C3285e9 c3285e9 = (C3285e9) objE2;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_stock_success_title, interfaceC3901qJ, 6);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_stock_success_text, interfaceC3901qJ, 6);
            Iterator<c.a> it = eventsUiState.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof c.a.b) {
                        break;
                    }
                }
            }
            c.a aVar2 = next;
            Object objE3 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE3 == companion2.a()) {
                objE3 = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
            boolean zX = ((i22 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901qJ.X(aVar2) | interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.X(strB) | interfaceC3901qJ.X(strB2);
            Object objE4 = interfaceC3901qJ.E();
            if (zX || objE4 == companion2.a()) {
                objE4 = new b(aVar2, o0Var, c3285e9, strB, strB2, onProcessedUiEvent, null);
                aVar = aVar2;
                lVar = onProcessedUiEvent;
                interfaceC3901qJ.w(objE4);
            } else {
                lVar = onProcessedUiEvent;
                aVar = aVar2;
            }
            C3833g1.f(aVar, (z30.p) objE4, interfaceC3901qJ, 0);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion2.a()) {
                i25 = 2;
                interfaceC3830f5 = null;
                objE5 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE5);
            } else {
                i25 = 2;
                interfaceC3830f5 = null;
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE5;
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion2.a()) {
                objE6 = C3886n5.e(Boolean.FALSE, interfaceC3830f5, i25, interfaceC3830f5);
                interfaceC3901qJ.w(objE6);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE6;
            boolean z13 = kotlin.jvm.internal.s.e(aVarB.i().getRefresh(), w.Loading.f46993b) && !headerUiState.getShowLottieLoading();
            long jC = ce0.a.c();
            h4.f fVarE = h4.m.e(351379930, true, new z30.p() { // from class: id0.o1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.Y0(headerUiState, onBack, onSearchByScan, onUpdateOfflineNoteText, onSearchQuery, onSaveRecent, interfaceC3848i22, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            h4.f fVarE2 = h4.m.e(-563605028, true, new z30.p() { // from class: id0.z1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.g1(c3285e9, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            boolean zG = interfaceC3901qJ.G(aVarB);
            Object objE7 = interfaceC3901qJ.E();
            if (zG || objE7 == companion2.a()) {
                objE7 = new z30.a() { // from class: id0.k2
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.h1(aVarB);
                    }
                };
                interfaceC3901qJ.w(objE7);
            }
            o4.m mVar4 = mVar3;
            pd.k(mVar4, fVarE, null, fVarE2, null, 0, jC, 0L, null, z13, false, false, (z30.a) objE7, null, null, null, null, null, h4.m.e(76966849, true, new z30.q() { // from class: id0.v2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.i1(eventsUiState, lVar, interfaceC3848i2, interfaceC3848i23, (t2.x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), h4.m.e(-1056863565, true, new z30.r() { // from class: id0.g3
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return q3.m1(headerUiState, aVarB, z12, recentSearchTerms, searchOfflineNoteState, onDeleteRecentTerms, onSearchQuery, z11, onOpenPurchasedProducts, onOpenWishlist, onToggleOfflineNoteState, onBack, onOpenCatalog, actionsUiState, filtersUiState, highlightedProductsUiState, onToggleVisualization, onTogglePromoQuickFilter, onToggleKvBrandQuickFilter, productListUiState, onProductSelected, onProductQuantityUpdated, onToggleWishlist, onSortingSelected, onSubmitFilters, onSelectFilter, onToggleFilterValue, onResetFilters, onResetFilter, onMedGuideClick, onAddNote, onManagerUrl, onTrackBeacon, onViewBeacon, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, communicationMessages, onPromoBannerLinkClicked, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i32 & 14) | 1575984, 905969664, 257460);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: id0.n3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.x1(mVar2, productListUiState, headerUiState, actionsUiState, eventsUiState, pagingDataFlow, recentSearchTerms, searchOfflineNoteState, highlightedProductsUiState, z11, z12, onBack, onTogglePromoQuickFilter, onToggleKvBrandQuickFilter, onToggleVisualization, onProductSelected, onSortingSelected, onToggleWishlist, onProductQuantityUpdated, filtersUiState, onSubmitFilters, onProcessedUiEvent, onSearchQuery, onSaveRecent, onDeleteRecentTerms, onSearchByScan, onOpenPurchasedProducts, onOpenWishlist, onOpenCatalog, onUpdateOfflineNoteText, onToggleOfflineNoteState, onSelectFilter, onToggleFilterValue, onResetFilters, onResetFilter, onMedGuideClick, onAddNote, onManagerUrl, onTrackBeacon, onViewBeacon, communicationMessages, onPromoBannerLinkClicked, i11, i12, i13, i14, i15, i16, i17, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V1(e4.SearchOfflineNoteState searchOfflineNoteState, final z30.l lVar, final z30.a aVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        String text;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-969240599, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductsList.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:865)");
            }
            final String str = (searchOfflineNoteState == null || (text = searchOfflineNoteState.getText()) == null || x60.r.q0(text)) ? null : text;
            if (str == null) {
                interfaceC3901q.Y(418521685);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(418521686);
                boolean isChecked = searchOfflineNoteState.getIsChecked();
                o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
                boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.X(str) | interfaceC3901q.X(aVar);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: id0.p2
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.W1(lVar, str, aVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.a aVar2 = (z30.a) objE;
                boolean zX2 = interfaceC3901q.X(lVar) | interfaceC3901q.X(str);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: id0.q2
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.X1(lVar, str);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                q4.k(mVarN, str, isChecked, aVar2, (z30.a) objE2, interfaceC3901q, 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean W0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W1(z30.l lVar, String str, z30.a aVar) {
        lVar.invoke(str);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    private static final void X0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X1(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y0(final e4.ProductListHeaderUiState productListHeaderUiState, final z30.a aVar, final z30.a aVar2, final z30.l lVar, final z30.l lVar2, final z30.l lVar3, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(351379930, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous> (ProductListScreen.kt:278)");
            }
            if (productListHeaderUiState.getShowSearchBar()) {
                interfaceC3901q.Y(1124310747);
                rg.h(null, 0L, false, null, h4.m.e(651620691, true, new z30.p() { // from class: id0.f1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return q3.Z0(productListHeaderUiState, aVar2, lVar, lVar2, lVar3, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q, 54), null, null, 0L, null, productListHeaderUiState.getIsModal(), null, aVar, interfaceC3901q, 24960, 0, 1515);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1125351386);
                boolean zX = interfaceC3901q.X(productListHeaderUiState);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = h4.m.c(-187093294, true, new z30.q() { // from class: id0.g1
                        @Override // z30.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return q3.a1(aVar, productListHeaderUiState, (z30.p) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    interfaceC3901q.w(objE);
                }
                final z30.q qVar = (z30.q) objE;
                m.Companion companion = o4.m.INSTANCE;
                v4.r1 navBarColor = productListHeaderUiState.getNavBarColor();
                o4.m mVarD = n2.j.d(companion, navBarColor != null ? navBarColor.getValue() : ce0.a.c(), null, 2, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                t2.y yVar = t2.y.f70889a;
                C2192b1.a(null, h4.m.e(798038879, true, new z30.q() { // from class: id0.h1
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q3.c1(interfaceC3848i2, qVar, productListHeaderUiState, (InterfaceC2257z0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, 48, 1);
                interfaceC3901q.y();
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y1(z30.a aVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1214693079, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductsList.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:883)");
            }
            sc0.g.g(null, null, null, null, ce0.a.u0(), ce0.a.u0(), ce0.a.L(), ce0.a.c(), null, aVar, interfaceC3901q, 14376960, 271);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z0(e4.ProductListHeaderUiState productListHeaderUiState, z30.a aVar, z30.l lVar, z30.l lVar2, z30.l lVar3, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(651620691, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous>.<anonymous> (ProductListScreen.kt:282)");
            }
            String searchedText = productListHeaderUiState.getSearchedText();
            if (searchedText == null) {
                searchedText = "";
            }
            String str = searchedText;
            String searchedText2 = productListHeaderUiState.getSearchedText();
            fe.p(t2.e3.p(o4.m.INSTANCE, l6.i.j(8), 0.0f, 2, null), str, true, searchedText2 == null || x60.r.q0(searchedText2), false, 0L, null, false, null, aVar, lVar, lVar2, lVar3, interfaceC3901q, 390, 0, 496);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Z1(v2.r0 r0Var, int i11, List products) {
        String strValueOf;
        kotlin.jvm.internal.s.i(products, "products");
        ProductUiState productUiState = (ProductUiState) products.get(0);
        id0.q plpRenderingType = productUiState.getPlpRenderingType();
        String str = productUiState.getIsSponsored() ? "sponsor" : "plp";
        int i12 = v.f37879c[productUiState.getPlpRenderingType().ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                Integer bannerPage = productUiState.getBannerPage();
                CriteoPlacementRendering rendering = productUiState.getRendering();
                strValueOf = bannerPage + "-" + (rendering != null ? rendering.getMobileBackgroundImage() : null);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer bannerPage2 = productUiState.getBannerPage();
                CriteoPlacementRendering rendering2 = productUiState.getRendering();
                strValueOf = bannerPage2 + "-" + (rendering2 != null ? rendering2.getMobileBackgroundImage() : null);
            }
        } else {
            strValueOf = String.valueOf(productUiState.getProduct().getCode());
        }
        return i11 + "-" + plpRenderingType + "-" + str + "-" + strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a1(z30.a aVar, e4.ProductListHeaderUiState productListHeaderUiState, z30.p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.G(pVar) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-187093294, i12, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:304)");
            }
            long jG = v4.r1.INSTANCE.g();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: id0.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.b1((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            rg.h(u5.w.d(companion, false, (z30.l) objE, 1, null), jG, false, null, pVar, null, null, 0L, productListHeaderUiState.getIsModal() ? kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_close, interfaceC3901q, 6), aVar, false, null, 48, null)) : null, productListHeaderUiState.getIsModal(), null, !productListHeaderUiState.getIsModal() ? aVar : null, interfaceC3901q, ((i12 << 12) & 57344) | 432, 0, 1256);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a2(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b1(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, -10.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c1(InterfaceC3848i2 interfaceC3848i2, final z30.q qVar, final e4.ProductListHeaderUiState productListHeaderUiState, final InterfaceC2257z0 SharedTransitionLayout, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(SharedTransitionLayout, "$this$SharedTransitionLayout");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(SharedTransitionLayout) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(798038879, i12, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:327)");
            }
            C2199e.b(Boolean.valueOf(A1(interfaceC3848i2)), null, null, null, "pageScrolledTransition", null, h4.m.e(1868716450, true, new z30.r() { // from class: id0.r1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return q3.d1(qVar, productListHeaderUiState, SharedTransitionLayout, (InterfaceC2205g) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1597440, 46);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c2(InterfaceC3848i2 interfaceC3848i2) {
        L1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d1(z30.q qVar, final e4.ProductListHeaderUiState productListHeaderUiState, final InterfaceC2257z0 interfaceC2257z0, final InterfaceC2205g AnimatedContent, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(AnimatedContent, "$this$AnimatedContent");
        if (C3804c0.m()) {
            C3804c0.q(1868716450, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:331)");
        }
        if (z11) {
            interfaceC3901q2.Y(-432526708);
            qVar.invoke(h4.m.e(-402805511, true, new z30.p() { // from class: id0.o2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.f1(productListHeaderUiState, interfaceC2257z0, AnimatedContent, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, 6);
            interfaceC3901q2.R();
        } else {
            interfaceC3901q2.Y(-434209636);
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            qVar.invoke(null, interfaceC3901q2, 6);
            String title = productListHeaderUiState.getTitle();
            if (title == null) {
                interfaceC3901q2.Y(1127131362);
            } else {
                interfaceC3901q2.Y(1127131363);
                long jG = l6.x.g(24);
                long jG2 = l6.x.g(30);
                TextStyle textStyle = new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null);
                float f11 = 16;
                o4.m mVarL = InterfaceC2257z0.l(interfaceC2257z0, t2.e3.r(t2.e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(8), 5, null), interfaceC2257z0.u(OTUXParamsKeys.OT_UX_TITLE, interfaceC3901q2, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                Object objE = interfaceC3901q2.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: id0.n2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.e1((u5.i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3423nc.o(title, u5.w.d(mVarL, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d2(InterfaceC3848i2 interfaceC3848i2) {
        j2(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e1(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e2(z30.p pVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        pVar.invoke(E1(interfaceC3848i2), Boolean.TRUE);
        l30.j0 j0Var = l30.j0.f45804a;
        F1(interfaceC3848i2, null);
        H1(interfaceC3848i22, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f1(e4.ProductListHeaderUiState productListHeaderUiState, InterfaceC2257z0 interfaceC2257z0, InterfaceC2205g interfaceC2205g, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-402805511, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:359)");
            }
            String title = productListHeaderUiState.getTitle();
            if (title == null || x60.r.q0(title)) {
                interfaceC3901q2.Y(141868201);
            } else {
                interfaceC3901q2.Y(159809699);
                String title2 = productListHeaderUiState.getTitle();
                long jG = l6.x.g(16);
                long jG2 = l6.x.g(20);
                C3423nc.o(title2, InterfaceC2257z0.l(interfaceC2257z0, o4.m.INSTANCE, interfaceC2257z0.u(OTUXParamsKeys.OT_UX_TITLE, interfaceC3901q2, 6), interfaceC2205g, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f2(z30.l lVar, e4.ProductListHeaderUiState productListHeaderUiState, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        Product productE1 = E1(interfaceC3848i2);
        kotlin.jvm.internal.s.f(productE1);
        Integer numG1 = G1(interfaceC3848i22);
        kotlin.jvm.internal.s.f(numG1);
        lVar.invoke(new CartUpdate(productE1, numG1, d80.a.f23479a.g(productListHeaderUiState.getPlpType()), new QuantityUpdate(0, 1)));
        l30.j0 j0Var = l30.j0.f45804a;
        F1(interfaceC3848i2, null);
        H1(interfaceC3848i22, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g1(C3285e9 c3285e9, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-563605028, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous> (ProductListScreen.kt:246)");
            }
            C3270d9.f(c3285e9, null, id0.l.f37683a.p(), interfaceC3901q, 390, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g2(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23) {
        l2(interfaceC3848i2, false);
        F1(interfaceC3848i22, null);
        H1(interfaceC3848i23, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h1(m9.a aVar) {
        aVar.j();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h2(o4.m mVar, m9.a aVar, e4.ProductListActionsUiState productListActionsUiState, ProductFiltersUiState productFiltersUiState, e4.ProductListHeaderUiState productListHeaderUiState, List list, z30.a aVar2, z30.l lVar, z30.p pVar, e4.ProductListUiState productListUiState, e4.SearchOfflineNoteState searchOfflineNoteState, z30.p pVar2, z30.l lVar2, z30.s sVar, z30.l lVar3, z30.l lVar4, z30.a aVar3, z30.l lVar5, z30.l lVar6, z30.a aVar4, z30.l lVar7, z30.p pVar3, z30.a aVar5, z30.l lVar8, z30.a aVar6, z30.a aVar7, z30.l lVar9, z30.l lVar10, z30.l lVar11, z30.p pVar4, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        C1(mVar, aVar, productListActionsUiState, productFiltersUiState, productListHeaderUiState, list, aVar2, lVar, pVar, productListUiState, searchOfflineNoteState, pVar2, lVar2, sVar, lVar3, lVar4, aVar3, lVar5, lVar6, aVar4, lVar7, pVar3, aVar5, lVar8, aVar6, aVar7, lVar9, lVar10, lVar11, pVar4, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i1(c.EventUiState eventUiState, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String strA;
        String str;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(76966849, i12, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous> (ProductListScreen.kt:386)");
            }
            Object objU0 = kotlin.collections.u.u0(eventUiState.b());
            final c.a.CartWarnings cartWarnings = objU0 instanceof c.a.CartWarnings ? (c.a.CartWarnings) objU0 : null;
            boolean z11 = (cartWarnings != null ? cartWarnings.getOrderWarning() : null) != null;
            OrderWarning orderWarning = cartWarnings != null ? cartWarnings.getOrderWarning() : null;
            if (orderWarning == null) {
                interfaceC3901q.Y(-592800937);
                interfaceC3901q.R();
                strA = null;
            } else {
                interfaceC3901q.Y(950708714);
                strA = da0.l.a(orderWarning, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarH = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(cartWarnings) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: id0.o3
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.j1(cartWarnings, lVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(mVarH, strA, z11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 0, 504);
            boolean z12 = y1(interfaceC3848i2) != null;
            OrderWarning orderWarningY1 = y1(interfaceC3848i2);
            if (orderWarningY1 == null) {
                interfaceC3901q.Y(-592497385);
                interfaceC3901q.R();
                str = null;
            } else {
                interfaceC3901q.Y(950718506);
                String strA2 = da0.l.a(orderWarningY1, interfaceC3901q, 0);
                interfaceC3901q.R();
                str = strA2;
            }
            o4.m mVarH2 = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: id0.p3
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.k1(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            eg.u(mVarH2, str, z12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE2, interfaceC3901q, 805306368, 504);
            boolean zW0 = W0(interfaceC3848i22);
            o4.m mVarH3 = t2.x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = new z30.a() { // from class: id0.t0
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.l1(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            eg.o(mVarH3, zW0, 0L, nl.kruidvat.voordeelkaart.R.string.product_note_add_confirmation_title, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean i2(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j1(c.a.CartWarnings cartWarnings, z30.l lVar) {
        if (cartWarnings != null) {
            lVar.invoke(cartWarnings);
        }
        return l30.j0.f45804a;
    }

    private static final void j2(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k1(InterfaceC3848i2 interfaceC3848i2) {
        z1(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    private static final boolean k2(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l1(InterfaceC3848i2 interfaceC3848i2) {
        X0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    private static final void l2(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m1(final e4.ProductListHeaderUiState productListHeaderUiState, m9.a aVar, boolean z11, Set set, e4.SearchOfflineNoteState searchOfflineNoteState, z30.a aVar2, final z30.l lVar, boolean z12, z30.a aVar3, z30.a aVar4, z30.l lVar2, final z30.a aVar5, final z30.a aVar6, e4.ProductListActionsUiState productListActionsUiState, ProductFiltersUiState productFiltersUiState, List list, z30.a aVar7, z30.l lVar3, z30.p pVar, e4.ProductListUiState productListUiState, final z30.p pVar2, z30.l lVar4, z30.s sVar, z30.l lVar5, z30.a aVar8, z30.l lVar6, z30.p pVar3, z30.a aVar9, z30.l lVar7, z30.a aVar10, final z30.l lVar8, z30.l lVar9, z30.l lVar10, z30.p pVar4, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, a70.c cVar, z30.l lVar11, t2.x KVScaffold, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) throws FileNotFoundException {
        int i12;
        String searchedText;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q2.G(onTooltip) ? 32 : 16;
        }
        if (interfaceC3901q2.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1056863565, i12, -1, "nl.kruidvat.customer.app.ui.plp.ProductListScreen.<anonymous> (ProductListScreen.kt:418)");
            }
            final t4.o oVar = (t4.o) interfaceC3901q2.Q(androidx.compose.ui.platform.c1.i());
            if (productListHeaderUiState.getPlpType() == PLPType.SEARCH && (((searchedText = productListHeaderUiState.getSearchedText()) == null || x60.r.q0(searchedText)) && aVar.i().getIsIdle() && aVar.g() == 0)) {
                interfaceC3901q2.Y(1383130472);
                o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.G(oVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: id0.u0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.n1(lVar, oVar, (String) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                z30.l lVar12 = (z30.l) objE;
                boolean zG = interfaceC3901q2.G(oVar);
                Object objE2 = interfaceC3901q2.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: id0.v0
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.o1(oVar);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                o2(mVarF, z11, set, searchOfflineNoteState, aVar2, lVar12, z12, aVar3, aVar4, lVar2, (z30.a) objE2, interfaceC3901q2, 6, 0, 0);
                interfaceC3901q2.R();
            } else if (aVar.g() == 0) {
                interfaceC3901q2.Y(-2033564433);
                if (kotlin.jvm.internal.s.e(aVar.i().getRefresh(), w.Loading.f46993b)) {
                    interfaceC3901q2.Y(1384045561);
                    if (productListHeaderUiState.getShowLottieLoading()) {
                        interfaceC3901q2.Y(1384101702);
                        m2(interfaceC3901q2, 0);
                    } else {
                        interfaceC3901q2.Y(1362389519);
                    }
                    interfaceC3901q2.R();
                    interfaceC3901q2.R();
                } else if (z11) {
                    interfaceC3901q2.Y(1384229608);
                    id0.o.c(t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null), aVar3, aVar4, interfaceC3901q2, 6, 0);
                    interfaceC3901q2.R();
                } else if (aVar.i().getIsIdle()) {
                    interfaceC3901q2.Y(1384642404);
                    o4.m mVarF2 = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                    boolean zG2 = interfaceC3901q2.G(oVar);
                    Object objE3 = interfaceC3901q2.E();
                    if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = new z30.a() { // from class: id0.w0
                            @Override // z30.a
                            public final Object invoke() {
                                return q3.r1(oVar);
                            }
                        };
                        interfaceC3901q2.w(objE3);
                    }
                    z30.a aVar11 = (z30.a) objE3;
                    boolean zX2 = interfaceC3901q2.X(productListHeaderUiState) | interfaceC3901q2.X(aVar5) | interfaceC3901q2.X(aVar6);
                    Object objE4 = interfaceC3901q2.E();
                    if (zX2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                        objE4 = new z30.a() { // from class: id0.x0
                            @Override // z30.a
                            public final Object invoke() {
                                return q3.s1(productListHeaderUiState, aVar5, aVar6);
                            }
                        };
                        interfaceC3901q2.w(objE4);
                    }
                    y0(mVarF2, productListHeaderUiState, z12, searchOfflineNoteState, aVar3, aVar4, lVar2, aVar11, (z30.a) objE4, interfaceC3901q2, 6, 0);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(-2033546633);
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(1385680594);
                final Context context = (Context) interfaceC3901q2.Q(AndroidCompositionLocals_androidKt.d());
                boolean zX3 = interfaceC3901q2.X(productListHeaderUiState);
                Object objE5 = interfaceC3901q2.E();
                if (zX3 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new c(productListHeaderUiState, null);
                    interfaceC3901q2.w(objE5);
                }
                C3833g1.f(productListHeaderUiState, (z30.p) objE5, interfaceC3901q2, 0);
                l30.j0 j0Var = l30.j0.f45804a;
                boolean zX4 = interfaceC3901q2.X(productListHeaderUiState);
                Object objE6 = interfaceC3901q2.E();
                if (zX4 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new d(productListHeaderUiState, null);
                    interfaceC3901q2.w(objE6);
                }
                C3833g1.f(j0Var, (z30.p) objE6, interfaceC3901q2, 6);
                o4.m mVarF3 = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                boolean zX5 = interfaceC3901q2.X(pVar2);
                Object objE7 = interfaceC3901q2.E();
                if (zX5 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                    objE7 = new z30.p() { // from class: id0.y0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return q3.t1(pVar2, (Product) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3901q2.w(objE7);
                }
                z30.p pVar5 = (z30.p) objE7;
                Object objE8 = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE8 == companion.a()) {
                    objE8 = new z30.l() { // from class: id0.z0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.u1(interfaceC3848i2, (OrderWarning) obj);
                        }
                    };
                    interfaceC3901q2.w(objE8);
                }
                z30.l lVar13 = (z30.l) objE8;
                Object objE9 = interfaceC3901q2.E();
                if (objE9 == companion.a()) {
                    objE9 = new z30.l() { // from class: id0.a1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.v1(interfaceC3848i22, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3901q2.w(objE9);
                }
                z30.l lVar14 = (z30.l) objE9;
                boolean zG3 = interfaceC3901q2.G(oVar);
                Object objE10 = interfaceC3901q2.E();
                if (zG3 || objE10 == companion.a()) {
                    objE10 = new z30.a() { // from class: id0.b1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.w1(oVar);
                        }
                    };
                    interfaceC3901q2.w(objE10);
                }
                z30.a aVar12 = (z30.a) objE10;
                boolean zG4 = ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q2.G(context);
                Object objE11 = interfaceC3901q2.E();
                if (zG4 || objE11 == companion.a()) {
                    objE11 = new z30.a() { // from class: id0.c1
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.p1(onTooltip, context);
                        }
                    };
                    interfaceC3901q2.w(objE11);
                }
                z30.a aVar13 = (z30.a) objE11;
                boolean zX6 = interfaceC3901q2.X(lVar8);
                Object objE12 = interfaceC3901q2.E();
                if (zX6 || objE12 == companion.a()) {
                    objE12 = new z30.l() { // from class: id0.e1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.q1(lVar8, interfaceC3848i23, (Product) obj);
                        }
                    };
                    interfaceC3901q2.w(objE12);
                }
                C1(mVarF3, aVar, productListActionsUiState, productFiltersUiState, productListHeaderUiState, list, aVar7, lVar3, pVar, productListUiState, searchOfflineNoteState, pVar5, lVar4, sVar, lVar13, lVar5, aVar8, lVar14, lVar2, aVar12, lVar6, pVar3, aVar9, lVar7, aVar13, aVar10, (z30.l) objE12, lVar9, lVar10, pVar4, interfaceC3901q2, (m9.a.f49656f << 3) | 6, 12607488, 0, 0);
                interfaceC3901q2 = interfaceC3901q2;
                interfaceC3901q2.R();
            }
            o4.m mVarH = t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarJ = KVScaffold.j(mVarH, companion2.b());
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarJ);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            b00.b.b(cVar, bz.e.plp, true, false, true, lVar11, null, interfaceC3901q2, GandalfUICMessage.f11447i | 28080, 64);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final void m2(InterfaceC3901q interfaceC3901q, final int i11) throws FileNotFoundException {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(628381050);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(628381050, i11, -1, "nl.kruidvat.customer.app.ui.plp.PurchasedProductsLoader (ProductListScreen.kt:1584)");
            }
            e.b bVarG = o4.e.INSTANCE.g();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarF = t2.x3.f(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), bVarG, interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            t2.a4.a(t2.i0.e(j0Var, companion, 1.0f, false, 2, null), interfaceC3901qJ, 0);
            o4.m mVarC = t2.x3.c(t2.x3.h(companion, 0.0f, 1, null), 0.25f);
            float f11 = 16;
            C3082l7.d(t2.e3.n(mVarC, l6.i.j(f11)), nl.kruidvat.voordeelkaart.R.raw.previous_bought_loader, null, interfaceC3901qJ, 54, 4);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.purchased_products_loader_title, interfaceC3901qJ, 6), t2.e3.r(t2.e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(32), 0.0f, l6.i.j(8), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.purchased_products_loader_message, interfaceC3901qJ, 6), t2.e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            interfaceC3901qJ = interfaceC3901qJ;
            t2.a4.a(t2.i0.e(j0Var, companion, 1.0f, false, 2, null), interfaceC3901qJ, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: id0.k1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.n2(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n1(z30.l lVar, t4.o oVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        t4.o.A(oVar, false, 1, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n2(int i11, InterfaceC3901q interfaceC3901q, int i12) throws FileNotFoundException {
        m2(interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o1(t4.o oVar) {
        t4.o.A(oVar, false, 1, null);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void o2(o4.m r30, boolean r31, final java.util.Set<java.lang.String> r32, final id0.e4.SearchOfflineNoteState r33, final z30.a<l30.j0> r34, final z30.l<? super java.lang.String, l30.j0> r35, final boolean r36, final z30.a<l30.j0> r37, final z30.a<l30.j0> r38, final z30.l<? super java.lang.String, l30.j0> r39, final z30.a<l30.j0> r40, kotlin.InterfaceC3901q r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id0.q3.o2(o4.m, boolean, java.util.Set, id0.e4$m, z30.a, z30.l, boolean, z30.a, z30.a, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p1(z30.l lVar, Context context) {
        lVar.invoke(new Tooltip(context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_title), context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_subtitle), null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_kruidvat_truck), null, null, null, R.styleable.AppCompatTheme_viewInflaterClass, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p2(final Set set, boolean z11, boolean z12, final e4.SearchOfflineNoteState searchOfflineNoteState, final z30.l lVar, final z30.a aVar, final z30.a aVar2, final z30.l lVar2, final z30.a aVar3, final z30.a aVar4, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        v2.r0.g(LazyColumn, null, null, h4.m.c(-363697020, true, new z30.q() { // from class: id0.h2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q3.q2(searchOfflineNoteState, lVar, aVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        if (set.isEmpty()) {
            set = null;
        }
        if (set != null) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(-166400255, true, new z30.q() { // from class: id0.i2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.t2(aVar2, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            v2.r0.i(LazyColumn, set.size(), null, null, h4.m.c(2021031242, true, new z30.r() { // from class: id0.j2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return q3.x2(set, lVar2, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 6, null);
        }
        if (z11) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(-2041942881, true, new z30.q() { // from class: id0.l2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q3.A2(aVar3, aVar4, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        if (z12) {
            v2.r0.g(LazyColumn, null, null, id0.l.f37683a.l(), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q1(z30.l lVar, InterfaceC3848i2 interfaceC3848i2, Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        X0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q2(e4.SearchOfflineNoteState searchOfflineNoteState, final z30.l lVar, final z30.a aVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        String text;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-363697020, i11, -1, "nl.kruidvat.customer.app.ui.plp.SearchScreen.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:1312)");
            }
            final String str = (searchOfflineNoteState == null || (text = searchOfflineNoteState.getText()) == null || x60.r.q0(text)) ? null : text;
            if (str == null) {
                interfaceC3901q.Y(1304640474);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1304640475);
                boolean isChecked = searchOfflineNoteState.getIsChecked();
                o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
                boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.X(str) | interfaceC3901q.X(aVar);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: id0.y2
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.r2(lVar, str, aVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.a aVar2 = (z30.a) objE;
                boolean zX2 = interfaceC3901q.X(lVar) | interfaceC3901q.X(str);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: id0.z2
                        @Override // z30.a
                        public final Object invoke() {
                            return q3.s2(lVar, str);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                q4.k(mVarN, str, isChecked, aVar2, (z30.a) objE2, interfaceC3901q, 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r1(t4.o oVar) {
        t4.o.A(oVar, false, 1, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r2(z30.l lVar, String str, z30.a aVar) {
        lVar.invoke(str);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s1(e4.ProductListHeaderUiState productListHeaderUiState, z30.a aVar, z30.a aVar2) {
        PLPType plpType = productListHeaderUiState.getPlpType();
        if ((plpType == null ? -1 : v.f37877a[plpType.ordinal()]) == 1) {
            aVar.invoke();
        } else {
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s2(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t1(z30.p pVar, Product product, boolean z11) {
        pVar.invoke(product, Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t2(final z30.a aVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-166400255, i11, -1, "nl.kruidvat.customer.app.ui.plp.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:1329)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarP = t2.e3.p(t2.x3.h(companion, 0.0f, 1, null), l6.i.j(16), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(t2.j.f70622a.j(), cVarI, interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_header, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.l() { // from class: id0.r2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.u2((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, u5.w.d(companion, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            t2.a4.a(t2.t3.e(u3Var, companion, 1.0f, false, 2, null), interfaceC3901q, 0);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_delete_recents, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.s0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16642008, null);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: id0.s2
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.v2(aVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            o4.m mVarL = ee0.l0.l(companion, (z30.a) objE2);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = new z30.l() { // from class: id0.t2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.w2((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3423nc.o(strB2, u5.w.d(mVarL, false, (z30.l) objE3, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u1(InterfaceC3848i2 interfaceC3848i2, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z1(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u2(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        u5.g0.F0(semantics, 1.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v1(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        B1(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v2(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w1(t4.o oVar) {
        t4.o.A(oVar, false, 1, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w2(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x1(o4.m mVar, e4.ProductListUiState productListUiState, e4.ProductListHeaderUiState productListHeaderUiState, e4.ProductListActionsUiState productListActionsUiState, c.EventUiState eventUiState, i70.g gVar, Set set, e4.SearchOfflineNoteState searchOfflineNoteState, List list, boolean z11, boolean z12, z30.a aVar, z30.l lVar, z30.p pVar, z30.a aVar2, z30.p pVar2, z30.l lVar2, z30.s sVar, z30.l lVar3, ProductFiltersUiState productFiltersUiState, z30.a aVar3, z30.l lVar4, z30.l lVar5, z30.l lVar6, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.p pVar3, z30.a aVar9, z30.l lVar10, z30.a aVar10, z30.l lVar11, z30.l lVar12, z30.l lVar13, z30.p pVar4, a70.c cVar, z30.l lVar14, int i11, int i12, int i13, int i14, int i15, int i16, int i17, InterfaceC3901q interfaceC3901q, int i18) {
        V0(mVar, productListUiState, productListHeaderUiState, productListActionsUiState, eventUiState, gVar, set, searchOfflineNoteState, list, z11, z12, aVar, lVar, pVar, aVar2, pVar2, lVar2, sVar, lVar3, productFiltersUiState, aVar3, lVar4, lVar5, lVar6, aVar4, aVar5, aVar6, aVar7, aVar8, lVar7, lVar8, lVar9, pVar3, aVar9, lVar10, aVar10, lVar11, lVar12, lVar13, pVar4, cVar, lVar14, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14), C3905q3.a(i15), i16, i17);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x2(Set set, final z30.l lVar, v2.f items, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2021031242, i13, -1, "nl.kruidvat.customer.app.ui.plp.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListScreen.kt:1370)");
            }
            final String str = (String) kotlin.collections.u.l0(set, i11);
            final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_search_history, new Object[]{str}, interfaceC3901q, 6);
            m.Companion companion = o4.m.INSTANCE;
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            j.f fVarR = jVar.r(l6.i.j(f11));
            e.c cVarI = companion2.i();
            o4.m mVarH = t2.x3.h(companion, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.X(str);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: id0.a3
                    @Override // z30.a
                    public final Object invoke() {
                        return q3.y2(lVar, str);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarR = t2.e3.r(t2.e3.p(ee0.l0.l(mVarH, (z30.a) objE), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarI, interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarR);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.u3 u3Var = t2.u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_search_inputfield, interfaceC3901q, 6), null, t2.e3.r(t2.x3.r(companion, k00.a.g(24, interfaceC3901q, 6)), 0.0f, l6.i.j(2), 0.0f, 0.0f, 13, null), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3120, 0);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
            int iC = c80.d.c(1, null, interfaceC3901q, 6, 2);
            boolean zX2 = interfaceC3901q.X(strC);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: id0.b3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q3.z2(strC, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3423nc.o(str, u5.w.d(companion, false, (z30.l) objE2, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, iC, 0, null, textStyle, interfaceC3901q, 0, 0, 114684);
            interfaceC3901q.y();
            C3156t4.b(t2.e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final void y0(o4.m mVar, final e4.ProductListHeaderUiState productListHeaderUiState, final boolean z11, final e4.SearchOfflineNoteState searchOfflineNoteState, final z30.a<l30.j0> aVar, final z30.a<l30.j0> aVar2, final z30.l<? super String, l30.j0> lVar, final z30.a<l30.j0> aVar3, final z30.a<l30.j0> aVar4, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        String text;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1696598225);
        int i17 = i12 & 1;
        if (i17 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(productListHeaderUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(searchOfflineNoteState) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i13 |= interfaceC3901qJ.G(aVar2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(aVar3) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.G(aVar4) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((i13 & 38347923) != 38347922, i13 & 1)) {
            if (i17 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1696598225, i13, -1, "nl.kruidvat.customer.app.ui.plp.ProductListEmptyScreen (ProductListScreen.kt:1445)");
            }
            PLPType plpType = productListHeaderUiState.getPlpType();
            if (plpType == null || !plpType.isPurchasedProduct()) {
                interfaceC3901qJ.Y(-179522937);
                j.m mVarK = t2.j.f70622a.k();
                e.Companion companion = o4.e.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar2);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                final String str = (searchOfflineNoteState == null || (text = searchOfflineNoteState.getText()) == null || x60.r.q0(text)) ? null : text;
                if (str == null) {
                    interfaceC3901qJ.Y(-1619726615);
                    interfaceC3901qJ.R();
                    i15 = i13;
                    i14 = 32;
                    i16 = 16;
                } else {
                    interfaceC3901qJ.Y(-1619726614);
                    boolean isChecked = searchOfflineNoteState.getIsChecked();
                    o4.m mVarN = t2.e3.n(o4.m.INSTANCE, l6.i.j(16));
                    int i18 = 3670016 & i13;
                    boolean zX = ((i13 & 29360128) == 8388608) | (i18 == 1048576) | interfaceC3901qJ.X(str);
                    Object objE = interfaceC3901qJ.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: id0.m1
                            @Override // z30.a
                            public final Object invoke() {
                                return q3.B0(lVar, str, aVar3);
                            }
                        };
                        interfaceC3901qJ.w(objE);
                    }
                    z30.a aVar5 = (z30.a) objE;
                    boolean zX2 = (i18 == 1048576) | interfaceC3901qJ.X(str);
                    Object objE2 = interfaceC3901qJ.E();
                    if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.a() { // from class: id0.n1
                            @Override // z30.a
                            public final Object invoke() {
                                return q3.C0(lVar, str);
                            }
                        };
                        interfaceC3901qJ.w(objE2);
                    }
                    z30.a aVar6 = (z30.a) objE2;
                    i14 = 32;
                    i15 = i13;
                    i16 = 16;
                    q4.k(mVarN, str, isChecked, aVar5, aVar6, interfaceC3901qJ, 6, 0);
                    interfaceC3901qJ = interfaceC3901qJ;
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    interfaceC3901qJ.R();
                }
                z4.c cVarC = s5.d.c(2131165959, interfaceC3901qJ, 6);
                m.Companion companion3 = o4.m.INSTANCE;
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                n2.k1.c(cVarC, null, j0Var.c(companion3, companion.g()), null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_noresult_header, interfaceC3901q2, 6);
                long jG = l6.x.g(21);
                long jG2 = l6.x.g(24);
                b6.m mVarB = ce0.c.b();
                FontWeight fontWeight = new FontWeight(700);
                long jU0 = ce0.a.u0();
                j.Companion companion4 = i6.j.INSTANCE;
                float f11 = i16;
                int i19 = i15;
                C3423nc.o(strB, t2.e3.r(t2.e3.p(t2.x3.h(companion3, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(i14), 0.0f, l6.i.j(8), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_noresult_description, interfaceC3901q2, 6), t2.e3.p(t2.x3.h(companion3, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(i16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901q2;
                if (z11) {
                    interfaceC3901qJ.Y(-1617778419);
                    int i21 = i19 >> 9;
                    qc.f(t2.e3.p(companion3, 0.0f, l6.i.j(f11), 1, null), aVar, aVar2, interfaceC3901qJ, (i21 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6 | (i21 & 896), 0);
                } else {
                    interfaceC3901qJ.Y(-1687962419);
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-182023583);
                j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
                boolean z12 = ((234881024 & i13) == 67108864) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE3 = interfaceC3901qJ.E();
                if (z12 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: id0.l1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q3.z0(productListHeaderUiState, aVar4, (v2.r0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                v2.e.d(mVar2, null, null, false, fVarR, null, null, false, null, (z30.l) objE3, interfaceC3901qJ, (i13 & 14) | 24576, 494);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar3 = mVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: id0.p1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q3.D0(mVar3, productListHeaderUiState, z11, searchOfflineNoteState, aVar, aVar2, lVar, aVar3, aVar4, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OrderWarning y1(InterfaceC3848i2<OrderWarning> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y2(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z0(e4.ProductListHeaderUiState productListHeaderUiState, final z30.a aVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        N0(LazyColumn, productListHeaderUiState);
        id0.l lVar = id0.l.f37683a;
        v2.r0.g(LazyColumn, null, null, lVar.m(), 3, null);
        v2.r0.g(LazyColumn, null, null, lVar.o(), 3, null);
        v2.r0.g(LazyColumn, null, null, h4.m.c(-561237753, true, new z30.q() { // from class: id0.m2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q3.A0(aVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return l30.j0.f45804a;
    }

    private static final void z1(InterfaceC3848i2<OrderWarning> interfaceC3848i2, OrderWarning orderWarning) {
        interfaceC3848i2.setValue(orderWarning);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z2(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }
}

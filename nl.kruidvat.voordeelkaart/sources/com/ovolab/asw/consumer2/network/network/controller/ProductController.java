package com.ovolab.asw.consumer2.network.network.controller;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.PopularSearchTerm;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceResource;
import com.ovolab.asw.consumer2.network.model.product.Autocomplete;
import com.ovolab.asw.consumer2.network.model.product.GiftWrapOptions;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductReviewsSearchResult;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.model.product.ProductsPurchased;
import com.ovolab.asw.consumer2.network.model.product.ProductsReference;
import com.ovolab.asw.consumer2.network.model.product.Review;
import com.ovolab.asw.consumer2.network.model.product.ReviewTraitsResponse;
import com.ovolab.asw.consumer2.network.model.product.Suggestions;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.model.store.StoreStockLevel;
import com.ovolab.asw.consumer2.network.network.InputStreamRequestBody;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.ProductService;
import gk0.y;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.e;
import l30.j0;
import l30.v;
import q30.b;
import ve0.x;
import ve0.y;
import z30.l;

/* JADX INFO: compiled from: ProductController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 v2\u00020\u0001:\u0001vB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jn\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJz\u0010\"\u001a$\u0012\u0006\b\u0001\u0012\u00020 \u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u00130\u0011j\b\u0012\u0004\u0012\u00020 `!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\"\u0010#Jx\u0010\"\u001a$\u0012\u0006\b\u0001\u0012\u00020 \u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u00130\u0011j\b\u0012\u0004\u0012\u00020 `!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\"\u0010$Jd\u0010%\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00112\u0006\u0010\u001e\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b%\u0010&JZ\u0010'\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00112\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b'\u0010(JX\u0010'\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00112\b\b\u0002\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b'\u0010)Jf\u0010,\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00112\b\b\u0002\u0010\n\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b,\u0010-Jj\u00100\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00112\b\b\u0002\u0010\n\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b0\u00101JN\u00105\u001a6\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020403\u0012\u0014\b\u0001\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u000204030\u00130\u0011j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020403`!2\b\b\u0002\u00102\u001a\u00020\rH\u0086@¢\u0006\u0004\b5\u00106J4\u00108\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b8\u00109J2\u00108\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b8\u0010\u001aJ4\u0010;\u001a\u0014\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b;\u00109JR\u0010>\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002070=\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002070=0\u00130\u00112\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006032\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b>\u0010?JP\u0010>\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002070=\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002070=0\u00130\u00112\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006032\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b>\u0010@J>\u0010C\u001a\u0014\u0012\u0004\u0012\u00020B\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010=H\u0086@¢\u0006\u0004\bC\u0010DJ4\u0010F\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00130\u00112\u0006\u0010E\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\bF\u00109Jt\u0010L\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\bL\u0010MJ|\u0010L\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020N2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\bL\u0010QJ2\u0010T\u001a\u0014\u0012\u0004\u0012\u00020S\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bT\u0010\u001aJb\u0010W\u001a$\u0012\u0006\b\u0001\u0012\u00020V\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020V0\u00130\u0011j\b\u0012\u0004\u0012\u00020V`!2\u0006\u0010U\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\bW\u0010XJ*\u0010[\u001a\u0014\u0012\u0004\u0012\u00020Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u00130\u00112\u0006\u0010Y\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b[\u0010\u001dJn\u0010e\u001a\u0014\u0012\u0004\u0012\u00020d\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\\2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010_\u001a\u00020\u00062\u001e\u0010c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\u00060`03H\u0086@¢\u0006\u0004\be\u0010fJ*\u0010h\u001a\u0014\u0012\u0004\u0012\u00020g\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bh\u0010\u001dJ*\u0010i\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bi\u0010\u001dJ4\u0010k\u001a\u0014\u0012\u0004\u0012\u00020Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u00130\u00112\u0006\u0010Y\u001a\u00020\u00062\b\b\u0002\u0010j\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bk\u0010lJ4\u0010n\u001a\u0014\u0012\u0004\u0012\u00020Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u00130\u00112\u0006\u0010Y\u001a\u00020\u00062\b\b\u0002\u0010m\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bn\u0010lJ*\u0010o\u001a\u0014\u0012\u0004\u0012\u00020Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u00130\u00112\u0006\u0010Y\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bo\u0010\u001dJ*\u0010p\u001a\u0014\u0012\u0004\u0012\u00020Z\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u00130\u00112\u0006\u0010Y\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bp\u0010\u001dJ:\u0010r\u001a$\u0012\u0006\b\u0001\u0012\u00020q\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020q0\u00130\u0011j\b\u0012\u0004\u0012\u00020q`!2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\br\u0010\u001dJ*\u0010t\u001a\u0014\u0012\u0004\u0012\u00020s\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0\u00130\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\bt\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010u¨\u0006w"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "", "Lcom/ovolab/asw/consumer2/network/services/ProductService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ProductService;)V", "", "productCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "query", "", "needsTotal", "", "currentPage", "pageSize", "sort", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductReviewsSearchResult;", "Lgk0/y;", "getPaginatedReviews", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "term", "config", "Lcom/ovolab/asw/consumer2/network/model/product/Autocomplete;", "searchAutocomplete", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Suggestions;", "searchSuggestions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "categoryCode", "storeCode", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "search", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchProductsByCategory", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchProducts", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandKey", "brandValue", "searchProductsForBrand", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "categoryKey", "categoryValue", "searchProductsForCategory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maxResults", "", "Lcom/ovolab/asw/consumer2/network/model/PopularSearchTerm;", "searchPopularTerms", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProductDetail", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference;", "getProductByReference", "productCodes", "", "getProductsDetail", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fieldsBody", "Ljava/lang/Void;", "addProductReview", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eanCode", "getProductDetailForEan", "location", "isOnlyExpress", "country", "filter", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "getProductStockStores", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "latitude", "longitude", "(Ljava/lang/String;DDLcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeName", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockLevel;", "getProductStockByStore", "userId", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsPurchased;", "getPurchasedProducts", "(Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/services/FieldsRequested;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reviewId", "Ll30/j0;", "reportReview", "Landroid/content/Context;", "context", "reviewFields", "mediasDataPartName", "Ll30/y;", "Lve0/x;", "Landroid/net/Uri;", "medias", "Lcom/ovolab/asw/consumer2/network/model/product/Review;", "postNewReview", "(Ljava/lang/String;Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ReviewTraitsResponse;", "getReviewTraits", "isVerifiedPurchase", "shouldRemoveLike", "addDislike", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldRemoveDislike", "addLike", "removeDislike", "removeLike", "Lcom/ovolab/asw/consumer2/network/model/product/GiftWrapOptions;", "getGiftWrapOptions", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceResource;", "getModiFace", "Lcom/ovolab/asw/consumer2/network/services/ProductService;", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductController {
    public static final String X_TOTAL_COUNT_HEADER = "X-Total-Count";
    private final ProductService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController", f = "ProductController.kt", l = {416, 422}, m = "addDislike")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProductController.this.addDislike(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$2", f = "ProductController.kt", l = {422}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $reviewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reviewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new AnonymousClass2(this.$reviewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$reviewId;
            this.label = 1;
            Object objAddDislike = productService.addDislike(str, this);
            return objAddDislike == objF ? objF : objAddDislike;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController", f = "ProductController.kt", l = {433, 439}, m = "addLike")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C17001 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17001(Continuation<? super C17001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProductController.this.addLike(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$2", f = "ProductController.kt", l = {439}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17012 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $reviewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17012(String str, Continuation<? super C17012> continuation) {
            super(1, continuation);
            this.$reviewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17012(this.$reviewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$reviewId;
            this.label = 1;
            Object objAddLike = productService.addLike(str, this);
            return objAddLike == objF ? objF : objAddLike;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17012) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$addProductReview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$addProductReview$2", f = "ProductController.kt", l = {272}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ljava/lang/Void;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17022 extends m implements l<Continuation<? super y<Void>>, Object> {
        final /* synthetic */ Map<String, Object> $fieldsBody;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17022(String str, Map<String, ? extends Object> map, Continuation<? super C17022> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$fieldsBody = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17022(this.$productCode, this.$fieldsBody, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            Map<String, Object> map = this.$fieldsBody;
            this.label = 1;
            Object objAddProductReview = productService.addProductReview(str, map, this);
            return objAddProductReview == objF ? objF : objAddProductReview;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Void>> continuation) {
            return ((C17022) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getGiftWrapOptions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getGiftWrapOptions$2", f = "ProductController.kt", l = {460}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/GiftWrapOptions;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17032 extends m implements l<Continuation<? super y<GiftWrapOptions>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17032(String str, Continuation<? super C17032> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17032(this.$productCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            FieldsRequested fieldsRequested = FieldsRequested.FULL;
            this.label = 1;
            Object giftWrapOptions = productService.getGiftWrapOptions(str, fieldsRequested, this);
            return giftWrapOptions == objF ? objF : giftWrapOptions;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<GiftWrapOptions>> continuation) {
            return ((C17032) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getModiFace$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getModiFace$2", f = "ProductController.kt", l = {468}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceResource;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17042 extends m implements l<Continuation<? super y<ModiFaceResource>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17042(String str, Continuation<? super C17042> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17042(this.$productCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object modiFace = productService.getModiFace(str, this);
            return modiFace == objF ? objF : modiFace;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ModiFaceResource>> continuation) {
            return ((C17042) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getPaginatedReviews$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getPaginatedReviews$2", f = "ProductController.kt", l = {41}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductReviewsSearchResult;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17052 extends m implements l<Continuation<? super y<ProductReviewsSearchResult>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ boolean $needsTotal;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17052(String str, FieldsRequested fieldsRequested, String str2, boolean z11, Integer num, Integer num2, String str3, Continuation<? super C17052> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$fields = fieldsRequested;
            this.$query = str2;
            this.$needsTotal = z11;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17052(this.$productCode, this.$fields, this.$query, this.$needsTotal, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            FieldsRequested fieldsRequested = this.$fields;
            String str2 = this.$query;
            Boolean boolA = kotlin.coroutines.jvm.internal.b.a(this.$needsTotal);
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$sort;
            this.label = 1;
            Object paginatedReviews = productService.getPaginatedReviews(str, fieldsRequested, str2, boolA, num, num2, str3, this);
            return paginatedReviews == objF ? objF : paginatedReviews;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductReviewsSearchResult>> continuation) {
            return ((C17052) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductByReference$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductByReference$2", f = "ProductController.kt", l = {239}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17062 extends m implements l<Continuation<? super y<ProductsReference>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17062(String str, FieldsRequested fieldsRequested, Continuation<? super C17062> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17062(this.$productCode, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productsByReference$default = ProductService.DefaultImpls.getProductsByReference$default(productService, str, null, fieldsRequested, this, 2, null);
            return productsByReference$default == objF ? objF : productsByReference$default;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductsReference>> continuation) {
            return ((C17062) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetail$2", f = "ProductController.kt", l = {221}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17072 extends m implements l<Continuation<? super y<Product>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17072(String str, FieldsRequested fieldsRequested, Continuation<? super C17072> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17072(this.$productCode, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productDetail = productService.getProductDetail(str, fieldsRequested, this);
            return productDetail == objF ? objF : productDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Product>> continuation) {
            return ((C17072) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetail$4, reason: invalid class name */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetail$4", f = "ProductController.kt", l = {230}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<Product>>, Object> {
        final /* synthetic */ String $fields;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, String str2, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$fields = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new AnonymousClass4(this.$productCode, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            String str2 = this.$fields;
            this.label = 1;
            Object productDetail = productService.getProductDetail(str, str2, this);
            return productDetail == objF ? objF : productDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Product>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetailForEan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductDetailForEan$2", f = "ProductController.kt", l = {284}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17082 extends m implements l<Continuation<? super y<Product>>, Object> {
        final /* synthetic */ String $eanCode;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17082(String str, FieldsRequested fieldsRequested, Continuation<? super C17082> continuation) {
            super(1, continuation);
            this.$eanCode = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17082(this.$eanCode, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$eanCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productDetailForEan = productService.getProductDetailForEan(str, fieldsRequested, this);
            return productDetailForEan == objF ? objF : productDetailForEan;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Product>> continuation) {
            return ((C17082) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockByStore$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockByStore$2", f = "ProductController.kt", l = {343}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockLevel;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17092 extends m implements l<Continuation<? super y<StoreStockLevel>>, Object> {
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $storeName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17092(String str, String str2, Continuation<? super C17092> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$storeName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17092(this.$productCode, this.$storeName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            String str2 = this.$storeName;
            this.label = 1;
            Object productStocksByStore = productService.getProductStocksByStore(str, str2, this);
            return productStocksByStore == objF ? objF : productStocksByStore;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockLevel>> continuation) {
            return ((C17092) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockStores$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockStores$2", f = "ProductController.kt", l = {299}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17102 extends m implements l<Continuation<? super y<StoreStockFinder>>, Object> {
        final /* synthetic */ String $country;
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $filter;
        final /* synthetic */ Boolean $isOnlyExpress;
        final /* synthetic */ String $location;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17102(String str, String str2, String str3, FieldsRequested fieldsRequested, int i11, int i12, Boolean bool, String str4, Continuation<? super C17102> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$location = str2;
            this.$filter = str3;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$isOnlyExpress = bool;
            this.$country = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17102(this.$productCode, this.$location, this.$filter, this.$fields, this.$currentPage, this.$pageSize, this.$isOnlyExpress, this.$country, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            String str2 = this.$location;
            String str3 = this.$filter;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            Boolean bool = this.$isOnlyExpress;
            String str4 = this.$country;
            this.label = 1;
            Object productStockStores = productService.getProductStockStores(str, str2, str3, fieldsRequested, numD, numD2, bool, str4, this);
            return productStockStores == objF ? objF : productStockStores;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockFinder>> continuation) {
            return ((C17102) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockStores$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductStockStores$4", f = "ProductController.kt", l = {324}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17114 extends m implements l<Continuation<? super y<StoreStockFinder>>, Object> {
        final /* synthetic */ String $country;
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $filter;
        final /* synthetic */ Boolean $isOnlyExpress;
        final /* synthetic */ double $latitude;
        final /* synthetic */ double $longitude;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17114(String str, double d11, double d12, FieldsRequested fieldsRequested, String str2, int i11, int i12, Boolean bool, String str3, Continuation<? super C17114> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$latitude = d11;
            this.$longitude = d12;
            this.$fields = fieldsRequested;
            this.$filter = str2;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$isOnlyExpress = bool;
            this.$country = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17114(this.$productCode, this.$latitude, this.$longitude, this.$fields, this.$filter, this.$currentPage, this.$pageSize, this.$isOnlyExpress, this.$country, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            double d11 = this.$latitude;
            double d12 = this.$longitude;
            FieldsRequested fieldsRequested = this.$fields;
            String str2 = this.$filter;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            Boolean bool = this.$isOnlyExpress;
            String str3 = this.$country;
            this.label = 1;
            Object productStockStores = productService.getProductStockStores(str, d11, d12, fieldsRequested, str2, numD, numD2, bool, str3, this);
            return productStockStores == objF ? objF : productStockStores;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockFinder>> continuation) {
            return ((C17114) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductsDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductsDetail$2", f = "ProductController.kt", l = {248}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lgk0/y;", "", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17122 extends m implements l<Continuation<? super y<Map<String, ? extends Product>>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ List<String> $productCodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17122(List<String> list, FieldsRequested fieldsRequested, Continuation<? super C17122> continuation) {
            super(1, continuation);
            this.$productCodes = list;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17122(this.$productCodes, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<Map<String, ? extends Product>>> continuation) {
            return invoke2((Continuation<? super y<Map<String, Product>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String strC0 = u.C0(this.$productCodes, ",", null, null, 0, null, null, 62, null);
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productsDetail = productService.getProductsDetail(strC0, fieldsRequested, this);
            return productsDetail == objF ? objF : productsDetail;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<Map<String, Product>>> continuation) {
            return ((C17122) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductsDetail$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getProductsDetail$4", f = "ProductController.kt", l = {260}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lgk0/y;", "", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17134 extends m implements l<Continuation<? super y<Map<String, ? extends Product>>>, Object> {
        final /* synthetic */ String $fields;
        final /* synthetic */ List<String> $productCodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17134(List<String> list, String str, Continuation<? super C17134> continuation) {
            super(1, continuation);
            this.$productCodes = list;
            this.$fields = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17134(this.$productCodes, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<Map<String, ? extends Product>>> continuation) {
            return invoke2((Continuation<? super y<Map<String, Product>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String strC0 = u.C0(this.$productCodes, ",", null, null, 0, null, null, 62, null);
            String str = this.$fields;
            this.label = 1;
            Object productsDetail = productService.getProductsDetail(strC0, str, this);
            return productsDetail == objF ? objF : productsDetail;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<Map<String, Product>>> continuation) {
            return ((C17134) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getPurchasedProducts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getPurchasedProducts$2", f = "ProductController.kt", l = {358}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductsPurchased;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17142 extends m implements l<Continuation<? super y<ProductsPurchased>>, Object> {
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $sort;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17142(String str, int i11, FieldsRequested fieldsRequested, int i12, String str2, Continuation<? super C17142> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$currentPage = i11;
            this.$fields = fieldsRequested;
            this.$pageSize = i12;
            this.$sort = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17142(this.$userId, this.$currentPage, this.$fields, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$userId;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            String str2 = this.$sort;
            this.label = 1;
            Object purchasedProducts = productService.getPurchasedProducts(str, numD, fieldsRequested, numD2, str2, this);
            return purchasedProducts == objF ? objF : purchasedProducts;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductsPurchased>> continuation) {
            return ((C17142) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$getReviewTraits$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$getReviewTraits$2", f = "ProductController.kt", l = {401}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ReviewTraitsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17152 extends m implements l<Continuation<? super y<ReviewTraitsResponse>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17152(String str, Continuation<? super C17152> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17152(this.$productCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object reviewTraits = productService.getReviewTraits(str, this);
            return reviewTraits == objF ? objF : reviewTraits;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ReviewTraitsResponse>> continuation) {
            return ((C17152) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$isVerifiedPurchase$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$isVerifiedPurchase$2", f = "ProductController.kt", l = {407}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17162 extends m implements l<Continuation<? super y<Boolean>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17162(String str, Continuation<? super C17162> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17162(this.$productCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object objIsVerifiedPurchase = productService.isVerifiedPurchase(str, this);
            return objIsVerifiedPurchase == objF ? objF : objIsVerifiedPurchase;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Boolean>> continuation) {
            return ((C17162) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$postNewReview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$postNewReview$2", f = "ProductController.kt", l = {395}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Review;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17172 extends m implements l<Continuation<? super y<Review>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<l30.y<x, Uri, String>> $medias;
        final /* synthetic */ String $mediasDataPartName;
        final /* synthetic */ String $productCode;
        final /* synthetic */ Map<String, Object> $reviewFields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17172(String str, Map<String, ? extends Object> map, List<? extends l30.y<x, ? extends Uri, String>> list, String str2, Context context, Continuation<? super C17172> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$reviewFields = map;
            this.$medias = list;
            this.$mediasDataPartName = str2;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17172(this.$productCode, this.$reviewFields, this.$medias, this.$mediasDataPartName, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            y.a aVarF = new y.a(null, 1, null).f(ve0.y.f80907k);
            Map<String, Object> map = this.$reviewFields;
            List<l30.y<x, Uri, String>> list = this.$medias;
            String str = this.$mediasDataPartName;
            Context context = this.$context;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                aVarF.a(entry.getKey(), entry.getValue().toString());
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                l30.y yVar = (l30.y) it.next();
                String str2 = (String) yVar.f();
                x xVar = (x) yVar.d();
                ContentResolver contentResolver = context.getContentResolver();
                s.h(contentResolver, "getContentResolver(...)");
                aVarF.b(str, str2, new InputStreamRequestBody(xVar, contentResolver, (Uri) yVar.e()));
            }
            ve0.y yVarE = aVarF.e();
            ProductService productService = ProductController.this.service;
            String str3 = this.$productCode;
            this.label = 1;
            Object objPostNewReview = productService.postNewReview(str3, yVarE, this);
            return objPostNewReview == objF ? objF : objPostNewReview;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<Review>> continuation) {
            return ((C17172) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$removeDislike$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$removeDislike$2", f = "ProductController.kt", l = {447}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17182 extends m implements l<Continuation<? super gk0.y<j0>>, Object> {
        final /* synthetic */ String $reviewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17182(String str, Continuation<? super C17182> continuation) {
            super(1, continuation);
            this.$reviewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17182(this.$reviewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$reviewId;
            this.label = 1;
            Object objRemoveDislike = productService.removeDislike(str, this);
            return objRemoveDislike == objF ? objF : objRemoveDislike;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<j0>> continuation) {
            return ((C17182) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$removeLike$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$removeLike$2", f = "ProductController.kt", l = {453}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17192 extends m implements l<Continuation<? super gk0.y<j0>>, Object> {
        final /* synthetic */ String $reviewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17192(String str, Continuation<? super C17192> continuation) {
            super(1, continuation);
            this.$reviewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17192(this.$reviewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$reviewId;
            this.label = 1;
            Object objRemoveLike = productService.removeLike(str, this);
            return objRemoveLike == objF ? objF : objRemoveLike;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<j0>> continuation) {
            return ((C17192) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$reportReview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$reportReview$2", f = "ProductController.kt", l = {370}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17202 extends m implements l<Continuation<? super gk0.y<j0>>, Object> {
        final /* synthetic */ String $reviewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17202(String str, Continuation<? super C17202> continuation) {
            super(1, continuation);
            this.$reviewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17202(this.$reviewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$reviewId;
            this.label = 1;
            Object objReportReview = productService.reportReview(str, this);
            return objReportReview == objF ? objF : objReportReview;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<j0>> continuation) {
            return ((C17202) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$search$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$search$2", f = "ProductController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17212 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ String $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        final /* synthetic */ String $storeCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17212(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Continuation<? super C17212> continuation) {
            super(1, continuation);
            this.$categoryCode = str;
            this.$fields = str2;
            this.$query = str3;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str4;
            this.$storeCode = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17212(this.$categoryCode, this.$fields, this.$query, this.$currentPage, this.$pageSize, this.$sort, this.$storeCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$categoryCode;
            String str2 = this.$fields;
            String str3 = this.$query;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str4 = this.$sort;
            String str5 = this.$storeCode;
            this.label = 1;
            Object objSearch = productService.search(str, str2, str3, num, num2, str4, str5, this);
            return objSearch == objF ? objF : objSearch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17212) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$search$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$search$4", f = "ProductController.kt", l = {R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17224 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        final /* synthetic */ String $storeCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17224(String str, FieldsRequested fieldsRequested, String str2, Integer num, Integer num2, String str3, String str4, Continuation<? super C17224> continuation) {
            super(1, continuation);
            this.$categoryCode = str;
            this.$fields = fieldsRequested;
            this.$query = str2;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str3;
            this.$storeCode = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17224(this.$categoryCode, this.$fields, this.$query, this.$currentPage, this.$pageSize, this.$sort, this.$storeCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$categoryCode;
            FieldsRequested fieldsRequested = this.$fields;
            String str2 = this.$query;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$sort;
            String str4 = this.$storeCode;
            this.label = 1;
            Object objSearch = productService.search(str, fieldsRequested, str2, num, num2, str3, str4, this);
            return objSearch == objF ? objF : objSearch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17224) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchAutocomplete$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchAutocomplete$2", f = "ProductController.kt", l = {R.styleable.AppCompatTheme_colorPrimaryDark}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Autocomplete;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17232 extends m implements l<Continuation<? super gk0.y<Autocomplete>>, Object> {
        final /* synthetic */ String $config;
        final /* synthetic */ String $term;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17232(String str, String str2, Continuation<? super C17232> continuation) {
            super(1, continuation);
            this.$term = str;
            this.$config = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17232(this.$term, this.$config, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$term;
            String str2 = this.$config;
            this.label = 1;
            Object objSearchAutocomplete = productService.searchAutocomplete(str, str2, this);
            return objSearchAutocomplete == objF ? objF : objSearchAutocomplete;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<Autocomplete>> continuation) {
            return ((C17232) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchPopularTerms$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchPopularTerms$2", f = "ProductController.kt", l = {212}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/PopularSearchTerm;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17242 extends m implements l<Continuation<? super gk0.y<List<? extends PopularSearchTerm>>>, Object> {
        final /* synthetic */ int $maxResults;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17242(int i11, Continuation<? super C17242> continuation) {
            super(1, continuation);
            this.$maxResults = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17242(this.$maxResults, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super gk0.y<List<? extends PopularSearchTerm>>> continuation) {
            return invoke2((Continuation<? super gk0.y<List<PopularSearchTerm>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            int i12 = this.$maxResults;
            this.label = 1;
            Object popularTerms = productService.getPopularTerms(i12, this);
            return popularTerms == objF ? objF : popularTerms;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super gk0.y<List<PopularSearchTerm>>> continuation) {
            return ((C17242) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProducts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProducts$2", f = "ProductController.kt", l = {133}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17252 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17252(String str, FieldsRequested fieldsRequested, Integer num, Integer num2, String str2, Continuation<? super C17252> continuation) {
            super(1, continuation);
            this.$query = str;
            this.$fields = fieldsRequested;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17252(this.$query, this.$fields, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$query;
            FieldsRequested fieldsRequested = this.$fields;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str2 = this.$sort;
            this.label = 1;
            Object objSearchProducts = productService.searchProducts(str, fieldsRequested, num, num2, str2, this);
            return objSearchProducts == objF ? objF : objSearchProducts;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17252) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProducts$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProducts$4", f = "ProductController.kt", l = {152}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17264 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ String $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17264(String str, String str2, Integer num, Integer num2, String str3, Continuation<? super C17264> continuation) {
            super(1, continuation);
            this.$query = str;
            this.$fields = str2;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17264(this.$query, this.$fields, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$query;
            String str2 = this.$fields;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$sort;
            this.label = 1;
            Object objSearchProducts = productService.searchProducts(str, str2, num, num2, str3, this);
            return objSearchProducts == objF ? objF : objSearchProducts;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17264) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsByCategory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsByCategory$2", f = "ProductController.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17272 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17272(String str, FieldsRequested fieldsRequested, String str2, Integer num, Integer num2, String str3, Continuation<? super C17272> continuation) {
            super(1, continuation);
            this.$categoryCode = str;
            this.$fields = fieldsRequested;
            this.$query = str2;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17272(this.$categoryCode, this.$fields, this.$query, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$categoryCode;
            FieldsRequested fieldsRequested = this.$fields;
            String str2 = this.$query;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$sort;
            this.label = 1;
            Object objSearchProductsByCategory = productService.searchProductsByCategory(str, fieldsRequested, str2, num, num2, str3, this);
            return objSearchProductsByCategory == objF ? objF : objSearchProductsByCategory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17272) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsForBrand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsForBrand$2", f = "ProductController.kt", l = {175}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17282 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ String $brandKey;
        final /* synthetic */ String $brandValue;
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;
        final /* synthetic */ ProductController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17282(String str, String str2, String str3, ProductController productController, FieldsRequested fieldsRequested, int i11, int i12, String str4, Continuation<? super C17282> continuation) {
            super(1, continuation);
            this.$query = str;
            this.$brandKey = str2;
            this.$brandValue = str3;
            this.this$0 = productController;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17282(this.$query, this.$brandKey, this.$brandValue, this.this$0, this.$fields, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            String str = this.$query + "::" + this.$brandKey + ':' + this.$brandValue;
            ProductService productService = this.this$0.service;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            String str2 = this.$sort;
            this.label = 1;
            Object objSearchProducts = productService.searchProducts(str, fieldsRequested, numD, numD2, str2, this);
            return objSearchProducts == objF ? objF : objSearchProducts;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17282) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsForCategory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchProductsForCategory$2", f = "ProductController.kt", l = {198}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17292 extends m implements l<Continuation<? super gk0.y<ProductSearch>>, Object> {
        final /* synthetic */ String $categoryKey;
        final /* synthetic */ String $categoryValue;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;
        final /* synthetic */ ProductController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17292(String str, String str2, String str3, ProductController productController, FieldsRequested fieldsRequested, Integer num, Integer num2, String str4, Continuation<? super C17292> continuation) {
            super(1, continuation);
            this.$query = str;
            this.$categoryKey = str2;
            this.$categoryValue = str3;
            this.this$0 = productController;
            this.$fields = fieldsRequested;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17292(this.$query, this.$categoryKey, this.$categoryValue, this.this$0, this.$fields, this.$currentPage, this.$pageSize, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            String str = this.$query + "::" + this.$categoryKey + ':' + this.$categoryValue;
            ProductService productService = this.this$0.service;
            FieldsRequested fieldsRequested = this.$fields;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str2 = this.$sort;
            this.label = 1;
            Object objSearchProducts = productService.searchProducts(str, fieldsRequested, num, num2, str2, this);
            return objSearchProducts == objF ? objF : objSearchProducts;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<ProductSearch>> continuation) {
            return ((C17292) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductController$searchSuggestions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductController$searchSuggestions$2", f = "ProductController.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/Suggestions;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17302 extends m implements l<Continuation<? super gk0.y<Suggestions>>, Object> {
        final /* synthetic */ String $term;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17302(String str, Continuation<? super C17302> continuation) {
            super(1, continuation);
            this.$term = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductController.this.new C17302(this.$term, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            ProductService productService = ProductController.this.service;
            String str = this.$term;
            this.label = 1;
            Object productsSuggestions = productService.getProductsSuggestions(str, this);
            return productsSuggestions == objF ? objF : productsSuggestions;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super gk0.y<Suggestions>> continuation) {
            return ((C17302) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ProductController(ProductService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object addDislike$default(ProductController productController, String str, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return productController.addDislike(str, z11, continuation);
    }

    public static /* synthetic */ Object addLike$default(ProductController productController, String str, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return productController.addLike(str, z11, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getPaginatedReviews$default(ProductController productController, String str, FieldsRequested fieldsRequested, String str2, boolean z11, Integer num, Integer num2, String str3, Continuation continuation, int i11, Object obj) {
        String str4;
        ProductController productController2;
        String str5;
        Continuation continuation2;
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        String str6 = (i11 & 4) != 0 ? null : str2;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i11 & 16) != 0) {
            num = 0;
        }
        Integer num3 = num;
        Integer num4 = (i11 & 32) != 0 ? 5 : num2;
        if ((i11 & 64) != 0) {
            str4 = null;
            str5 = str;
            continuation2 = continuation;
            productController2 = productController;
        } else {
            str4 = str3;
            productController2 = productController;
            str5 = str;
            continuation2 = continuation;
        }
        return productController2.getPaginatedReviews(str5, fieldsRequested2, str6, z12, num3, num4, str4, continuation2);
    }

    public static /* synthetic */ Object getProductByReference$default(ProductController productController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return productController.getProductByReference(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getProductDetail$default(ProductController productController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.VARIANT_MATRIX;
        }
        return productController.getProductDetail(str, fieldsRequested, (Continuation<? super ResponseApi<Product, gk0.y<Product>>>) continuation);
    }

    public static /* synthetic */ Object getProductDetailForEan$default(ProductController productController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.VARIANT_MATRIX;
        }
        return productController.getProductDetailForEan(str, fieldsRequested, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getProductStockStores$default(ProductController productController, String str, String str2, FieldsRequested fieldsRequested, int i11, int i12, Boolean bool, String str3, String str4, Continuation continuation, int i13, Object obj) {
        String str5;
        ProductController productController2;
        String str6;
        String str7;
        Continuation continuation2;
        if ((i13 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        int i14 = (i13 & 8) != 0 ? 0 : i11;
        int i15 = (i13 & 16) != 0 ? 20 : i12;
        Boolean bool2 = (i13 & 32) != 0 ? null : bool;
        String str8 = (i13 & 64) != 0 ? null : str3;
        if ((i13 & 128) != 0) {
            str5 = null;
            productController2 = productController;
            str7 = str2;
            continuation2 = continuation;
            str6 = str;
        } else {
            str5 = str4;
            productController2 = productController;
            str6 = str;
            str7 = str2;
            continuation2 = continuation;
        }
        return productController2.getProductStockStores(str6, str7, fieldsRequested2, i14, i15, bool2, str8, str5, continuation2);
    }

    public static /* synthetic */ Object getProductsDetail$default(ProductController productController, List list, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.VARIANT_MATRIX;
        }
        return productController.getProductsDetail((List<String>) list, fieldsRequested, (Continuation<? super ResponseApi<Map<String, Product>, gk0.y<Map<String, Product>>>>) continuation);
    }

    public static /* synthetic */ Object getPurchasedProducts$default(ProductController productController, String str, int i11, FieldsRequested fieldsRequested, int i12, String str2, Continuation continuation, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        if ((i13 & 8) != 0) {
            i12 = 20;
        }
        return productController.getPurchasedProducts(str, i14, fieldsRequested2, i12, str2, continuation);
    }

    public static /* synthetic */ Object search$default(ProductController productController, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "BASIC";
        }
        return productController.search(str, str2, str3, num, num2, str4, (i11 & 64) != 0 ? null : str5, (Continuation<? super ResponseApi<? extends ProductSearch, ? extends gk0.y<? extends ProductSearch>>>) continuation);
    }

    public static /* synthetic */ Object searchPopularTerms$default(ProductController productController, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 5;
        }
        return productController.searchPopularTerms(i11, continuation);
    }

    public static /* synthetic */ Object searchProducts$default(ProductController productController, String str, FieldsRequested fieldsRequested, Integer num, Integer num2, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 4) != 0) {
            num = 0;
        }
        if ((i11 & 8) != 0) {
            num2 = 20;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        String str3 = str2;
        return productController.searchProducts(str, fieldsRequested, num, num2, str3, (Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>>) continuation);
    }

    public static /* synthetic */ Object searchProductsByCategory$default(ProductController productController, String str, String str2, FieldsRequested fieldsRequested, Integer num, Integer num2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 8) != 0) {
            num = 0;
        }
        if ((i11 & 16) != 0) {
            num2 = 20;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        return productController.searchProductsByCategory(str, str2, fieldsRequested, num, num2, str3, continuation);
    }

    public static /* synthetic */ Object searchProductsForBrand$default(ProductController productController, String str, String str2, String str3, FieldsRequested fieldsRequested, int i11, int i12, String str4, Continuation continuation, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = "";
        }
        if ((i13 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i13 & 16) != 0) {
            i11 = 0;
        }
        if ((i13 & 32) != 0) {
            i12 = 20;
        }
        if ((i13 & 64) != 0) {
            str4 = null;
        }
        int i14 = i12;
        return productController.searchProductsForBrand(str, str2, str3, fieldsRequested, i11, i14, str4, continuation);
    }

    public static /* synthetic */ Object searchProductsForCategory$default(ProductController productController, String str, String str2, String str3, FieldsRequested fieldsRequested, Integer num, Integer num2, String str4, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            num = 0;
        }
        if ((i11 & 32) != 0) {
            num2 = 20;
        }
        if ((i11 & 64) != 0) {
            str4 = null;
        }
        Integer num3 = num2;
        return productController.searchProductsForCategory(str, str2, str3, fieldsRequested, num, num3, str4, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addDislike(java.lang.String r7, boolean r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ovolab.asw.consumer2.network.network.controller.ProductController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.ProductController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r9)
            return r9
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.ProductController r8 = (com.ovolab.asw.consumer2.network.network.controller.ProductController) r8
            l30.v.b(r9)
            goto L59
        L41:
            l30.v.b(r9)
            if (r8 == 0) goto L5c
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$removeLikeResponse$1 r8 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$removeLikeResponse$1
            r8.<init>(r6, r7, r5)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r8, r0)
            if (r9 != r1) goto L58
            goto L79
        L58:
            r8 = r6
        L59:
            com.ovolab.asw.consumer2.network.network.ResponseApi r9 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r9
            goto L5e
        L5c:
            r8 = r6
            r9 = r5
        L5e:
            if (r9 == 0) goto L68
            boolean r2 = r9.isSuccessful()
            if (r2 == 0) goto L67
            goto L68
        L67:
            return r9
        L68:
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$2 r9 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addDislike$2
            r9.<init>(r7, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r9, r0)
            if (r7 != r1) goto L7a
        L79:
            return r1
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.ProductController.addDislike(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addLike(java.lang.String r7, boolean r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r9) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ovolab.asw.consumer2.network.network.controller.ProductController.C17001
            if (r0 == 0) goto L13
            r0 = r9
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.ProductController.C17001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            l30.v.b(r9)
            return r9
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.ProductController r8 = (com.ovolab.asw.consumer2.network.network.controller.ProductController) r8
            l30.v.b(r9)
            goto L59
        L41:
            l30.v.b(r9)
            if (r8 == 0) goto L5c
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$removeDislikeResponse$1 r8 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$removeDislikeResponse$1
            r8.<init>(r6, r7, r5)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r8, r0)
            if (r9 != r1) goto L58
            goto L79
        L58:
            r8 = r6
        L59:
            com.ovolab.asw.consumer2.network.network.ResponseApi r9 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r9
            goto L5e
        L5c:
            r8 = r6
            r9 = r5
        L5e:
            if (r9 == 0) goto L68
            boolean r2 = r9.isSuccessful()
            if (r2 == 0) goto L67
            goto L68
        L67:
            return r9
        L68:
            com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$2 r9 = new com.ovolab.asw.consumer2.network.network.controller.ProductController$addLike$2
            r9.<init>(r7, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r9, r0)
            if (r7 != r1) goto L7a
        L79:
            return r1
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.ProductController.addLike(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object addProductReview(String str, Map<String, ? extends Object> map, Continuation<? super ResponseApi<Void, gk0.y<Void>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17022(str, map, null), continuation);
    }

    public final Object getGiftWrapOptions(String str, Continuation<? super ResponseApi<? extends GiftWrapOptions, ? extends gk0.y<? extends GiftWrapOptions>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17032(str, null), continuation);
    }

    public final Object getModiFace(String str, Continuation<? super ResponseApi<ModiFaceResource, gk0.y<ModiFaceResource>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17042(str, null), continuation);
    }

    public final Object getPaginatedReviews(String str, FieldsRequested fieldsRequested, String str2, boolean z11, Integer num, Integer num2, String str3, Continuation<? super ResponseApi<ProductReviewsSearchResult, gk0.y<ProductReviewsSearchResult>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17052(str, fieldsRequested, str2, z11, num, num2, str3, null), continuation);
    }

    public final Object getProductByReference(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<ProductsReference, gk0.y<ProductsReference>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17062(str, fieldsRequested, null), continuation);
    }

    public final Object getProductDetail(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Product, gk0.y<Product>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17072(str, fieldsRequested, null), continuation);
    }

    public final Object getProductDetailForEan(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Product, gk0.y<Product>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17082(str, fieldsRequested, null), continuation);
    }

    public final Object getProductStockByStore(String str, String str2, Continuation<? super ResponseApi<StoreStockLevel, gk0.y<StoreStockLevel>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17092(str, str2, null), continuation);
    }

    public final Object getProductStockStores(String str, String str2, FieldsRequested fieldsRequested, int i11, int i12, Boolean bool, String str3, String str4, Continuation<? super ResponseApi<StoreStockFinder, gk0.y<StoreStockFinder>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17102(str, str2, str4, fieldsRequested, i11, i12, bool, str3, null), continuation);
    }

    public final Object getProductsDetail(List<String> list, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Map<String, Product>, gk0.y<Map<String, Product>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17122(list, fieldsRequested, null), continuation);
    }

    public final Object getPurchasedProducts(String str, int i11, FieldsRequested fieldsRequested, int i12, String str2, Continuation<? super ResponseApi<? extends ProductsPurchased, ? extends gk0.y<? extends ProductsPurchased>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17142(str, i11, fieldsRequested, i12, str2, null), continuation);
    }

    public final Object getReviewTraits(String str, Continuation<? super ResponseApi<ReviewTraitsResponse, gk0.y<ReviewTraitsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17152(str, null), continuation);
    }

    public final Object isVerifiedPurchase(String str, Continuation<? super ResponseApi<Boolean, gk0.y<Boolean>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17162(str, null), continuation);
    }

    public final Object postNewReview(String str, Context context, Map<String, ? extends Object> map, String str2, List<? extends l30.y<x, ? extends Uri, String>> list, Continuation<? super ResponseApi<Review, gk0.y<Review>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17172(str, map, list, str2, context, null), continuation);
    }

    public final Object removeDislike(String str, Continuation<? super ResponseApi<j0, gk0.y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17182(str, null), continuation);
    }

    public final Object removeLike(String str, Continuation<? super ResponseApi<j0, gk0.y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17192(str, null), continuation);
    }

    public final Object reportReview(String str, Continuation<? super ResponseApi<j0, gk0.y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17202(str, null), continuation);
    }

    public final Object search(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Continuation<? super ResponseApi<? extends ProductSearch, ? extends gk0.y<? extends ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17212(str, str2, str3, num, num2, str4, str5, null), continuation);
    }

    public final Object searchAutocomplete(String str, String str2, Continuation<? super ResponseApi<Autocomplete, gk0.y<Autocomplete>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17232(str, str2, null), continuation);
    }

    public final Object searchPopularTerms(int i11, Continuation<? super ResponseApi<? extends List<PopularSearchTerm>, ? extends gk0.y<? extends List<PopularSearchTerm>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17242(i11, null), continuation);
    }

    @e
    public final Object searchProducts(String str, FieldsRequested fieldsRequested, Integer num, Integer num2, String str2, Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17252(str, fieldsRequested, num, num2, str2, null), continuation);
    }

    @e
    public final Object searchProductsByCategory(String str, String str2, FieldsRequested fieldsRequested, Integer num, Integer num2, String str3, Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17272(str, fieldsRequested, str2, num, num2, str3, null), continuation);
    }

    @e
    public final Object searchProductsForBrand(String str, String str2, String str3, FieldsRequested fieldsRequested, int i11, int i12, String str4, Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17282(str, str2, str3, this, fieldsRequested, i11, i12, str4, null), continuation);
    }

    @e
    public final Object searchProductsForCategory(String str, String str2, String str3, FieldsRequested fieldsRequested, Integer num, Integer num2, String str4, Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17292(str, str2, str3, this, fieldsRequested, num, num2, str4, null), continuation);
    }

    public final Object searchSuggestions(String str, Continuation<? super ResponseApi<Suggestions, gk0.y<Suggestions>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17302(str, null), continuation);
    }

    public final Object getProductDetail(String str, String str2, Continuation<? super ResponseApi<Product, gk0.y<Product>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, str2, null), continuation);
    }

    public final Object getProductStockStores(String str, double d11, double d12, FieldsRequested fieldsRequested, int i11, int i12, Boolean bool, String str2, String str3, Continuation<? super ResponseApi<StoreStockFinder, gk0.y<StoreStockFinder>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17114(str, d11, d12, fieldsRequested, str3, i11, i12, bool, str2, null), continuation);
    }

    public final Object getProductsDetail(List<String> list, String str, Continuation<? super ResponseApi<Map<String, Product>, gk0.y<Map<String, Product>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17134(list, str, null), continuation);
    }

    public final Object search(String str, FieldsRequested fieldsRequested, String str2, Integer num, Integer num2, String str3, String str4, Continuation<? super ResponseApi<? extends ProductSearch, ? extends gk0.y<? extends ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17224(str, fieldsRequested, str2, num, num2, str3, str4, null), continuation);
    }

    @e
    public final Object searchProducts(String str, String str2, Integer num, Integer num2, String str3, Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17264(str, str2, num, num2, str3, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getProductStockStores$default(ProductController productController, String str, double d11, double d12, FieldsRequested fieldsRequested, int i11, int i12, Boolean bool, String str2, String str3, Continuation continuation, int i13, Object obj) {
        String str4;
        ProductController productController2;
        String str5;
        double d13;
        double d14;
        Continuation continuation2;
        FieldsRequested fieldsRequested2 = (i13 & 8) != 0 ? FieldsRequested.DEFAULT : fieldsRequested;
        int i14 = (i13 & 16) != 0 ? 0 : i11;
        int i15 = (i13 & 32) != 0 ? 20 : i12;
        Boolean bool2 = (i13 & 64) != 0 ? null : bool;
        String str6 = (i13 & 128) != 0 ? null : str2;
        if ((i13 & 256) != 0) {
            str4 = null;
            str5 = str;
            d13 = d11;
            d14 = d12;
            continuation2 = continuation;
            productController2 = productController;
        } else {
            str4 = str3;
            productController2 = productController;
            str5 = str;
            d13 = d11;
            d14 = d12;
            continuation2 = continuation;
        }
        return productController2.getProductStockStores(str5, d13, d14, fieldsRequested2, i14, i15, bool2, str6, str4, continuation2);
    }

    public static /* synthetic */ Object searchProducts$default(ProductController productController, String str, String str2, Integer num, Integer num2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 4) != 0) {
            num = 0;
        }
        if ((i11 & 8) != 0) {
            num2 = 20;
        }
        if ((i11 & 16) != 0) {
            str3 = null;
        }
        return productController.searchProducts(str, str2, num, num2, str3, (Continuation<? super ResponseApi<ProductSearch, gk0.y<ProductSearch>>>) continuation);
    }
}

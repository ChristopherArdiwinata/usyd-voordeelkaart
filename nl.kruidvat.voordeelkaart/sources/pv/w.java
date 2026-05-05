package pv;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.g0;
import com.google.protobuf.d1;
import com.google.protobuf.s1;
import cx.a;
import cx.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.t0;
import l30.j0;
import vv.a0;

/* JADX INFO: compiled from: Values.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b!\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002«\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\rJ!\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020$2\u0006\u0010\n\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020'2\u0006\u0010\n\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020*2\u0006\u0010\n\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020*2\u0006\u0010\n\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b.\u0010/J#\u00104\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u00105J#\u00107\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u00109\u001a\u00020$H\u0002¢\u0006\u0004\b:\u0010;J#\u0010<\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u00105J#\u0010>\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u0010=\u001a\u00020*H\u0002¢\u0006\u0004\b>\u0010?J#\u0010A\u001a\u0002032\n\u00102\u001a\u000600j\u0002`12\u0006\u0010@\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bE\u0010DJ\u0019\u0010F\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bF\u0010DJ\u0019\u0010G\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bG\u0010DJ\u0019\u0010H\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bH\u0010DJ\u0019\u0010I\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bI\u0010DJ\u0019\u0010J\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bJ\u0010DJ\u0019\u0010K\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bK\u0010DJ\u001f\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bR\u0010DJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bS\u0010DJ\u0017\u0010U\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020TH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020YH\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\\H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001fH\u0007¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020dH\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020\u00042\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00042\u0006\u00106\u001a\u00020kH\u0007¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001cH\u0007¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020\u00042\u0006\u0010s\u001a\u00020rH\u0007¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020vH\u0007¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020yH\u0007¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\u00042\u0006\u0010}\u001a\u00020|H\u0007¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0082\u0001\u001a\u00020\u00042\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00042\b\u0010\u0081\u0001\u001a\u00030\u0084\u0001H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J(\u0010\u0089\u0001\u001a\u00020\u00042\u0014\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\u0087\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\"\u0010\u008d\u0001\u001a\u00020\u00042\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u008b\u0001H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J$\u0010\u0093\u0001\u001a\u00020\u001c2\u0007\u0010\u0091\u0001\u001a\u00020T2\u0007\u0010\u0092\u0001\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J$\u0010\u0096\u0001\u001a\u0002032\u0007\u0010\u0091\u0001\u001a\u00020T2\u0007\u0010\u0095\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u0099\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0098\u0001R\u0016\u0010\u009a\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0098\u0001R\u0016\u0010\u009b\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0098\u0001R\u0016\u0010\u009c\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b:\u0010\u0098\u0001R\u0016\u0010\u009d\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b>\u0010\u0098\u0001R\u0016\u0010\u009e\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b<\u0010\u0098\u0001R\u0016\u0010\u009f\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0098\u0001R\u0016\u0010 \u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010\u0098\u0001R\u0016\u0010¡\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0098\u0001R\u0016\u0010¢\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0098\u0001R\u0016\u0010£\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0098\u0001R\u0016\u0010¤\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0098\u0001R\u0016\u0010¥\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0098\u0001R\u0016\u0010¦\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0098\u0001R\u0016\u0010§\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u0098\u0001R\u0016\u0010¨\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0098\u0001R\u0016\u0010©\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b-\u0010\u0098\u0001R\u0016\u0010ª\u0001\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0098\u0001¨\u0006¬\u0001"}, d2 = {"Lpv/w;", "", "<init>", "()V", "Lcx/x;", "value", "", "c0", "(Lcx/x;)I", "left", "right", "", "N", "(Lcx/x;Lcx/x;)Z", "Y", "b", "Z", "Lcx/b;", "haystack", "needle", "s", "(Lcx/b;Lcx/x;)Z", "j", "(Lcx/x;Lcx/x;)I", "leftType", "m", "(ILcx/x;Lcx/x;)I", "o", "Lcom/google/protobuf/s1;", "q", "(Lcom/google/protobuf/s1;Lcom/google/protobuf/s1;)I", "", "leftPath", "rightPath", "p", "(Ljava/lang/String;Ljava/lang/String;)I", "Lcy/a;", "l", "(Lcy/a;Lcy/a;)I", "Lcx/a;", "k", "(Lcx/a;Lcx/a;)I", "Lcx/q;", "n", "(Lcx/q;Lcx/q;)I", "r", "c", "(Lcx/x;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "Ll30/j0;", "i", "(Ljava/lang/StringBuilder;Lcx/x;)V", "timestamp", "h", "(Ljava/lang/StringBuilder;Lcom/google/protobuf/s1;)V", "latLng", "e", "(Ljava/lang/StringBuilder;Lcy/a;)V", "g", "mapValue", "f", "(Ljava/lang/StringBuilder;Lcx/q;)V", "arrayValue", "d", "(Ljava/lang/StringBuilder;Lcx/a;)V", "Q", "(Lcx/x;)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "V", "O", "W", "U", "T", "R", "Lpv/f;", "databaseId", "Lpv/k;", "key", "a0", "(Lpv/f;Lpv/k;)Lcx/x;", m20.a.f49005b, "X", "", "x", "(J)Lcx/x;", "w", "(I)Lcx/x;", "", "u", "(D)Lcx/x;", "", "v", "(F)Lcx/x;", "", "F", "(Ljava/lang/Number;)Lcx/x;", "G", "(Ljava/lang/String;)Lcx/x;", "Lpv/t;", "J", "(Lpv/t;)Lcx/x;", "Ljava/util/Date;", "date", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/util/Date;)Lcx/x;", "Lcom/google/firebase/o;", "y", "(Lcom/google/firebase/o;)Lcx/x;", m20.a.f49006c, "(Lcom/google/protobuf/s1;)Lcx/x;", "K", "(Z)Lcx/x;", "Lcom/google/firebase/firestore/p;", "geoPoint", "B", "(Lcom/google/firebase/firestore/p;)Lcx/x;", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "([B)Lcx/x;", "Lcom/google/firebase/firestore/a;", "z", "(Lcom/google/firebase/firestore/a;)Lcx/x;", "Lcom/google/firebase/firestore/e;", "docRef", "A", "(Lcom/google/firebase/firestore/e;)Lcx/x;", "Lcom/google/firebase/firestore/g0;", "vector", "C", "(Lcom/google/firebase/firestore/g0;)Lcx/x;", "", "M", "([D)Lcx/x;", "", "map", "I", "(Ljava/util/Map;)Lcx/x;", "", "values", "E", "(Ljava/lang/Iterable;)Lcx/x;", "t", "(Ljava/lang/Object;)Lcx/x;", "seconds", "nanos", "b0", "(JI)Lcom/google/protobuf/s1;", "nanoseconds", "d0", "(JI)V", "Lcx/x;", "NAN_VALUE", "NULL_VALUE", "MIN_VALUE", "MAX_VALUE_TYPE", "MAX_VALUE", "VECTOR_VALUE_TYPE", "MIN_VECTOR_VALUE", "MIN_BOOLEAN", "MIN_NUMBER", "MIN_TIMESTAMP", "MIN_STRING", "MIN_BYTES", "MIN_REFERENCE", "MIN_GEO_POINT", "MIN_ARRAY", "MIN_MAP", "TRUE_VALUE", "FALSE_VALUE", "a", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f61982a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final x NAN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final x NULL_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final x MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final x MAX_VALUE_TYPE;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final x MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final x VECTOR_VALUE_TYPE;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_VECTOR_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_BOOLEAN;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_NUMBER;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_TIMESTAMP;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_STRING;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_BYTES;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_REFERENCE;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_GEO_POINT;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_ARRAY;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final x MIN_MAP;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final x TRUE_VALUE;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final x FALSE_VALUE;

    /* JADX INFO: compiled from: Values.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fR,\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lpv/w$a;", "", "<init>", "()V", "Lcx/x;", "left", "right", "", "a", "(Lcx/x;Lcx/x;)Z", "Lpv/w$a$a;", "c", "(Lcx/x;Lcx/x;)Lpv/w$a$a;", "Lkotlin/reflect/KFunction2;", "", "b", "Lg40/g;", "()Lg40/g;", "compare", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62001a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final g40.g<Integer> compare = new b(w.f61982a);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: pv.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Values.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lpv/w$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "LESS_THAN", "EQUAL", "GREATER_THAN", "TYPE_MISMATCH", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class EnumC0962a {
            private static final /* synthetic */ r30.a $ENTRIES;
            private static final /* synthetic */ EnumC0962a[] $VALUES;
            public static final EnumC0962a LESS_THAN = new EnumC0962a("LESS_THAN", 0);
            public static final EnumC0962a EQUAL = new EnumC0962a("EQUAL", 1);
            public static final EnumC0962a GREATER_THAN = new EnumC0962a("GREATER_THAN", 2);
            public static final EnumC0962a TYPE_MISMATCH = new EnumC0962a("TYPE_MISMATCH", 3);

            static {
                EnumC0962a[] enumC0962aArrA = a();
                $VALUES = enumC0962aArrA;
                $ENTRIES = r30.b.a(enumC0962aArrA);
            }

            private EnumC0962a(String str, int i11) {
            }

            private static final /* synthetic */ EnumC0962a[] a() {
                return new EnumC0962a[]{LESS_THAN, EQUAL, GREATER_THAN, TYPE_MISMATCH};
            }

            public static EnumC0962a valueOf(String str) {
                return (EnumC0962a) Enum.valueOf(EnumC0962a.class, str);
            }

            public static EnumC0962a[] values() {
                return (EnumC0962a[]) $VALUES.clone();
            }
        }

        /* JADX INFO: compiled from: Values.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.p<x, x, Integer> {
            b(Object obj) {
                super(2, obj, w.class, "compare", "compare(Lcom/google/firestore/v1/Value;Lcom/google/firestore/v1/Value;)I", 0);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(x p02, x p12) {
                kotlin.jvm.internal.s.i(p02, "p0");
                kotlin.jvm.internal.s.i(p12, "p1");
                return Integer.valueOf(w.j(p02, p12));
            }
        }

        private a() {
        }

        public final boolean a(x left, x right) {
            return w.N(left, right);
        }

        public final g40.g<Integer> b() {
            return compare;
        }

        public final EnumC0962a c(x left, x right) {
            if (left == null && right == null) {
                return EnumC0962a.EQUAL;
            }
            if (left == null || right == null) {
                return EnumC0962a.TYPE_MISMATCH;
            }
            int iC0 = w.c0(left);
            if (iC0 != w.c0(right)) {
                return EnumC0962a.TYPE_MISMATCH;
            }
            int iM = w.f61982a.m(iC0, left, right);
            return iM < 0 ? EnumC0962a.LESS_THAN : iM > 0 ? EnumC0962a.GREATER_THAN : EnumC0962a.EQUAL;
        }
    }

    /* JADX INFO: compiled from: Values.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62003a;

        static {
            int[] iArr = new int[x.c.values().length];
            try {
                iArr[x.c.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.c.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x.c.INTEGER_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x.c.DOUBLE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[x.c.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[x.c.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[x.c.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[x.c.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[x.c.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[x.c.ARRAY_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[x.c.MAP_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f62003a = iArr;
        }
    }

    static {
        x xVarBuild = x.I0().F(Double.NaN).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        NAN_VALUE = xVarBuild;
        x xVarBuild2 = x.I0().N(d1.NULL_VALUE).build();
        kotlin.jvm.internal.s.h(xVarBuild2, "build(...)");
        x xVar = xVarBuild2;
        NULL_VALUE = xVar;
        MIN_VALUE = xVar;
        x xVarBuild3 = x.I0().P("__max__").build();
        kotlin.jvm.internal.s.h(xVarBuild3, "build(...)");
        x xVar2 = xVarBuild3;
        MAX_VALUE_TYPE = xVar2;
        x xVarBuild4 = x.I0().L(cx.q.j0().D("__type__", xVar2)).build();
        kotlin.jvm.internal.s.h(xVarBuild4, "build(...)");
        MAX_VALUE = xVarBuild4;
        x xVarBuild5 = x.I0().P("__vector__").build();
        kotlin.jvm.internal.s.h(xVarBuild5, "build(...)");
        x xVar3 = xVarBuild5;
        VECTOR_VALUE_TYPE = xVar3;
        x xVarBuild6 = x.I0().L(cx.q.j0().D("__type__", xVar3).D("value", x.I0().B(cx.a.j0()).build())).build();
        kotlin.jvm.internal.s.h(xVarBuild6, "build(...)");
        MIN_VECTOR_VALUE = xVarBuild6;
        x xVarBuild7 = x.I0().D(false).build();
        kotlin.jvm.internal.s.h(xVarBuild7, "build(...)");
        MIN_BOOLEAN = xVarBuild7;
        x xVarBuild8 = x.I0().F(Double.NaN).build();
        kotlin.jvm.internal.s.h(xVarBuild8, "build(...)");
        MIN_NUMBER = xVarBuild8;
        x xVarBuild9 = x.I0().Q(s1.f0().C(Long.MIN_VALUE)).build();
        kotlin.jvm.internal.s.h(xVarBuild9, "build(...)");
        MIN_TIMESTAMP = xVarBuild9;
        x xVarBuild10 = x.I0().P("").build();
        kotlin.jvm.internal.s.h(xVarBuild10, "build(...)");
        MIN_STRING = xVarBuild10;
        x xVarBuild11 = x.I0().E(com.google.protobuf.i.f20331b).build();
        kotlin.jvm.internal.s.h(xVarBuild11, "build(...)");
        MIN_BYTES = xVarBuild11;
        f EMPTY = f.f61949c;
        kotlin.jvm.internal.s.h(EMPTY, "EMPTY");
        k kVarC = k.c();
        kotlin.jvm.internal.s.h(kVarC, "empty(...)");
        MIN_REFERENCE = a0(EMPTY, kVarC);
        x xVarBuild12 = x.I0().J(cy.a.f0().B(-90.0d).C(-180.0d)).build();
        kotlin.jvm.internal.s.h(xVarBuild12, "build(...)");
        MIN_GEO_POINT = xVarBuild12;
        x xVarBuild13 = x.I0().C(cx.a.g0()).build();
        kotlin.jvm.internal.s.h(xVarBuild13, "build(...)");
        MIN_ARRAY = xVarBuild13;
        x xVarBuild14 = x.I0().M(cx.q.Z()).build();
        kotlin.jvm.internal.s.h(xVarBuild14, "build(...)");
        MIN_MAP = xVarBuild14;
        x xVarBuild15 = x.I0().D(true).build();
        kotlin.jvm.internal.s.h(xVarBuild15, "build(...)");
        TRUE_VALUE = xVarBuild15;
        x xVarBuild16 = x.I0().D(false).build();
        kotlin.jvm.internal.s.h(xVarBuild16, "build(...)");
        FALSE_VALUE = xVarBuild16;
    }

    private w() {
    }

    public static final x A(com.google.firebase.firestore.e docRef) {
        kotlin.jvm.internal.s.i(docRef, "docRef");
        x xVarBuild = x.I0().O(docRef.d()).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x B(com.google.firebase.firestore.p geoPoint) {
        kotlin.jvm.internal.s.i(geoPoint, "geoPoint");
        x xVarBuild = x.I0().J(cy.a.f0().B(geoPoint.b()).C(geoPoint.c())).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x C(g0 vector) {
        kotlin.jvm.internal.s.i(vector, "vector");
        double[] dArrA = vector.a();
        kotlin.jvm.internal.s.h(dArrA, "toArray(...)");
        return M(dArrA);
    }

    public static final x D(s1 value) {
        kotlin.jvm.internal.s.i(value, "value");
        x xVarBuild = x.I0().R(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x E(Iterable<x> values) {
        kotlin.jvm.internal.s.i(values, "values");
        x xVarBuild = x.I0().B(cx.a.j0().B(values)).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x F(Number value) {
        kotlin.jvm.internal.s.i(value, "value");
        if (value instanceof Long) {
            return x(value.longValue());
        }
        if (value instanceof Integer) {
            return w(value.intValue());
        }
        if (value instanceof Double) {
            return u(value.doubleValue());
        }
        if (value instanceof Float) {
            return v(value.floatValue());
        }
        throw new IllegalArgumentException("Unexpected number type: " + value);
    }

    public static final x G(String value) {
        kotlin.jvm.internal.s.i(value, "value");
        x xVarBuild = x.I0().P(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x H(Date date) {
        kotlin.jvm.internal.s.i(date, "date");
        return y(new Timestamp(date));
    }

    public static final x I(Map<String, x> map) {
        kotlin.jvm.internal.s.i(map, "map");
        x xVarBuild = x.I0().L(cx.q.j0().C(map)).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x J(t value) {
        kotlin.jvm.internal.s.i(value, "value");
        x xVarBuild = x.I0().O('/' + value.c()).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x K(boolean value) {
        return value ? TRUE_VALUE : FALSE_VALUE;
    }

    public static final x L(byte[] value) {
        kotlin.jvm.internal.s.i(value, "value");
        x xVarBuild = x.I0().E(com.google.protobuf.i.j(value)).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x M(double[] vector) {
        kotlin.jvm.internal.s.i(vector, "vector");
        a.b bVarJ0 = cx.a.j0();
        for (double d11 : vector) {
            bVarJ0.C(u(d11));
        }
        x xVarBuild = x.I0().L(cx.q.j0().D("__type__", VECTOR_VALUE_TYPE).D("value", x.I0().B(bVarJ0).build())).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final boolean N(x left, x right) {
        int iC0;
        if (left == right) {
            return true;
        }
        if (left == null || right == null || (iC0 = c0(left)) != c0(right)) {
            return false;
        }
        if (iC0 == 3 || iC0 == 4) {
            return f61982a.Y(left, right);
        }
        if (iC0 == 6) {
            return kotlin.jvm.internal.s.e(u.a(left), u.a(right));
        }
        if (iC0 == Integer.MAX_VALUE) {
            return true;
        }
        switch (iC0) {
            case 15:
                return f61982a.b(left, right);
            case 16:
            case 17:
                return f61982a.Z(left, right);
            default:
                return kotlin.jvm.internal.s.e(left, right);
        }
    }

    public static final boolean O(x value) {
        return value != null && value.B0();
    }

    public static final boolean P(x value) {
        return value != null && value.C0();
    }

    public static final boolean Q(x value) {
        return value != null && value.D0();
    }

    public static final boolean R(x value) {
        return value != null && value.E0();
    }

    public static final boolean S(x value) {
        kotlin.jvm.internal.s.i(value, "value");
        return kotlin.jvm.internal.s.e(MAX_VALUE_TYPE, value.w0().d0().get("__type__"));
    }

    public static final boolean T(x value) {
        return value != null && Double.isNaN(value.r0());
    }

    public static final boolean U(x value) {
        return value != null && value.F0();
    }

    public static final boolean V(x value) {
        return Q(value) || P(value);
    }

    public static final boolean W(x value) {
        return value != null && value.G0();
    }

    public static final boolean X(x value) {
        kotlin.jvm.internal.s.i(value, "value");
        return kotlin.jvm.internal.s.e(VECTOR_VALUE_TYPE, value.w0().d0().get("__type__"));
    }

    private final boolean Y(x left, x right) {
        int i11;
        x.c cVarA0 = left.A0();
        int i12 = cVarA0 == null ? -1 : b.f62003a[cVarA0.ordinal()];
        if (i12 == 3) {
            x.c cVarA02 = right.A0();
            i11 = cVarA02 != null ? b.f62003a[cVarA02.ordinal()] : -1;
            return i11 != 3 ? i11 == 4 && bt.a.a(right.r0(), left.v0()) == 0 : left.v0() == right.v0();
        }
        if (i12 != 4) {
            return false;
        }
        x.c cVarA03 = right.A0();
        i11 = cVarA03 != null ? b.f62003a[cVarA03.ordinal()] : -1;
        return i11 != 3 ? i11 == 4 && bt.a.b(left.r0(), right.r0()) == 0 : bt.a.a(left.r0(), right.v0()) == 0;
    }

    private final boolean Z(x left, x right) {
        cx.q qVarW0 = left.w0();
        cx.q qVarW02 = right.w0();
        if (qVarW0.c0() != qVarW02.c0()) {
            return false;
        }
        Map<String, x> mapD0 = qVarW0.d0();
        kotlin.jvm.internal.s.h(mapD0, "getFieldsMap(...)");
        for (Map.Entry<String, x> entry : mapD0.entrySet()) {
            String key = entry.getKey();
            x value = entry.getValue();
            x xVar = qVarW02.d0().get(key);
            if (xVar == null || !N(value, xVar)) {
                return false;
            }
        }
        return true;
    }

    public static final x a0(f databaseId, k key) {
        kotlin.jvm.internal.s.i(databaseId, "databaseId");
        kotlin.jvm.internal.s.i(key, "key");
        x.b bVarI0 = x.I0();
        t0 t0Var = t0.f45130a;
        String str = String.format("projects/%s/databases/%s/documents/%s", Arrays.copyOf(new Object[]{databaseId.d(), databaseId.c(), key.toString()}, 3));
        kotlin.jvm.internal.s.h(str, "format(...)");
        x xVarBuild = bVarI0.O(str).build();
        kotlin.jvm.internal.s.f(xVarBuild);
        return xVarBuild;
    }

    private final boolean b(x left, x right) {
        cx.a aVarN0 = left.n0();
        cx.a aVarN02 = right.n0();
        if (aVarN0.i0() != aVarN02.i0()) {
            return false;
        }
        int iI0 = aVarN0.i0();
        for (int i11 = 0; i11 < iI0; i11++) {
            if (!N(aVarN0.h0(i11), aVarN02.h0(i11))) {
                return false;
            }
        }
        return true;
    }

    public static final s1 b0(long seconds, int nanos) {
        f61982a.d0(seconds, nanos);
        s1 s1VarBuild = s1.f0().C(seconds).B((nanos / 1000) * 1000).build();
        kotlin.jvm.internal.s.h(s1VarBuild, "build(...)");
        return s1VarBuild;
    }

    public static final String c(x value) {
        kotlin.jvm.internal.s.i(value, "value");
        StringBuilder sb2 = new StringBuilder();
        f61982a.i(sb2, value);
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public static final int c0(x value) {
        x.c cVarA0 = value != null ? value.A0() : null;
        switch (cVarA0 == null ? -1 : b.f62003a[cVarA0.ordinal()]) {
            case -1:
            case 1:
                return 0;
            case 0:
            default:
                throw vv.b.a("Invalid value type: " + value.A0(), new Object[0]);
            case 2:
                return 2;
            case 4:
                if (Double.isNaN(value.r0())) {
                    return 3;
                }
            case 3:
                return 4;
            case 5:
                return 5;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 10;
            case 9:
                return 13;
            case 10:
                return 15;
            case 11:
                if (u.c(value)) {
                    return 6;
                }
                if (S(value)) {
                    return Integer.MAX_VALUE;
                }
                return X(value) ? 16 : 17;
        }
    }

    private final void d(StringBuilder builder, cx.a arrayValue) {
        builder.append("[");
        if (arrayValue.i0() > 0) {
            x xVarH0 = arrayValue.h0(0);
            kotlin.jvm.internal.s.h(xVarH0, "getValues(...)");
            i(builder, xVarH0);
            int iI0 = arrayValue.i0();
            for (int i11 = 1; i11 < iI0; i11++) {
                builder.append(",");
                x xVarH02 = arrayValue.h0(i11);
                kotlin.jvm.internal.s.h(xVarH02, "getValues(...)");
                i(builder, xVarH02);
            }
        }
        builder.append("]");
    }

    private final void d0(long seconds, int nanoseconds) {
        if (nanoseconds < 0 || nanoseconds >= 1000000000) {
            throw new IllegalArgumentException(("Timestamp nanoseconds out of range: " + nanoseconds).toString());
        }
        if (-62135596800L > seconds || seconds >= 253402300800L) {
            throw new IllegalArgumentException(("Timestamp seconds out of range: " + seconds).toString());
        }
    }

    private final void e(StringBuilder builder, cy.a latLng) {
        t0 t0Var = t0.f45130a;
        String str = String.format("geo(%s,%s)", Arrays.copyOf(new Object[]{Double.valueOf(latLng.d0()), Double.valueOf(latLng.e0())}, 2));
        kotlin.jvm.internal.s.h(str, "format(...)");
        builder.append(str);
    }

    private final void f(StringBuilder builder, cx.q mapValue) {
        ArrayList arrayList = new ArrayList(mapValue.d0().keySet());
        kotlin.collections.u.B(arrayList);
        builder.append("{");
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.s.h(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            builder.append(str);
            builder.append(":");
            x xVarF0 = mapValue.f0(str);
            kotlin.jvm.internal.s.h(xVarF0, "getFieldsOrThrow(...)");
            i(builder, xVarF0);
            if (it.hasNext()) {
                builder.append(",");
            }
        }
        builder.append("}");
    }

    private final void g(StringBuilder builder, x value) {
        vv.b.c(W(value), "Value should be a ReferenceValue", new Object[0]);
        builder.append(k.h(value.x0()));
    }

    private final void h(StringBuilder builder, s1 timestamp) {
        t0 t0Var = t0.f45130a;
        String str = String.format("time(%s,%s)", Arrays.copyOf(new Object[]{Long.valueOf(timestamp.e0()), Integer.valueOf(timestamp.d0())}, 2));
        kotlin.jvm.internal.s.h(str, "format(...)");
        builder.append(str);
    }

    private final void i(StringBuilder builder, x value) {
        x.c cVarA0 = value.A0();
        switch (cVarA0 == null ? -1 : b.f62003a[cVarA0.ordinal()]) {
            case 1:
                builder.append(Address.ADDRESS_NULL_PLACEHOLDER);
                return;
            case 2:
                builder.append(value.o0());
                return;
            case 3:
                builder.append(value.v0());
                return;
            case 4:
                builder.append(value.r0());
                return;
            case 5:
                s1 s1VarZ0 = value.z0();
                kotlin.jvm.internal.s.h(s1VarZ0, "getTimestampValue(...)");
                h(builder, s1VarZ0);
                j0 j0Var = j0.f45804a;
                return;
            case 6:
                builder.append(value.y0());
                return;
            case 7:
                builder.append(a0.p(value.p0()));
                return;
            case 8:
                g(builder, value);
                j0 j0Var2 = j0.f45804a;
                return;
            case 9:
                cy.a aVarU0 = value.u0();
                kotlin.jvm.internal.s.h(aVarU0, "getGeoPointValue(...)");
                e(builder, aVarU0);
                j0 j0Var3 = j0.f45804a;
                return;
            case 10:
                cx.a aVarN0 = value.n0();
                kotlin.jvm.internal.s.h(aVarN0, "getArrayValue(...)");
                d(builder, aVarN0);
                j0 j0Var4 = j0.f45804a;
                return;
            case 11:
                cx.q qVarW0 = value.w0();
                kotlin.jvm.internal.s.h(qVarW0, "getMapValue(...)");
                f(builder, qVarW0);
                j0 j0Var5 = j0.f45804a;
                return;
            default:
                throw vv.b.a("Invalid value type: " + value.A0(), new Object[0]);
        }
    }

    public static final int j(x left, x right) {
        kotlin.jvm.internal.s.i(left, "left");
        kotlin.jvm.internal.s.i(right, "right");
        int iC0 = c0(left);
        int iC02 = c0(right);
        return iC0 != iC02 ? kotlin.jvm.internal.s.k(iC0, iC02) : f61982a.m(iC0, left, right);
    }

    private final int k(cx.a left, cx.a right) {
        int iMin = (int) Math.min(left.i0(), right.i0());
        for (int i11 = 0; i11 < iMin; i11++) {
            x xVarH0 = left.h0(i11);
            kotlin.jvm.internal.s.h(xVarH0, "getValues(...)");
            x xVarH02 = right.h0(i11);
            kotlin.jvm.internal.s.h(xVarH02, "getValues(...)");
            int iJ = j(xVarH0, xVarH02);
            if (iJ != 0) {
                return iJ;
            }
        }
        return kotlin.jvm.internal.s.k(left.i0(), right.i0());
    }

    private final int l(cy.a left, cy.a right) {
        int iB = bt.a.b(left.d0(), right.d0());
        return iB == 0 ? bt.a.b(left.e0(), right.e0()) : iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int m(int leftType, x left, x right) {
        if (leftType != 0) {
            if (leftType == 10) {
                String strX0 = left.x0();
                kotlin.jvm.internal.s.h(strX0, "getReferenceValue(...)");
                String strX02 = right.x0();
                kotlin.jvm.internal.s.h(strX02, "getReferenceValue(...)");
                return p(strX0, strX02);
            }
            if (leftType == 13) {
                cy.a aVarU0 = left.u0();
                kotlin.jvm.internal.s.h(aVarU0, "getGeoPointValue(...)");
                cy.a aVarU02 = right.u0();
                kotlin.jvm.internal.s.h(aVarU02, "getGeoPointValue(...)");
                return l(aVarU0, aVarU02);
            }
            if (leftType != Integer.MAX_VALUE) {
                switch (leftType) {
                    case 2:
                        return Boolean.compare(left.o0(), right.o0());
                    case 3:
                        break;
                    case 4:
                        return o(left, right);
                    case 5:
                        s1 s1VarZ0 = left.z0();
                        kotlin.jvm.internal.s.h(s1VarZ0, "getTimestampValue(...)");
                        s1 s1VarZ02 = right.z0();
                        kotlin.jvm.internal.s.h(s1VarZ02, "getTimestampValue(...)");
                        return q(s1VarZ0, s1VarZ02);
                    case 6:
                        s1 s1VarA = u.a(left);
                        kotlin.jvm.internal.s.h(s1VarA, "getLocalWriteTime(...)");
                        s1 s1VarA2 = u.a(right);
                        kotlin.jvm.internal.s.h(s1VarA2, "getLocalWriteTime(...)");
                        return q(s1VarA, s1VarA2);
                    case 7:
                        return a0.h(left.y0(), right.y0());
                    case 8:
                        return a0.g(left.p0(), right.p0());
                    default:
                        switch (leftType) {
                            case 15:
                                cx.a aVarN0 = left.n0();
                                kotlin.jvm.internal.s.h(aVarN0, "getArrayValue(...)");
                                cx.a aVarN02 = right.n0();
                                kotlin.jvm.internal.s.h(aVarN02, "getArrayValue(...)");
                                return k(aVarN0, aVarN02);
                            case 16:
                                cx.q qVarW0 = left.w0();
                                kotlin.jvm.internal.s.h(qVarW0, "getMapValue(...)");
                                cx.q qVarW02 = right.w0();
                                kotlin.jvm.internal.s.h(qVarW02, "getMapValue(...)");
                                return r(qVarW0, qVarW02);
                            case 17:
                                cx.q qVarW03 = left.w0();
                                kotlin.jvm.internal.s.h(qVarW03, "getMapValue(...)");
                                cx.q qVarW04 = right.w0();
                                kotlin.jvm.internal.s.h(qVarW04, "getMapValue(...)");
                                return n(qVarW03, qVarW04);
                            default:
                                throw vv.b.a("Invalid value type: " + leftType, new Object[0]);
                        }
                }
            }
        }
        return 0;
    }

    private final int n(cx.q left, cx.q right) {
        Iterator it = new TreeMap(left.d0()).entrySet().iterator();
        Iterator it2 = new TreeMap(right.d0()).entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            int iH = a0.h((String) entry.getKey(), (String) entry2.getKey());
            if (iH != 0) {
                return iH;
            }
            int iJ = j((x) entry.getValue(), (x) entry2.getValue());
            if (iJ != 0) {
                return iJ;
            }
        }
        return Boolean.compare(it.hasNext(), it2.hasNext());
    }

    private final int o(x left, x right) {
        if (left.C0()) {
            if (right.C0()) {
                return bt.a.b(left.r0(), right.r0());
            }
            if (right.D0()) {
                return bt.a.a(left.r0(), right.v0());
            }
        } else if (left.D0()) {
            if (right.D0()) {
                return Long.compare(left.v0(), right.v0());
            }
            if (right.C0()) {
                return bt.a.a(right.r0(), left.v0()) * (-1);
            }
        }
        throw vv.b.a("Unexpected values: %s vs %s", left, right);
    }

    private final int p(String leftPath, String rightPath) {
        String[] strArr = (String[]) new x60.o("/").m(leftPath, 0).toArray(new String[0]);
        String[] strArr2 = (String[]) new x60.o("/").m(rightPath, 0).toArray(new String[0]);
        int iMin = (int) Math.min(strArr.length, strArr2.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iCompareTo = strArr[i11].compareTo(strArr2[i11]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return kotlin.jvm.internal.s.k(strArr.length, strArr2.length);
    }

    private final int q(s1 left, s1 right) {
        int iL = kotlin.jvm.internal.s.l(left.e0(), right.e0());
        return iL != 0 ? iL : kotlin.jvm.internal.s.k(left.d0(), right.d0());
    }

    private final int r(cx.q left, cx.q right) {
        Map<String, x> mapD0 = left.d0();
        Map<String, x> mapD02 = right.d0();
        x xVar = mapD0.get("value");
        kotlin.jvm.internal.s.f(xVar);
        cx.a aVarN0 = xVar.n0();
        x xVar2 = mapD02.get("value");
        kotlin.jvm.internal.s.f(xVar2);
        cx.a aVarN02 = xVar2.n0();
        int iK = kotlin.jvm.internal.s.k(aVarN0.i0(), aVarN02.i0());
        if (iK != 0) {
            return iK;
        }
        kotlin.jvm.internal.s.f(aVarN0);
        kotlin.jvm.internal.s.f(aVarN02);
        return k(aVarN0, aVarN02);
    }

    public static final boolean s(cx.b haystack, x needle) {
        kotlin.jvm.internal.s.i(haystack, "haystack");
        Iterator<x> it = haystack.getValuesList().iterator();
        while (it.hasNext()) {
            if (N(it.next(), needle)) {
                return true;
            }
        }
        return false;
    }

    public static final x t(Object value) {
        if (value == null) {
            return NULL_VALUE;
        }
        if (value instanceof String) {
            return G((String) value);
        }
        if (value instanceof Number) {
            return F((Number) value);
        }
        if (value instanceof Date) {
            return H((Date) value);
        }
        if (value instanceof Timestamp) {
            return y((Timestamp) value);
        }
        if (value instanceof Boolean) {
            return K(((Boolean) value).booleanValue());
        }
        if (value instanceof com.google.firebase.firestore.p) {
            return B((com.google.firebase.firestore.p) value);
        }
        if (value instanceof com.google.firebase.firestore.a) {
            return z((com.google.firebase.firestore.a) value);
        }
        if (value instanceof g0) {
            return C((g0) value);
        }
        throw new IllegalArgumentException("Unexpected type: " + value);
    }

    public static final x u(double value) {
        x xVarBuild = x.I0().F(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x v(float value) {
        x xVarBuild = x.I0().F(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x w(int value) {
        x xVarBuild = x.I0().K(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x x(long value) {
        x xVarBuild = x.I0().K(value).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public static final x y(Timestamp timestamp) {
        kotlin.jvm.internal.s.i(timestamp, "timestamp");
        return D(b0(timestamp.getSeconds(), timestamp.getNanoseconds()));
    }

    public static final x z(com.google.firebase.firestore.a value) {
        kotlin.jvm.internal.s.i(value, "value");
        x xVarBuild = x.I0().E(value.d()).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }
}

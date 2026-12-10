# 潮汕乐事 (Chaoshan's Delight)

面向 **Minecraft 1.20.1 (Forge 47.3.0)** 与 **农夫乐事 (Farmer's Delight 1.20.1-1.2.4)** 的潮汕美食附属模组，全套采用 **32×32** 高精度像素美食贴图，开箱即兼容 **JEI** 与 **生活调味料：胡萝卜版 (SOL: Carrot Edition)**，并可选联动 **蟹夫乐事 (Crabber's Delight)** 与 **复古乐事 (Vintage Delight)** 的海鲜与花生原料。

## 已实装内容（共 10 种物品 / 菜品）

| 物品 | 英文 ID | 获取 / 合成方式 | 效果与说明 |
| :--- | :--- | :--- | :--- |
| **手打牛肉泥** | `pounded_beef_paste` | 1. 农夫乐事砧板：`牛肉馅` + 任意厨刀<br>2. 工作台：`2× #forge:raw_beef`（兼容原版及屠夫工艺肉类） | 生肉原料（饱食度 2） |
| **生牛肉丸** | `raw_beef_meatball` | 工作台：`1× 手打牛肉泥` → `2× 生牛肉丸` | 生肉原料（饱食度 2） |
| **潮汕手打牛肉丸** | `beef_meatball` | 农夫乐事厨锅 / 熔炉 / 烟熏炉 / 营火煮烤 | 饱食度 6，快速食用，附带 **30 秒「滋养」** |
| **沙茶酱** | `shacha_sauce` | 农夫乐事厨锅：`洋葱 + 干海带 + 糖 + 棕色蘑菇`（容器：玻璃瓶） | 调味料，食用返还玻璃瓶 |
| **生粿条** | `kway_teow` | 工作台：`2× 稻米` → `2× 生粿条` | 主食原料（饱食度 2） |
| **沙茶牛肉丸粿条汤** | `beef_meatball_kway_teow_soup` | 农夫乐事厨锅：`2× 生牛肉丸 + 生粿条 + 沙茶酱 + 卷心菜叶`（容器：碗） | 饱食度 14，附带 **3 分钟「滋养」+「舒适」**，返还碗 |
| **潮汕肠粉** | `chaoshan_rice_roll` | 农夫乐事厨锅：`稻米 + 鸡蛋 + 肉/虾馅料 + 卷心菜叶`（容器：碗） | 饱食度 10，附带 **2 分钟「滋养」**，返还碗 |
| **潮汕蚝烙** | `oyster_omelette` | 农夫乐事厨锅：`蛤蜊/生鱼 + 鸡蛋 + 马铃薯 + 洋葱` | 饱食度 11，附带 **2 分钟「滋养」+ 1.5 分钟「舒适」** |
| **红桃粿** | `red_peach_kueh` | 农夫乐事厨锅：`稻米 + 甜菜根 + 棕色蘑菇 + 花生/肉馅` → `2× 红桃粿` | 饱食度 8，附带 **10 秒「生命恢复」+ 2 分钟「舒适」** |
| **潮汕生腌** | `chaoshan_raw_marinated_seafood` | 工作台：`2× 蟹/虾/龙虾/生鱼 + 洋葱 + 糖 + 碗` | 饱食度 14，附带 **3 分钟「力量 + 速度 + 滋养」**（15% 概率反胃 12 秒），返还碗 |

## 构建与安装

### 1. 编译打包
在项目根目录运行：

```powershell
.\gradlew.bat build
```

> 首次构建会自动下载 Gradle 依赖与 JDK 17 Toolchain，需要保持联网。
> 若本机开启了本地代理（例如 `127.0.0.1:7897`），Gradle 默认不会读取系统代理，可附带代理参数执行：
> `.\gradlew.bat build '-Dhttp.proxyHost=127.0.0.1' '-Dhttp.proxyPort=7897' '-Dhttps.proxyHost=127.0.0.1' '-Dhttps.proxyPort=7897'`

构建成功后，成品 Jar 位于：

```text
build/libs/chaoshan_delight-0.2.0.jar
```

### 2. 放入整合包 / 服务器
将 `chaoshan_delight-0.2.0.jar` **同时复制**到（若此前装过 `0.1.0` 请先删除旧版）：
- 客户端：`mods/` 目录（前提：已安装农夫乐事 `farmersdelight`）
- 服务端：`mods/` 目录

## 目录结构与扩展指引

```text
src/main/java/com/witheart/chaoshandelight/
  ├── ChaoshanDelight.java          # @Mod 主入口
  ├── item/ChaoshanFoodItem.java    # 容器返还、农夫乐事 Buff、提示文本封装
  └── registry/
      ├── ModItems.java             # 物品与食物属性注册
      └── ModCreativeTabs.java      # 「潮汕乐事」创造模式物品栏

src/main/resources/
  ├── META-INF/mods.toml            # 模组元数据与依赖声明
  ├── assets/chaoshan_delight/
  │   ├── lang/{zh_cn,en_us}.json   # 中英文语言文件
  │   ├── models/item/*.json        # 物品模型
  │   └── textures/item/*.png       # 32×32 像素贴图（可直接替换）
  └── data/chaoshan_delight/
      ├── tags/items/*.json         # 整合包兼容原料标签（可选联动蟹夫乐事/复古乐事）
      └── recipes/                  # 合成、砧板、厨锅、熔炉配方
```

- **替换贴图**：用 Aseprite / Blockbench 画出 `32×32` PNG，直接覆盖 `src/main/resources/assets/chaoshan_delight/textures/item/` 下同名文件即可。
- **新增美食**：在 `ModItems.java` 注册物品并在 `ModCreativeTabs.java` 加入物品栏，再补齐 `models/item/`、`textures/item/`、`lang/` 和 `recipes/` 下的对应 JSON 即可。

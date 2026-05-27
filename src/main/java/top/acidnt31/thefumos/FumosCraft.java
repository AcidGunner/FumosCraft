package top.acidnt31.thefumos;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(FumosCraft.MODID)
public class FumosCraft {
    public static final String MODID = "fumoscraft";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<Block> TEST_FUMO = BLOCKS.registerSimpleBlock("test_fumo", BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0f));
    public static final DeferredBlock<Block> KOISHI_FUMO = BLOCKS.registerSimpleBlock("koishi_fumo", BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0f));
    public static final DeferredItem<BlockItem> TEST_FUMO_ITEM = ITEMS.registerSimpleBlockItem("test_fumo", TEST_FUMO);
    public static final DeferredItem<BlockItem> KOISHI_FUMO_ITEM = ITEMS.registerSimpleBlockItem("koishi_fumo", KOISHI_FUMO);
    //public static final DeferredItem<Item> ACIDNT31_DISC = ITEMS.register("acidnt31_disc",() -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> ACIDNT31_CANDY = ITEMS.registerSimpleItem("acidnt31_candy", new Item.Properties().food(new FoodProperties.Builder()
            .alwaysEdible().nutrition(16).saturationModifier(16f).build()));
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fumoscraft"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> TEST_FUMO_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(TEST_FUMO_ITEM.get());
                output.accept(KOISHI_FUMO_ITEM.get());
                output.accept(ACIDNT31_CANDY.get());
            }).build());

    public FumosCraft(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }
}

package de.hyrbis.training.v2.controller;

import de.hybris.platform.commercewebservicescommons.dto.hybrisTubeStores.HybrisTubeStoresDataListWSDTO;
import de.hybris.training.queues.data.HybrisTubeStoresDataList;
import de.hybris.training.facades.hybristubeStore.HybrisTubeStoresFacade;

import jakarta.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;

@Controller
@RequestMapping(value = "/{baseSiteId}")
@Tag(name = "Hybris Tube Store", description = "Operations related to Hybris Tube Stores")
public class AtulCustomStoresController extends BaseCommerceController
{
    private static final Logger LOGGER = Logger.getLogger(HybrisTubeStoresController.class);

    @Resource(name = "hybrisTubeStoresFacade")
    private HybrisTubeStoresFacade hybrisTubeStoresFacade;

    @Secured("ROLE_TRUSTED_CLIENT")
    @GetMapping(value = "/{storeId}")
    @ResponseBody
    @Operation(
            summary = "Get a specific Hybris Tube Store detail",
            description = "Returns a specific store based on storeId"
    )
    public HybrisTubeStoresDataListWSDTO getHybrisTubeStoreDetails(

            @Parameter(description = "Base site id", required = true)
            @PathVariable final String baseSiteId,

            @Parameter(description = "Store Id", required = true)
            @PathVariable final String storeId,

            @Parameter(
                    description = "Response configuration. Controls which fields are returned in the response body",
                    schema = @Schema(
                            allowableValues = {"BASIC", "DEFAULT", "FULL"},
                            defaultValue = DEFAULT_FIELD_SET
                    )
            )
            @RequestParam(defaultValue = DEFAULT_FIELD_SET)
            final String fields
    )
    {
        LOGGER.info("Store id is: " + storeId);

        final HybrisTubeStoresDataList hybrisTubeStoresDataList = new HybrisTubeStoresDataList();
        hybrisTubeStoresDataList.setHybrisTubeStores(
                hybrisTubeStoresFacade.getHybrisTubeStoresDetails(storeId)
        );

        return getDataMapper().map(
                hybrisTubeStoresDataList,
                HybrisTubeStoresDataListWSDTO.class,
                fields
        );
    }
}
package com.acme.hello.platform.profiles.application.queryservices;

import com.acme.hello.platform.profiles.domain.model.aggregates.Profile;
import com.acme.hello.platform.profiles.application.queries.GetAllProfilesQuery;
import com.acme.hello.platform.profiles.application.queries.GetProfileByEmailQuery;
import com.acme.hello.platform.profiles.application.queries.GetProfileByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Application service contract for Profiles bounded-context read queries.
 */
public interface ProfileQueryService {
    /**
     * Handle Get Profile By ID Query
     *
     * @param query The {@link GetProfileByIdQuery} Query
     * @return A {@link Profile} instance if the query is valid, otherwise empty
     */
    Optional<Profile> handle(GetProfileByIdQuery query);

    /**
     * Handle Get Profile By Email Query
     *
     * @param query The {@link GetProfileByEmailQuery} Query
     * @return A {@link Profile} instance if the query is valid, otherwise empty
     */
    Optional<Profile> handle(GetProfileByEmailQuery query);

    /**
     * Handle Get All Profiles Query
     *
     * @param query The {@link GetAllProfilesQuery} Query
     * @return A list of {@link Profile} instances
     */
    List<Profile> handle(GetAllProfilesQuery query);
}

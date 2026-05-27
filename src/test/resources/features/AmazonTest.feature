@amazon
  Feature:
    @freshmeat
    Scenario: amazon page
      Given user open amazon page
      Then open freshmeat section

    @codecomiler
    Scenario: online compiler
      Given user open code page
      #When open paste code
      Then popup should appear